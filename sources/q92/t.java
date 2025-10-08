package q92;

import android.view.View;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f333961d;

    /* renamed from: e */
    public final /* synthetic */ String f333962e;

    /* renamed from: f */
    public final /* synthetic */ boolean f333963f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b0 b0Var, String str, boolean z16) {
        super(0);
        this.f333961d = b0Var;
        this.f333962e = str;
        this.f333963f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f333961d;
        int childCount = b0Var.f333882g.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = b0Var.f333882g.getChildAt(i16);
            if (childAt != null && (childAt instanceof gb2.s)) {
                gb2.s sVar = (gb2.s) childAt;
                xd2.p curBindLinkMicUser = sVar.getCurBindLinkMicUser();
                if (kotlin.jvm.internal.o.b(curBindLinkMicUser != null ? curBindLinkMicUser.f422719a : null, this.f333962e)) {
                    sVar.X(this.f333963f);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
