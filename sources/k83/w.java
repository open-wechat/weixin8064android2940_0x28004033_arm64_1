package k83;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a1 a1Var) {
        super(0);
        this.f287659d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(((Number) ((oh5.n) r0.f287280v).getValue()).intValue() - this.f287659d.f287265d.getResources().getDimension(R.dimen.a6z));
    }
}
