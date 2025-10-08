package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes6.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(b2 b2Var) {
        super(0);
        this.f427490d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        w1 w1Var = new w1();
        Activity context = this.f427490d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return new os0.k0((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class)), w1Var);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
