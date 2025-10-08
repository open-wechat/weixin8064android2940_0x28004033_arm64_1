package tb4;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n1 f363173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(n1 n1Var) {
        super(0);
        this.f363173d = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        n1 n1Var = this.f363173d;
        return LayoutInflater.from(n1Var.f363216d.getContext()).inflate(R.layout.a5p, (ViewGroup) n1Var.f363221i, false);
    }
}
