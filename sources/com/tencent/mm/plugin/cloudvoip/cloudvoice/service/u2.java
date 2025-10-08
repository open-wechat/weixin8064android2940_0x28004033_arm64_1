package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.f43;
import wq4.g43;

/* loaded from: classes13.dex */
public class u2 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f90666a = new ConcurrentHashMap(1);

    public final void a(int i16, int i17, String str, q2 q2Var, boolean z16, t2 t2Var) {
        o2.INSTANCE.m(new r2(this, t2Var, i16, i17, str, q2Var, z16));
    }

    public void b(String str, String str2, t2 t2Var) {
        Map map = this.f90666a;
        q2 q2Var = (q2) ((ConcurrentHashMap) map).get(str);
        if (q2Var != null && q2Var.a()) {
            if (t2Var != null) {
                a(0, 0, "", q2Var, false, t2Var);
                return;
            }
            return;
        }
        ((ConcurrentHashMap) map).remove(str);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new f43();
        lVar.f66575b = new g43();
        lVar.f66577d = 2985;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getcloudimsession";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        f43 f43Var = (f43) oVarA.f66620a.f66594a;
        f43Var.f398754d = str;
        f43Var.f398755e = str2;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new s2(this, t2Var, str));
    }

    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceSessionMgr", "hy: on exit", null);
        if (x8.K0(str)) {
            return;
        }
        ((ConcurrentHashMap) this.f90666a).remove(str);
    }
}
