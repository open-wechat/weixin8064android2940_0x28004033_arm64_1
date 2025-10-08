package rt2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f349431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var) {
        super(0);
        this.f349431d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f349431d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (p0) zVar.a((AppCompatActivity) context).e(p0.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
