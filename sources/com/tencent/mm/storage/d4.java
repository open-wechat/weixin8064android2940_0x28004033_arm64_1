package com.tencent.mm.storage;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class d4 {

    /* renamed from: j */
    public static final d4 f183316j = new d4();

    /* renamed from: b */
    public String f183318b;

    /* renamed from: a */
    public boolean f183317a = false;

    /* renamed from: c */
    public final HashMap f183319c = new HashMap();

    /* renamed from: d */
    public final HashMap f183320d = new HashMap();

    /* renamed from: e */
    public final HashMap f183321e = new HashMap();

    /* renamed from: f */
    public final HashMap f183322f = new HashMap();

    /* renamed from: g */
    public final HashMap f183323g = new HashMap();

    /* renamed from: h */
    public int f183324h = 0;

    /* renamed from: i */
    public final Comparator f183325i = new e4(this);

    public final void a(ArrayList arrayList, int i16) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            uu4.j jVar = (uu4.j) it.next();
            String str = jVar.field_desc;
            String str2 = jVar.field_md5;
            String str3 = jVar.field_lang;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                String lowerCase = str.toLowerCase();
                HashMap map = this.f183322f;
                if (map.containsKey(lowerCase)) {
                    ArrayList arrayList2 = (ArrayList) map.get(lowerCase);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(new g4(this, str2, i16, -1, -1));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new g4(this, str2, i16, -1, -1));
                    map.put(lowerCase, arrayList3);
                }
                boolean zEquals = str3.equals(this.f183318b);
                HashMap map2 = this.f183319c;
                if (zEquals) {
                    map2.put(str2, lowerCase);
                } else if (str3.equals("default") && !map2.containsKey(str2)) {
                    map2.put(str2, lowerCase);
                }
            }
        }
    }

    public final void b() {
        HashMap map = this.f183319c;
        if (map != null) {
            map.clear();
        }
        HashMap map2 = this.f183320d;
        if (map2 != null) {
            map2.clear();
        }
        HashMap map3 = this.f183321e;
        if (map3 != null) {
            map3.clear();
        }
        synchronized (this) {
            this.f183322f.clear();
            this.f183323g.clear();
        }
    }

    public String c(String str) {
        HashMap map = this.f183319c;
        if (map != null && map.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiDescNewMgr", "getCurLangDesc: from map", null);
            return (String) map.get(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiDescNewMgr", "getCurLangDesc: from db", null);
        uu4.k kVarA = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).da().a();
        kVarA.getClass();
        String str2 = String.format("select %s from %s where %s=?", "desc", "EmojiInfoDesc", "md5_lang");
        String[] strArr = {str + com.tencent.mm.sdk.platformtools.k2.d().toLowerCase()};
        ht4.i0 i0Var = kVarA.f376134d;
        Cursor cursorA = i0Var.a(str2, strArr, 2);
        String string = cursorA.moveToFirst() ? cursorA.getString(cursorA.getColumnIndex("desc")) : null;
        cursorA.close();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            Cursor cursorA2 = i0Var.a(str2, new String[]{str + "default"}, 2);
            if (cursorA2.moveToFirst()) {
                string = cursorA2.getString(cursorA2.getColumnIndex("desc"));
            }
            cursorA2.close();
        }
        return string;
    }

    public boolean d() {
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_custom_emoji_recognition, false) || ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            return false;
        }
        String str = (String) rg0.j1.u().d().l(274436, null);
        return !com.tencent.mm.sdk.platformtools.x8.K0(str) && str.toUpperCase().equals("CN");
    }

    public boolean e() {
        return (!d() || l4.f183600d.aa() || (nt0.w1.k() & 1152921504606846976L) == 0) ? false : true;
    }

    public final boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.f183323g.containsKey(str)) {
            return true;
        }
        if (this.f183324h <= 0 || str.length() > 32 || e()) {
            return false;
        }
        int iA = com.tencent.mm.ui.tools.q3.a(str);
        return (iA <= 0 || iA != str.length()) ? str.length() + iA >= this.f183324h * 2 : str.length() >= this.f183324h;
    }

    public void g() {
        ((rd5.t0) rd5.t0.f344539d).h(new f4(this), "MicroMsg.emoji.EmojiDescNewMgr|newinit");
    }

    public void h(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiDescNewMgr", "setCustomEmotionRecognitionEnabled: enabled=" + z16, null);
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new uu4.g0(z16, null), 3, null);
        long jK = nt0.w1.k();
        Long lValueOf = Long.valueOf(z16 ? jK | 1152921504606846976L : jK & (-1152921504606846977L));
        rg0.j1.i();
        rg0.j1.u().d().w(147457, lValueOf);
        g();
    }

    public final String i(String str) {
        String strReplace = str.toLowerCase().replace(" ", "");
        if (strReplace == null) {
            return null;
        }
        char[] charArray = strReplace.toCharArray();
        for (int i16 = 0; i16 < charArray.length; i16++) {
            char c16 = charArray[i16];
            if (c16 == '\u3000') {
                charArray[i16] = ' ';
            } else if (c16 > '\uff00' && c16 < '\uff5f') {
                charArray[i16] = (char) (c16 - '\ufee0');
            }
        }
        return new String(charArray);
    }
}
