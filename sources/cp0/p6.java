package cp0;

import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class p6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f204980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(q6 q6Var) {
        super(0);
        this.f204980d = q6Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(js4.m.a(this.f204980d.getContext()).getDimensionPixelSize(R.dimen.age));
    }
}
