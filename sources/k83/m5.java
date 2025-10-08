package k83;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastBigView f287516d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(ScreenCastBigView screenCastBigView) {
        super(0);
        this.f287516d = screenCastBigView;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f287516d.getLayoutInflater().inflate(R.layout.c3i, (ViewGroup) this.f287516d, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        if (this.f287516d.f141552i) {
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.jwu);
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.bdt);
            }
            TextView textView = (TextView) viewInflate.findViewById(R.id.jwv);
            if (textView != null) {
                textView.setText(R.string.h2s);
            }
            viewInflate.setRotation(90.0f);
        }
        this.f287516d.addView(viewInflate, new FrameLayout.LayoutParams(this.f287516d.getResources().getDimensionPixelSize(R.dimen.c4), this.f287516d.getResources().getDimensionPixelSize(R.dimen.c4), 17));
        ScreenCastBigView screenCastBigView = this.f287516d;
        screenCastBigView.f141548e = 4;
        screenCastBigView.f141551h = viewInflate;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ScreenCastBigView", "show ori dialog", null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        l5 l5Var = new l5(this.f287516d, viewInflate);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(l5Var, 3000L, false);
        return oh5.f0.f319900a;
    }
}
