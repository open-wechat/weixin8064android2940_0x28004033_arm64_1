package i72;

import com.tencent.mm.R;
import tw4.u7;
import zd2.d4;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f267670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f267671e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(y2 y2Var, di5.l lVar) {
        super(1);
        this.f267670d = y2Var;
        this.f267671e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb6 = new StringBuilder("anchorCancelVisitorBattle, result: ");
        sb6.append(zBooleanValue);
        sb6.append(", curBattle: ");
        y2 y2Var = this.f267670d;
        sb6.append(((d4) y2Var.business(d4.class)).Y);
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", sb6.toString(), null);
        if (zBooleanValue) {
            y2Var.f268009n = true;
            y2.P3(y2Var, "AnchorExit");
            u7.h(y2Var.B3(), y2Var.B3().getResources().getString(R.string.iqq));
        }
        di5.l lVar = this.f267671e;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}
