package c35;

import android.support.v4.os.ResultReceiver;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f19453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar) {
        super(0);
        this.f19453d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f19453d.getIntent().getParcelableExtra("key_result_receiver");
    }
}
