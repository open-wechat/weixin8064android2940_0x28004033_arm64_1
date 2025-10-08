package e55;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f218905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(c1 c1Var) {
        super(0);
        this.f218905d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f218905d;
        View viewInflate = LayoutInflater.from(c1Var.f218719a).inflate(R.layout.e88, (ViewGroup) null);
        ViewParent parent = c1Var.f218719a.findViewById(R.id.jlt).getParent().getParent().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
        return viewInflate;
    }
}
