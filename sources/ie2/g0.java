package ie2;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.R;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f269521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var) {
        super(0);
        this.f269521d = h0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, IOException {
        h0 h0Var = this.f269521d;
        View view = h0Var.f269528a;
        if (view == null) {
            kotlin.jvm.internal.o.o("bulletContent");
            throw null;
        }
        Drawable drawableE = fv4.a.e(view.getContext().getResources(), R.raw.icons_filled_shop, 0.0f);
        drawableE.setBounds(0, 0, h0Var.e(), h0Var.e());
        View view2 = h0Var.f269528a;
        if (view2 != null) {
            drawableE.setColorFilter(new PorterDuffColorFilter(view2.getContext().getResources().getColor(R.color.an), PorterDuff.Mode.SRC_ATOP));
            return new y45.n(drawableE, 1);
        }
        kotlin.jvm.internal.o.o("bulletContent");
        throw null;
    }
}
