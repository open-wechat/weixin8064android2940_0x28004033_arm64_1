package com.tencent.mm.pluginsdk.ui.tools;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class s1 {

    /* renamed from: d */
    public final z1 f181412d;

    /* renamed from: e */
    public int f181413e;

    /* renamed from: f */
    public final List f181414f;

    /* renamed from: g */
    public final List f181415g;

    /* renamed from: h */
    public boolean f181416h;

    /* renamed from: i */
    public int f181417i;

    /* renamed from: m */
    public final String f181418m;

    /* renamed from: n */
    public final /* synthetic */ FileSelectorUI f181419n;

    public s1(FileSelectorUI fileSelectorUI, z1 adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f181419n = fileSelectorUI;
        this.f181412d = adapter;
        this.f181413e = 100;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        this.f181414f = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList2, "synchronizedList(...)");
        this.f181415g = listSynchronizedList2;
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        this.f181418m = strS;
    }

    public final String a(String str) {
        String string;
        String strS = nt0.w1.s();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        FileSelectorUI fileSelectorUI = this.f181419n;
        if (zK0 || kotlin.jvm.internal.o.b(str, strS)) {
            string = fileSelectorUI.getString(R.string.h5m);
        } else {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            string = nt0.x1.c(str);
        }
        String string2 = fileSelectorUI.getString(R.string.b65, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    public final CharSequence b(String str, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(charSequence);
        int iF = wk5.n0.F(charSequence, str, 0, true);
        spannableString.setSpan(new ForegroundColorSpan(com.tencent.mm.plugin.fts.ui.c.f129709a), iF, str.length() + iF, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public final List c(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        List list = this.f181415g;
        list.clear();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(key);
        List<c2> list2 = this.f181414f;
        if (zK0) {
            for (c2 c2Var : list2) {
                c2Var.f181101g = String.valueOf(c2Var.f181101g);
                String string = c2Var.f181102h.toString();
                kotlin.jvm.internal.o.g(string, "<set-?>");
                c2Var.f181102h = string;
                list.add(c2Var.a());
            }
        } else {
            for (c2 c2Var2 : list2) {
                CharSequence charSequence = c2Var2.f181101g;
                if (charSequence == null) {
                    charSequence = "";
                }
                boolean zY = wk5.n0.y(c2Var2.f181102h, key, true);
                boolean zY2 = wk5.n0.y(charSequence, key, true);
                if (zY || zY2) {
                    if (zY) {
                        c2Var2.f181102h = b(key, c2Var2.f181102h);
                    }
                    if (zY2) {
                        c2Var2.f181101g = b(key, charSequence);
                    }
                    list.add(c2Var2);
                }
            }
        }
        return list;
    }
}
