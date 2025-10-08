package dv1;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import cv1.n;
import kotlin.jvm.internal.o;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class i extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, View itemView) {
        super(lVar, itemView);
        o.g(itemView, "itemView");
    }

    @Override // dv1.h
    public void h(int i16, dw3 info) {
        o.g(info, "info");
        ImageView imageView = this.f216482d;
        o.f(imageView, "<get-icon>(...)");
        n.d(imageView, R.raw.icons_outlined_no_effect, imageView.getContext().getResources().getColor(R.color.FG_0));
        this.f216483e.setText(R.string.bv8);
    }
}
