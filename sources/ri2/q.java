package ri2;

import android.os.Looper;
import androidx.recyclerview.widget.e3;
import oh5.f0;

/* loaded from: classes14.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f346364d;

    /* renamed from: e */
    public final /* synthetic */ s f346365e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(int i16, s sVar) {
        super(2);
        this.f346364d = i16;
        this.f346365e = sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        e3 e3Var = (e3) obj2;
        if (jLongValue >= this.f346364d) {
            if (((e3Var == null || e3Var.f7703g) ? false : true) && Looper.getMainLooper().isCurrentThread()) {
                s sVar = this.f346365e;
                sVar.f346373m += jLongValue;
                sVar.f346374n++;
            }
        }
        return f0.f319900a;
    }
}
