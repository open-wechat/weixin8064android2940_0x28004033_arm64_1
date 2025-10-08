package ul2;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import oh5.f0;
import tw4.u7;
import zd2.v0;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f374009d;

    /* renamed from: e */
    public final /* synthetic */ boolean f374010e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, boolean z16) {
        super(0);
        this.f374009d = tVar;
        this.f374010e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f374009d;
        if (!((v0) tVar.S0().a(v0.class)).A5) {
            ViewGroup viewGroup = tVar.f3734d;
            boolean z16 = this.f374010e;
            if (z16 || tVar.t1() <= 0) {
                ((v0) tVar.S0().a(v0.class)).A5 = true;
                if (z16) {
                    ((v0) tVar.S0().a(v0.class)).f444263z5 = ((v0) tVar.S0().a(v0.class)).f444257y5;
                }
                TextView textView = tVar.f374018s;
                if (textView != null) {
                    textView.setText(viewGroup.getContext().getResources().getString(R.string.d2c));
                }
                WeImageView weImageView = tVar.f374020u;
                if (weImageView != null) {
                    weImageView.setVisibility(0);
                }
                u7.h(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.d2c));
            } else {
                ((v0) tVar.S0().a(v0.class)).A5 = false;
                TextView textView2 = tVar.f374018s;
                if (textView2 != null) {
                    textView2.setText(viewGroup.getContext().getResources().getString(R.string.d2b, String.valueOf(tVar.t1())));
                }
            }
        }
        return f0.f319900a;
    }
}
