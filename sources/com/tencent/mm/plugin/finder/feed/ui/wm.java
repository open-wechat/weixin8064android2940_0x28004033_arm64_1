package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class wm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f104865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f104866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qp2.f f104867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI34 f104868g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm(String str, String str2, qp2.f fVar, OccupyFinderUI34 occupyFinderUI34) {
        super(1);
        this.f104865d = str;
        this.f104866e = str2;
        this.f104867f = fVar;
        this.f104868g = occupyFinderUI34;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("appid: ");
        sb6.append(this.f104865d);
        sb6.append(", openId: ");
        sb6.append(this.f104866e);
        sb6.append(", errType: ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errCode: ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(", errMsg: ");
        sb6.append(fVar != null ? fVar.f66522c : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderGameBind", sb6.toString(), null);
        this.f104867f.b();
        String str = fVar != null ? fVar.f66522c : null;
        boolean z16 = str == null || str.length() == 0;
        OccupyFinderUI34 occupyFinderUI34 = this.f104868g;
        if (!z16) {
            tw4.u7.m(occupyFinderUI34.getContext(), str);
        }
        occupyFinderUI34.finish();
        occupyFinderUI34.T6(-1, fVar != null ? fVar.f66522c : null);
        return oh5.f0.f319900a;
    }
}
