package c35;

import android.support.v4.os.ResultReceiver;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f19399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar) {
        super(0);
        this.f19399d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f19399d.getIntent().getParcelableExtra("key_result_receiver");
    }
}
