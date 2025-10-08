package ox0;

import android.content.Intent;
import android.os.ResultReceiver;

/* loaded from: classes7.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f322975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(c1 c1Var) {
        super(0);
        this.f322975d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f322975d.f322836a.getIntent();
        if (intent != null) {
            return (ResultReceiver) intent.getParcelableExtra("key_result_receiver");
        }
        return null;
    }
}
