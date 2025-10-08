package i72;

import qb2.h4;
import zd2.d4;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f267695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f267696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f267697f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(y2 y2Var, h4 h4Var, di5.l lVar) {
        super(1);
        this.f267695d = y2Var;
        this.f267696e = h4Var;
        this.f267697f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "anchorFinishVisitorBattle, result: " + zBooleanValue + ", curBattle: " + ((d4) this.f267695d.business(d4.class)).Y + ' ', null);
        if (zBooleanValue) {
            this.f267696e.f334436c = 0;
        }
        di5.l lVar = this.f267697f;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}
