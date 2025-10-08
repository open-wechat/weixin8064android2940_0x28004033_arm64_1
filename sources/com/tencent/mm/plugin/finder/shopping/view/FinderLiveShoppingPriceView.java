package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.sj;
import is4.a;
import j42.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qd2.m0;
import vb5.w;
import zk2.i5;
import zk2.j5;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u000f\u0010B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingPriceView;", "Landroid/widget/RelativeLayout;", "Lvb5/w;", "Landroid/widget/TextView;", "h", "Landroid/widget/TextView;", "getSellPrice", "()Landroid/widget/TextView;", "sellPrice", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "zk2/i5", "zk2/j5", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveShoppingPriceView extends RelativeLayout implements w {

    /* renamed from: i */
    public static final i5 f118899i = new i5(null);

    /* renamed from: m */
    public static final float f118900m;

    /* renamed from: n */
    public static final float f118901n;

    /* renamed from: o */
    public static final float f118902o;

    /* renamed from: p */
    public static final j5 f118903p;

    /* renamed from: q */
    public static final j5 f118904q;

    /* renamed from: d */
    public final TextView f118905d;

    /* renamed from: e */
    public final TextView f118906e;

    /* renamed from: f */
    public final TextView f118907f;

    /* renamed from: g */
    public final TextView f118908g;

    /* renamed from: h, reason: from kotlin metadata */
    public final TextView sellPrice;

    static {
        float fA = a.a(a3.f181960a, 17.0f);
        f118900m = a.a(a3.f181960a, 15.0f);
        f118901n = a.a(a3.f181960a, 14.0f);
        float fA2 = a.a(a3.f181960a, 12.0f);
        f118902o = fA2;
        f118903p = new j5(fA, fA2, fA2, fA2, true, true, fA2, true, a.B(a3.f181960a), false, false, false, 3584, null);
        f118904q = new j5(fA2, 0.0f, 0.0f, 0.0f, false, false, 0.0f, false, a.B(a3.f181960a), false, false, false, 3584, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingPriceView(Context context) {
        super(context);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.azj, (ViewGroup) this, false);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        addView(viewInflate, layoutParams);
        View viewFindViewById = findViewById(R.id.l51);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(R.id.l7g);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.sellPrice = textView;
        View viewFindViewById3 = findViewById(R.id.dio);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f118905d = textView2;
        View viewFindViewById4 = findViewById(R.id.qw6);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.f118908g = textView3;
        View viewFindViewById5 = findViewById(R.id.kme);
        o.f(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        this.f118906e = textView4;
        View viewFindViewById6 = findViewById(R.id.l7h);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        this.f118907f = textView5;
        sj.a(textView5);
        sj.a(textView2);
        sj.a(textView3);
        n.b(textView, false);
        n.c(textView4);
        textView4.getPaint().setFlags(16);
    }

    public final j5 a(Context context, m0 item, float f16, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, float f17) {
        float f18;
        o.g(context, "context");
        o.g(item, "item");
        FinderLiveShoppingPriceView finderLiveShoppingPriceView = new FinderLiveShoppingPriceView(context);
        float f19 = f17 * 0.75f;
        j5 j5Var = new j5(f17, f19, f19, f19, z16, z17, f19, z18, f16, z19, z26, false, 2048, null);
        finderLiveShoppingPriceView.b(0, item, j5Var);
        finderLiveShoppingPriceView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (finderLiveShoppingPriceView.getMeasuredWidth() <= f16) {
            return j5Var;
        }
        if (z26) {
            item.f335606v.getString(1);
            return a(context, item, f16, z16, z17, z18, z19, false, f17);
        }
        if (z18) {
            item.f335606v.getString(1);
            return a(context, item, f16, z16, z17, false, z19, false, f17);
        }
        if (z16) {
            item.f335606v.getString(1);
            return a(context, item, f16, false, false, false, z19, false, f17);
        }
        float f26 = f118902o;
        if (f17 <= f26) {
            item.f335606v.getString(1);
            return new j5(f17, 0.0f, 0.0f, 0.0f, j5Var.f445583e, z17, 0.0f, j5Var.f445586h, f16, false, false, false, 2048, null);
        }
        float f27 = f118900m;
        if (f17 > f27) {
            item.f335606v.getString(1);
        } else {
            f27 = f118901n;
            if (f17 <= f27) {
                item.f335606v.getString(1);
                f18 = f26;
                return a(context, item, f16, false, false, false, z19, false, f18);
            }
            item.f335606v.getString(1);
        }
        f18 = f27;
        return a(context, item, f16, false, false, false, z19, false, f18);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r19, qd2.m0 r20, zk2.j5 r21) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPriceView.b(int, qd2.m0, zk2.j5):void");
    }

    public final TextView getSellPrice() {
        return this.sellPrice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.azj, (ViewGroup) this, false);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        addView(viewInflate, layoutParams);
        View viewFindViewById = findViewById(R.id.l51);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(R.id.l7g);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.sellPrice = textView;
        View viewFindViewById3 = findViewById(R.id.dio);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f118905d = textView2;
        View viewFindViewById4 = findViewById(R.id.qw6);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.f118908g = textView3;
        View viewFindViewById5 = findViewById(R.id.kme);
        o.f(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        this.f118906e = textView4;
        View viewFindViewById6 = findViewById(R.id.l7h);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        this.f118907f = textView5;
        sj.a(textView5);
        sj.a(textView2);
        sj.a(textView3);
        n.b(textView, false);
        n.c(textView4);
        textView4.getPaint().setFlags(16);
    }
}
