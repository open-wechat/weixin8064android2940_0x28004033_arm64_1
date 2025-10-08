package com.tencent.mm.smiley;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.util.SparseArray;
import com.tencent.mm.feature.emoji.api.v6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.SmileyInfo;
import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public class d1 implements v6 {

    /* renamed from: f */
    public static d1 f182748f;

    /* renamed from: g */
    public static final String f182749g = lq.s.f299225a.a() + "panel/";

    /* renamed from: a */
    public String f182750a = "";

    /* renamed from: b */
    public boolean f182751b = false;

    /* renamed from: c */
    public final List f182752c;

    /* renamed from: d */
    public final SparseArray f182753d;

    /* renamed from: e */
    public final String f182754e;

    public d1(Context context) {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.f182752c = listSynchronizedList;
        SparseArray sparseArray = new SparseArray();
        this.f182753d = sparseArray;
        listSynchronizedList.clear();
        sparseArray.clear();
        this.f182754e = k2.d();
    }

    public static d1 b() {
        if (f182748f == null) {
            synchronized (d1.class) {
                if (f182748f == null) {
                    f182748f = new d1(a3.f181960a);
                }
            }
        }
        d1 d1Var = f182748f;
        synchronized (d1Var) {
            if (!d1Var.f182751b && (!a3.q() || rg0.j1.a())) {
                d1Var.e();
            }
        }
        return f182748f;
    }

    public boolean a(String str) {
        if (x8.K0(str)) {
            return false;
        }
        synchronized (this.f182752c) {
            Iterator it = this.f182752c.iterator();
            while (it.hasNext()) {
                if (x8.D0(((SmileyPanelConfigInfo) it.next()).field_key, str)) {
                    return true;
                }
            }
            return false;
        }
    }

    public Drawable c(String str) {
        a2 a2Var = null;
        if (x8.K0(str)) {
            return null;
        }
        SmileyInfo smileyInfoF = s1.a().f(str);
        if (smileyInfoF != null) {
            s1 s1VarA = s1.a();
            s1VarA.getClass();
            int i16 = smileyInfoF.field_position;
            return i16 >= 0 ? s1VarA.c(i16) : s1VarA.b(smileyInfoF.field_fileName);
        }
        g gVarB = g.b();
        g.b().getClass();
        boolean z16 = p0.f182848d;
        k0.f182819a.getClass();
        if (!(str.length() == 0)) {
            p pVar = m.f182826a;
            int length = str.length();
            r rVar = new r(pVar.f182847e);
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            rVar.a(str, 0, length, new o(h0Var));
            z0 z0Var = (z0) h0Var.f292782d;
            if (z0Var != null && (z0Var instanceof a2)) {
                a2Var = (a2) z0Var;
            }
        }
        gVarB.getClass();
        int i17 = e.f182757b;
        return d.f182746a.a(a2Var, true);
    }

    public String d(String str) {
        if (x8.K0(str)) {
            return "";
        }
        SmileyInfo smileyInfoF = s1.a().f(str);
        if (smileyInfoF == null) {
            return str;
        }
        String str2 = this.f182754e;
        return (!str2.equals("zh_CN") || x8.K0(smileyInfoF.field_cnValue)) ? ((str2.equals("zh_TW") || str2.equals("zh_HK")) && !x8.K0(smileyInfoF.field_twValue)) ? smileyInfoF.field_twValue : smileyInfoF.field_enValue : smileyInfoF.field_cnValue;
    }

    public synchronized void e() {
        m2.j("MicroMsg.MergerSmileyManager", "updateSmileyPanelInfo", null);
        this.f182752c.clear();
        this.f182750a = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().A();
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder();
        String str = f182749g;
        sb6.append(str);
        sb6.append("config.conf");
        int iD = lq.t.d(sb6.toString());
        int iD2 = lq.t.d("assets:///panel/config.conf");
        final String str2 = str + this.f182750a;
        final String str3 = "assets:///panel/" + this.f182750a;
        m2.j("MicroMsg.MergerSmileyManager", "updateSmileyPanelInfo: local:%s, asset:%s", Integer.valueOf(iD), Integer.valueOf(iD2));
        if (iD > 0 && iD >= iD2 && w6.k(str2)) {
            arrayList = lq.t.a(new r6(str2));
            m2.j("MicroMsg.MergerSmileyManager", "updateSmileyPanelInfo: localSize %s", Integer.valueOf(arrayList.size()));
        }
        if (arrayList.size() <= 0) {
            arrayList = lq.t.a(new r6(str3));
            if (arrayList.size() < 50) {
                m2.j("MicroMsg.MergerSmileyManager", "updateSmileyPanelInfo: from asset xml %s", Integer.valueOf(arrayList.size()));
                try {
                    m2.j("MicroMsg.MergerSmileyManager", "updateSmileyPanelInfo: %s", w6.N("assets:///panel/" + this.f182750a));
                } catch (Exception e16) {
                    m2.n("MicroMsg.MergerSmileyManager", e16, "", new Object[0]);
                }
            }
        }
        if (arrayList.isEmpty()) {
            m2.j("MicroMsg.MergerSmileyManager", "smiley panel list is null.", null);
        } else {
            Set setKeySet = s1.a().f182901i.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
            List listQ0 = ph5.n0.Q0(setKeySet);
            int size = arrayList.size();
            int i16 = 0;
            for (int i17 = 0; i17 < size; i17++) {
                SmileyPanelConfigInfo smileyPanelConfigInfo = (SmileyPanelConfigInfo) arrayList.get(i17);
                String str4 = smileyPanelConfigInfo.field_key;
                if (str4.matches("^(?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?$")) {
                    String str5 = new String(Base64.decode(str4, 0));
                    smileyPanelConfigInfo.field_key = str5;
                    str4 = str5;
                }
                if (!str4.startsWith("[") || listQ0.contains(str4)) {
                    this.f182752c.add(smileyPanelConfigInfo);
                    this.f182753d.put(i16, smileyPanelConfigInfo);
                    i16++;
                } else {
                    m2.j("MicroMsg.MergerSmileyManager", "no smiley info. key:%s", str4);
                }
            }
            if (!w6.k(str2)) {
                ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.smiley.d1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (w6.v(d1.f182749g)) {
                            w6.c(str3, str2);
                        }
                    }
                });
            }
        }
        this.f182751b = true;
    }
}
