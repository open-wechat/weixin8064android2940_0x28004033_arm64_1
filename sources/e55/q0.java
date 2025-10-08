package e55;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageButton;

/* loaded from: classes3.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f218874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(c1 c1Var) {
        super(0);
        this.f218874d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f218874d;
        WeImageButton weImageButton = (WeImageButton) c1Var.e().findViewById(R.id.b1f);
        weImageButton.setOnClickListener(new p0(c1Var));
        return weImageButton;
    }
}
