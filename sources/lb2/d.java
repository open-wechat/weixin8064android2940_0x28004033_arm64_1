package lb2;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import v72.u1;
import x52.nl;

/* loaded from: classes.dex */
public final class d extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f297351h;

    /* renamed from: i, reason: collision with root package name */
    public u1 f297352i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, di5.a confirmBlock) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(confirmBlock, "confirmBlock");
        this.f297351h = confirmBlock;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.f45091b31;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.cgv;
        Button button = (Button) q5.b.a(rootView, R.id.cgv);
        if (button != null) {
            i16 = R.id.faf;
            TextView textView = (TextView) q5.b.a(rootView, R.id.faf);
            if (textView != null) {
                this.f297352i = new u1((LinearLayout) rootView, button, textView);
                nl nlVar = nl.f420402a;
                textView.setText(this.f111732d.getString(R.string.dv7, ((o32.g) ((oh5.n) nl.G0).getValue()).p()));
                u1 u1Var = this.f297352i;
                if (u1Var == null) {
                    kotlin.jvm.internal.o.o("layoutBinding");
                    throw null;
                }
                u1Var.f379966b.setOnClickListener(new c(this));
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean n() {
        return true;
    }
}
