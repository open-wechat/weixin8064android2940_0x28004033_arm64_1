package dv1;

import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.o;
import pu4.p;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class k extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, View itemView) {
        super(lVar, itemView);
        o.g(itemView, "itemView");
    }

    @Override // dv1.h
    public void h(int i16, dw3 info) {
        o.g(info, "info");
        fj0.d dVar = p.f330820a;
        gj0.c cVarA = p.f330820a.a(new pu4.a(info));
        ImageView imageView = this.f216482d;
        o.f(imageView, "<get-icon>(...)");
        cVarA.c(imageView);
        this.f216483e.setText(info.f397706f);
    }
}
