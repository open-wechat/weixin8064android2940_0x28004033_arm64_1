package com.tencent.mm.model.gdpr;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a17;
import wq4.b73;
import wq4.yf5;

/* loaded from: classes4.dex */
public class d implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f66269a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f66270b;

    public d(e eVar, e65.b bVar) {
        this.f66270b = eVar;
        this.f66269a = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, o oVar) {
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        boolean z16 = i16 == 0 && i17 == 0 && ((yf5) fVar) != null;
        e65.b bVar = this.f66269a;
        e eVar = this.f66270b;
        if (!z16) {
            m2.e("MicroMsg.MPGdprPolicyUtil", "onGetAuthCgiBack, business(%s), appId(%s), back(%d %d %s)", eVar.f66271a.f66263d, eVar.f66272b, Integer.valueOf(i17), Integer.valueOf(i16), str);
            eVar.f66273c.a(0);
            bVar.a(Boolean.FALSE);
            return;
        }
        b73 b73Var = (b73) fVar;
        if (b73Var.f395345d == null) {
            a17 a17Var = new a17();
            b73Var.f395345d = a17Var;
            a17Var.f394360d = -1;
        }
        m2.j("MicroMsg.MPGdprPolicyUtil", "onGetAuthCgiBack, business(%s), appId(%s), back(%d %d)", eVar.f66271a.f66263d, eVar.f66272b, Integer.valueOf(b73Var.f395345d.f394360d), Integer.valueOf(b73Var.f395346e));
        if (b73Var.f395345d.f394360d != 0) {
            eVar.f66273c.a(0);
            bVar.a(Boolean.FALSE);
        } else if (b73Var.f395346e <= 0) {
            bVar.c(Boolean.TRUE);
        } else {
            eVar.f66273c.a(0);
            bVar.a(Boolean.FALSE);
        }
    }
}
