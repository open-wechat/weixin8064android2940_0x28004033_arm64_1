package com.tencent.mm.ui.chatting;

/* loaded from: classes10.dex */
public class a9 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mv0.e f186735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c9 f186736e;

    public a9(c9 c9Var, mv0.e eVar) {
        this.f186736e = c9Var;
        this.f186735d = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        String str = (String) obj2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "show %s, %s", bool, str);
        if (!bool.booleanValue() || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        jt1.b bVar = new jt1.b(null, null, null, false, 0, null, 63, null);
        bVar.f284126f = str;
        mv0.e eVar = this.f186735d;
        if (eVar.f307213s.f307242e == null) {
            return null;
        }
        c9.b(this.f186736e, eVar, bVar);
        return null;
    }
}
