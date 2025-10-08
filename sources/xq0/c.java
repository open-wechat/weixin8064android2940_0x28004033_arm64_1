package xq0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(WeImageView view, z controller) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(controller, "controller");
        view.setOnClickListener(new b(controller));
        view.setEnableColorFilter(false);
        b(R.drawable.ckw);
    }

    public final void b(int i16) {
        View view = this.f426200d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        ((WeImageView) view).setImageResource(i16);
    }
}
