package com.tencent.mm.ui.chatting;

/* loaded from: classes10.dex */
public class b9 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mv0.e f186855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c9 f186856e;

    public b9(c9 c9Var, mv0.e eVar) {
        this.f186856e = c9Var;
        this.f186855d = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        String str = (String) obj2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "show %s, data:%s", bool, str);
        if (bool.booleanValue() && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            c9.b(this.f186856e, this.f186855d, null);
        }
        return null;
    }
}
