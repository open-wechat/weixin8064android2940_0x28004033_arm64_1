package d35;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f207870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(l3 l3Var) {
        super(0);
        this.f207870d = l3Var;
    }

    @Override // di5.a
    public Object invoke() {
        l3 l3Var = this.f207870d;
        View viewInflate = LayoutInflater.from(l3Var.getActivity()).inflate(R.layout.a0c, (ViewGroup) null);
        if (viewInflate == null) {
            return null;
        }
        l3Var.f207921d = viewInflate;
        return viewInflate;
    }
}
