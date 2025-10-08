package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import wq4.cn6;

/* loaded from: classes13.dex */
public class l4 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ m4 f140891a;

    /* renamed from: b */
    public final /* synthetic */ String f140892b;

    /* renamed from: c */
    public final /* synthetic */ n4 f140893c;

    public l4(n4 n4Var, m4 m4Var, String str) {
        this.f140893c = n4Var;
        this.f140891a = m4Var;
        this.f140892b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        if (i16 != 0 || i17 != 0 || (fVar = oVar.f66621b.f66604a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkSessionMgr", "hy: get sessionkey fail,errType:" + i16 + ",errCode:" + i17, null);
            this.f140893c.a(i16, i17, str, null, false, this.f140891a);
            return;
        }
        j4 j4Var = new j4();
        j4Var.f140864a = ((cn6) fVar).f396599d.i();
        boolean z16 = x8.f182599a;
        j4Var.f140866c = SystemClock.elapsedRealtime();
        j4Var.f140865b = 0L;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkSessionMgr", "hy: getSession sessionKey: %s", j4Var);
        ((ConcurrentHashMap) this.f140893c.f140932a).put(this.f140892b, j4Var);
        this.f140893c.a(0, 0, "", j4Var, true, this.f140891a);
    }
}
