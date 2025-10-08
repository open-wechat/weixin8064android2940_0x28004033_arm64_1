package com.tencent.mm.modelavatar;

import android.graphics.Bitmap;
import android.os.Looper;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.Stack;
import nt0.w1;
import rg0.j1;
import wq4.fp3;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes8.dex */
public class r implements com.tencent.mm.modelbase.u0 {

    /* renamed from: o */
    public static final int f66419o = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_avatar_max_retry_download_count, 5);

    /* renamed from: d */
    public boolean f66420d;

    /* renamed from: h */
    public volatile String f66424h;

    /* renamed from: e */
    public final Set f66421e = Collections.synchronizedSet(new HashSet());

    /* renamed from: f */
    public final rj.j f66422f = new mn0.i(400);

    /* renamed from: g */
    public final Stack f66423g = new Stack();

    /* renamed from: i */
    public final Set f66425i = new HashSet();

    /* renamed from: m */
    public final rj.j f66426m = new mn0.i(200);

    /* renamed from: n */
    public final e4 f66427n = new e4(Looper.getMainLooper(), (d4) new k(this), false);

    public r() {
        this.f66420d = false;
        j1.d().a(123, this);
        this.f66420d = false;
        this.f66424h = w1.s();
    }

    public void a() {
        while (true) {
            Stack stack = this.f66423g;
            if (stack.size() <= 0) {
                return;
            }
            this.f66421e.remove(stack.pop());
        }
    }

    public void b(String str) {
        ((rd5.t0) rd5.t0.f344539d).g(new h(this, str));
    }

    public void c(String str) {
        if (x8.K0(str)) {
            return;
        }
        try {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_contact_get_check_avatar_expire_sw, 1) == 1 && ((on0.f) this.f66422f).keySet().contains(str)) {
                ((rd5.t0) rd5.t0.f344539d).g(new i(this, str));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AvatarService", "checkAvatarUpdateExpire %s", e16.getMessage());
        }
    }

    public final void d(s0 s0Var, int i16, int i17) {
        HashSet hashSet;
        HashSet hashSet2;
        q0 q0VarQ0;
        HashSet hashSet3;
        Iterator it;
        oh5 oh5Var;
        com.tencent.mm.protobuf.g gVar;
        HashSet hashSet4 = new HashSet();
        LinkedList linkedList = s0Var.f66433f;
        if (linkedList != null) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                fp3 fp3Var = (fp3) it5.next();
                if (fp3Var == null || (oh5Var = fp3Var.f399273e) == null) {
                    hashSet3 = hashSet4;
                    it = it5;
                    m2.j("MicroMsg.AvatarService", "error p is null or username is null %s", fp3Var);
                } else {
                    String str = oh5Var.f406577d;
                    nh5 nh5Var = fp3Var.f399272d;
                    if (nh5Var == null || (gVar = nh5Var.f405660f) == null || gVar.f181696a == null) {
                        hashSet3 = hashSet4;
                        it = it5;
                        m2.s("MicroMsg.AvatarService", "DoScene is OK, but data is empty:%s", str);
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.idkeyStat(138L, 11L, 1L, true);
                        g0Var.c(14058, 100001, 11, "", 0, str, "", -1, "", "", -1);
                    } else {
                        hashSet4.add(str);
                        q0 q0Var = new q0();
                        q0Var.f66410a = str;
                        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var2.idkeyStat(138L, 43L, 1L, true);
                        it = it5;
                        hashSet3 = hashSet4;
                        g0Var2.c(14058, 100001, 43, "", 0, str, "", -1, "", "", -1);
                        h(new p(this, q0Var, fp3Var.f399272d.f405660f.f181696a));
                    }
                }
                it5 = it;
                hashSet4 = hashSet3;
            }
            hashSet = hashSet4;
        } else {
            hashSet = hashSet4;
            m2.e("MicroMsg.AvatarService", "scene resp is null", null);
        }
        LinkedList linkedList2 = s0Var.f66432e;
        if (linkedList2 != null) {
            Iterator it6 = linkedList2.iterator();
            while (it6.hasNext()) {
                oh5 oh5Var2 = (oh5) it6.next();
                if (oh5Var2 != null) {
                    String str2 = oh5Var2.f406577d;
                    hashSet2 = hashSet;
                    if (!hashSet2.contains(str2)) {
                        if (i16 == 0 && i17 == 0) {
                            m2.s("MicroMsg.AvatarService", "DoScene is OK, but resp data is empty:%s", str2);
                            q0 q0Var2 = new q0();
                            q0Var2.f66410a = str2;
                            h(new q(this, q0Var2));
                        } else {
                            r0 r0VarG = g();
                            if (r0VarG != null && (q0VarQ0 = r0VarG.q0(str2)) != null && q0VarQ0.f66411b == 4) {
                                m2.s("MicroMsg.AvatarService", "DoScene is fail, try reset imgFlag:%s", str2);
                                q0VarQ0.f66411b = 3;
                                r0VarG.x0(q0VarQ0);
                            }
                            this.f66421e.remove(str2);
                        }
                    }
                } else {
                    hashSet2 = hashSet;
                }
                hashSet = hashSet2;
            }
        }
    }

    public final y e() {
        if (j1.b().m()) {
            return b1.da();
        }
        return null;
    }

    public Bitmap f(String str, boolean z16, int i16, e eVar) {
        Bitmap bitmapO0;
        y yVarE = e();
        if (yVarE != null) {
            if (i16 < 0 || i16 <= 5) {
                bitmapO0 = null;
            } else {
                bitmapO0 = yVarE.i(String.format("%s$$%d", str, Integer.valueOf(i16)));
                if (bitmapO0 != null) {
                    m2.j("MicroMsg.AvatarService", "find custom corner avatar, custom corner %d", Integer.valueOf(i16));
                    c(str);
                    return bitmapO0;
                }
                m2.j("MicroMsg.AvatarService", "can not find custom corner avatar, custom corner %d", Integer.valueOf(i16));
            }
            if (bitmapO0 == null) {
                bitmapO0 = yVarE.i(str);
            }
        } else {
            bitmapO0 = null;
        }
        if (bitmapO0 != null) {
            if (i16 >= 0 && i16 > 5) {
                m2.j("MicroMsg.AvatarService", "create custom corner avatar, custom corner %d", Integer.valueOf(i16));
                bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapO0, false, i16);
                yVarE.p(String.format("%s$$%d", str, Integer.valueOf(i16)), bitmapO0);
            }
            c(str);
            return bitmapO0;
        }
        if (z16) {
            c(str);
            return null;
        }
        Set set = this.f66421e;
        if (set.contains(str)) {
            c(str);
            return null;
        }
        set.add(str);
        h(new n(this, str, eVar));
        return null;
    }

    public final r0 g() {
        if (j1.b().m()) {
            return b1.ma();
        }
        return null;
    }

    public final int h(k6 k6Var) {
        if (k6Var == null) {
            return -1;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new j(this, k6Var));
        return 1;
    }

    public String i(String str) {
        String str2;
        if (x8.K0(str)) {
            return "";
        }
        try {
            str2 = String.format("%s%x_%s", "ammURL_", Integer.valueOf(str.hashCode()), str.substring(str.length() - 24, str.length() - 4));
        } catch (Exception unused) {
            str2 = String.format("%s%x_", "ammURL_", Integer.valueOf(str.hashCode()));
        }
        ((on0.f) this.f66426m).put(str2, str);
        return str2;
    }

    public void j(String str) {
        h(new n(this, str));
    }

    public void k(String str, q0 q0Var) {
        if (x8.K0(q0Var.d())) {
            b1.da().m(str, false);
            b1.da().m(str, true);
        } else {
            q0Var.f66417h = 1;
        }
        b1.ma().x0(q0Var);
        e eVar = new e();
        eVar.f66336c = q0Var.f66411b != 4;
        h(new n(this, str, eVar));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var != null && n1Var.getType() == 123 && (n1Var instanceof s0)) {
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(138L, 12L, 1L, true);
                g0Var.c(14058, 100001, 12, "", 0, "", "", -1, "", "", -1);
            }
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(138L, 45L, 1L, true);
            g0Var2.c(14058, 100001, 45, "", 0, "", "", -1, "", "", -1);
            try {
                d((s0) n1Var, i16, i17);
            } catch (NullPointerException e16) {
                m2.e("MicroMsg.AvatarService", "[onSceneEnd] NullPointerException:%s", e16);
            }
            this.f66420d = false;
            if (this.f66423g.isEmpty()) {
                return;
            }
            this.f66427n.c(0L, 0L);
        }
    }
}
