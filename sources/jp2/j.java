package jp2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.widget.product.ProductCardSubPriceView;
import gf5.m4;

/* loaded from: classes9.dex */
public final class j extends b {

    /* renamed from: d, reason: collision with root package name */
    public final ProductCardSubPriceView f281719d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, z config) {
        super(context, q.f281755h, config);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        this.f281719d = new ProductCardSubPriceView(context);
    }

    @Override // jp2.b
    public View b(m4 item) {
        kotlin.jvm.internal.o.g(item, "item");
        z zVar = this.f281707c;
        c cVar = zVar.f281778f;
        i iVar = cVar instanceof i ? (i) cVar : null;
        if (iVar == null) {
            iVar = new i(null, true, true, true);
        }
        int i16 = zVar.f281777e;
        String source = a();
        boolean z16 = iVar.f281716b;
        boolean z17 = iVar.f281717c;
        boolean z18 = iVar.f281718d;
        ProductCardSubPriceView productCardSubPriceView = this.f281719d;
        productCardSubPriceView.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        Context context = productCardSubPriceView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ProductCardSubPriceView productCardSubPriceView2 = new ProductCardSubPriceView(context);
        Float f16 = iVar.f281715a;
        productCardSubPriceView.a(productCardSubPriceView.b(productCardSubPriceView2, new p(item, f16 != null ? f16.floatValue() : ProductCardSubPriceView.f128753m, ProductCardSubPriceView.f128754n, i16, z16, z17, z18)), source);
        return productCardSubPriceView;
    }
}
