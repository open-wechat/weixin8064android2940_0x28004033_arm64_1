package com.tencent.mm.feature.ecs.card.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rx.a;
import rx.b;
import wq4.vi2;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0002R\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/feature/ecs/card/view/EcsPriceView;", "Landroid/widget/RelativeLayout;", "Landroid/widget/TextView;", "Loh5/f0;", "setPriceTypeFaceRegular", "h", "Landroid/widget/TextView;", "getSellPrice", "()Landroid/widget/TextView;", "sellPrice", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rx/a", "rx/b", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class EcsPriceView extends RelativeLayout {

    /* renamed from: i */
    public static final a f62179i = new a(null);

    /* renamed from: m */
    public static final float f62180m = is4.a.a(a3.f181960a, 17.0f);

    /* renamed from: n */
    public static final float f62181n = is4.a.a(a3.f181960a, 15.0f);

    /* renamed from: o */
    public static final float f62182o = is4.a.a(a3.f181960a, 14.0f);

    /* renamed from: p */
    public static final float f62183p = is4.a.a(a3.f181960a, 12.0f);

    /* renamed from: d */
    public final TextView f62184d;

    /* renamed from: e */
    public final TextView f62185e;

    /* renamed from: f */
    public final TextView f62186f;

    /* renamed from: g */
    public final TextView f62187g;

    /* renamed from: h, reason: from kotlin metadata */
    public final TextView sellPrice;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcsPriceView(Context context) {
        super(context);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e1q, (ViewGroup) this, false);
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
        this.f62184d = textView2;
        View viewFindViewById4 = findViewById(R.id.qw6);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.f62187g = textView3;
        View viewFindViewById5 = findViewById(R.id.kme);
        o.f(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        this.f62185e = textView4;
        View viewFindViewById6 = findViewById(R.id.l7h);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        this.f62186f = textView5;
        sj.a(textView5);
        sj.a(textView2);
        sj.a(textView3);
        b(textView, false);
        setPriceTypeFaceRegular(textView4);
        textView4.getPaint().setFlags(16);
    }

    public final b a(Context context, vi2 item, float f16, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, float f17) {
        float f18;
        o.g(context, "context");
        o.g(item, "item");
        EcsPriceView ecsPriceView = new EcsPriceView(context);
        float f19 = f17 * 0.75f;
        b bVar = new b(f17, f19, f19, f19, z16, z17, f19, z18, f16, z19, z26, false, 2048, null);
        ecsPriceView.c(0, item, bVar);
        ecsPriceView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (ecsPriceView.getMeasuredWidth() <= f16) {
            return bVar;
        }
        if (z26) {
            item.getString(9);
            return a(context, item, f16, z16, z17, z18, z19, false, f17);
        }
        if (z18) {
            item.getString(9);
            return a(context, item, f16, z16, z17, false, z19, false, f17);
        }
        if (z16) {
            item.getString(9);
            return a(context, item, f16, false, false, false, z19, false, f17);
        }
        float f26 = f62183p;
        if (f17 <= f26) {
            item.getString(9);
            return new b(f17, 0.0f, 0.0f, 0.0f, z16, z17, 0.0f, z18, f16, false, false, false, 2048, null);
        }
        float f27 = f62181n;
        if (f17 > f27) {
            item.getString(9);
        } else {
            f27 = f62182o;
            if (f17 <= f27) {
                item.getString(9);
                f18 = f26;
                return a(context, item, f16, false, false, false, z19, false, f18);
            }
            item.getString(9);
        }
        f18 = f27;
        return a(context, item, f16, false, false, false, z19, false, f18);
    }

    public final void b(TextView textView, boolean z16) {
        o.g(textView, "<this>");
        try {
            textView.setTypeface(Typeface.createFromAsset(a3.f181960a.getAssets(), z16 ? "fonts/WeChatSansSS-Medium.ttf" : "fonts/WeChatSansStd-Medium.ttf"));
        } catch (Exception e16) {
            m2.e("MicroMsg.FinderLiveShoppingPriceView", "setTypeface() Exception:" + e16.getMessage(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r19, wq4.vi2 r20, rx.b r21) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.ecs.card.view.EcsPriceView.c(int, wq4.vi2, rx.b):void");
    }

    public final TextView getSellPrice() {
        return this.sellPrice;
    }

    public final void setPriceTypeFaceRegular(TextView textView) {
        o.g(textView, "<this>");
        try {
            textView.setTypeface(Typeface.createFromAsset(a3.f181960a.getAssets(), "fonts/WeChatSansStd-Regular.ttf"));
        } catch (Exception e16) {
            m2.e("MicroMsg.FinderLiveShoppingPriceView", "setTypeface() Exception:" + e16.getMessage(), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcsPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e1q, (ViewGroup) this, false);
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
        this.f62184d = textView2;
        View viewFindViewById4 = findViewById(R.id.qw6);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.f62187g = textView3;
        View viewFindViewById5 = findViewById(R.id.kme);
        o.f(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        this.f62185e = textView4;
        View viewFindViewById6 = findViewById(R.id.l7h);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        this.f62186f = textView5;
        sj.a(textView5);
        sj.a(textView2);
        sj.a(textView3);
        b(textView, false);
        setPriceTypeFaceRegular(textView4);
        textView4.getPaint().setFlags(16);
    }
}
