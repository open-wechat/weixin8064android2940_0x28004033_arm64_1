package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import wq4.g43;

/* loaded from: classes13.dex */
public class s2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ t2 f90654a;

    /* renamed from: b */
    public final /* synthetic */ String f90655b;

    /* renamed from: c */
    public final /* synthetic */ u2 f90656c;

    public s2(u2 u2Var, t2 t2Var, String str) {
        this.f90656c = u2Var;
        this.f90654a = t2Var;
        this.f90655b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        if (i16 != 0 || i17 != 0 || (fVar = oVar.f66621b.f66604a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceSessionMgr", "hy: get sessionkey fail,errType:" + i16 + ",errCode:" + i17, null);
            this.f90656c.a(i16, i17, str, null, false, this.f90654a);
            return;
        }
        q2 q2Var = new q2();
        q2Var.f90636a = ((g43) fVar).f399607d;
        boolean z16 = x8.f182599a;
        q2Var.f90638c = SystemClock.elapsedRealtime();
        q2Var.f90637b = r13.f399609f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceSessionMgr", "hy: getSession sessionKey: %s", q2Var);
        ((ConcurrentHashMap) this.f90656c.f90666a).put(this.f90655b, q2Var);
        this.f90656c.a(0, 0, "", q2Var, true, this.f90654a);
    }
}
