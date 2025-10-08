package c72;

import android.view.View;
import md2.k4;

/* loaded from: classes13.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f20041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(l2 l2Var) {
        super(1);
        this.f20041d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        if (!((Boolean) obj).booleanValue() && (view = this.f20041d.f20099c) != null) {
            k4.f304092a.Q2(view);
        }
        return oh5.f0.f319900a;
    }
}
