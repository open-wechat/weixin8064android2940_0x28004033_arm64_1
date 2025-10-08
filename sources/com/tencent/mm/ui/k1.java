package com.tencent.mm.ui;

import android.content.Context;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class k1 {

    /* renamed from: a, reason: collision with root package name */
    public static EditText f195847a;

    /* renamed from: b, reason: collision with root package name */
    public static TextWatcher f195848b;

    /* renamed from: c, reason: collision with root package name */
    public static int f195849c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f195850d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static boolean f195851e = false;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f195852f = false;

    public static HashMap a(String str) {
        int iIndexOf;
        int iIndexOf2;
        LinkedHashMap linkedHashMap = f195850d;
        if (linkedHashMap != null && linkedHashMap.size() > 0) {
            LinkedList linkedList = new LinkedList();
            int i16 = 0;
            int i17 = 0;
            while (i17 < str.length() && (iIndexOf = str.indexOf("@", i17)) != -1 && (iIndexOf2 = str.indexOf(8197, iIndexOf)) != -1 && iIndexOf2 - iIndexOf <= 40) {
                String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
                if (strSubstring.contains("@")) {
                    strSubstring = strSubstring.substring(strSubstring.indexOf("@") + 1);
                }
                linkedList.add(strSubstring);
                i17 = iIndexOf2 + 1;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeOneHelper", "after split @ :%s", linkedList);
            if (linkedList.size() <= 0) {
                linkedHashMap.clear();
                return null;
            }
            if (linkedHashMap != null && linkedHashMap.size() > 0) {
                LinkedList linkedList2 = new LinkedList();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (i16 < linkedList.size() && str2.equals(linkedList.get(i16))) {
                        linkedList2.add(str3);
                    }
                    i16++;
                }
                HashMap map = new HashMap(1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeOneHelper", "[getAtSomebodyUsernames]  atList size:%s", Integer.valueOf(linkedList2.size()));
                map.put("atuserlist", "<![CDATA[" + com.tencent.mm.sdk.platformtools.x8.c1(linkedList2, ",") + "]]>");
                linkedHashMap.clear();
                return map;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AtSomeOneHelper", "list is null or size 0", null);
        }
        return null;
    }

    public static void b() {
        TextWatcher textWatcher;
        EditText editText = f195847a;
        if (editText != null && (textWatcher = f195848b) != null) {
            editText.removeTextChangedListener(textWatcher);
        }
        f195849c = 0;
        f195847a = null;
        f195848b = null;
    }

    public static void c(EditText editText, Context context, String str) {
        f195847a = editText;
        j1 j1Var = new j1(context, str);
        f195848b = j1Var;
        if (editText != null) {
            editText.addTextChangedListener(j1Var);
            f195847a.setOnKeyListener(new i1());
        }
    }
}
