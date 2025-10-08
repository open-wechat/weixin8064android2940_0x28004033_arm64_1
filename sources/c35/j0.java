package c35;

import android.support.v4.os.ResultReceiver;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f19402d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var) {
        super(0);
        this.f19402d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f19402d.getIntent().getParcelableExtra("key_result_receiver");
    }
}
