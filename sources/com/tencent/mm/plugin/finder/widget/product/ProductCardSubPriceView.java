package com.tencent.mm.plugin.finder.widget.product;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.p7;
import gf5.m4;
import is4.a;
import j42.n;
import jp2.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import v52.d5;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/finder/widget/product/ProductCardSubPriceView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "jp2/p", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ProductCardSubPriceView extends RelativeLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final float f128753m = a.a(a3.f181960a, 17.0f);

    /* renamed from: n, reason: collision with root package name */
    public static final float f128754n;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f128755d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f128756e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f128757f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f128758g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f128759h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f128760i;

    static {
        a.a(a3.f181960a, 15.0f);
        a.a(a3.f181960a, 14.0f);
        f128754n = a.a(a3.f181960a, 12.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardSubPriceView(Context context) {
        super(context);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e6p, (ViewGroup) this, false);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        addView(viewInflate, layoutParams);
        View viewFindViewById = findViewById(R.id.f42721l51);
        o.f(viewFindViewById, "findViewById(...)");
        this.f128755d = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f128756e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.l7g);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f128759h = textView;
        View viewFindViewById4 = findViewById(R.id.f42993tt0);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f128758g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.dio);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f128757f = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.u26);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f128760i = (TextView) viewFindViewById6;
        ((p7) ((d5) n0.c(d5.class))).getClass();
        n.b(textView, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(jp2.p r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.widget.product.ProductCardSubPriceView.a(jp2.p, java.lang.String):void");
    }

    public final p b(ProductCardSubPriceView productCardSubPriceView, p pVar) {
        productCardSubPriceView.a(pVar, "");
        productCardSubPriceView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (productCardSubPriceView.f128756e.getMeasuredWidth() + productCardSubPriceView.f128759h.getMeasuredWidth() + a.b(a3.f181960a, 8) <= pVar.f281748d) {
            return pVar;
        }
        m4 m4Var = pVar.f281745a;
        m4Var.getTitle();
        if (pVar.f281749e) {
            m4Var.getTitle();
            return b(productCardSubPriceView, p.a(pVar, null, 0.0f, 0.0f, 0, false, false, false, 111, null));
        }
        if (pVar.f281750f) {
            m4Var.getTitle();
            return b(productCardSubPriceView, p.a(pVar, null, 0.0f, 0.0f, 0, false, false, false, 95, null));
        }
        if (!pVar.f281751g) {
            return pVar;
        }
        m4Var.getTitle();
        return b(productCardSubPriceView, p.a(pVar, null, 0.0f, 0.0f, 0, false, false, false, 63, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardSubPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e6p, (ViewGroup) this, false);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        addView(viewInflate, layoutParams);
        View viewFindViewById = findViewById(R.id.f42721l51);
        o.f(viewFindViewById, "findViewById(...)");
        this.f128755d = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f128756e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.l7g);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f128759h = textView;
        View viewFindViewById4 = findViewById(R.id.f42993tt0);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f128758g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.dio);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f128757f = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.u26);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f128760i = (TextView) viewFindViewById6;
        ((p7) ((d5) n0.c(d5.class))).getClass();
        n.b(textView, false);
    }
}
