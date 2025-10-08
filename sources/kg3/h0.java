package kg3;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import wq4.b5;
import wq4.d5;
import wq4.h5;

/* loaded from: classes13.dex */
public final class h0 extends h3 {

    /* renamed from: d */
    public final ig3.j f289250d;

    /* renamed from: e */
    public final String f289251e;

    /* renamed from: f */
    public final Context f289252f;

    /* renamed from: g */
    public final int f289253g;

    /* renamed from: h */
    public final View f289254h;

    /* renamed from: i */
    public final TextView f289255i;

    /* renamed from: m */
    public final ImageView f289256m;

    /* renamed from: n */
    public final View f289257n;

    /* renamed from: o */
    public final View f289258o;

    /* renamed from: p */
    public final TextView f289259p;

    /* renamed from: q */
    public final MMNeat7extView f289260q;

    /* renamed from: r */
    public final MMNeat7extView f289261r;

    /* renamed from: s */
    public final TextView f289262s;

    /* renamed from: t */
    public final View f289263t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ig3.j adapter, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f289250d = adapter;
        this.f289251e = "FeaturedMsgSingleTextViewHolder";
        this.f289252f = adapter.f269964d;
        this.f289253g = 5;
        this.f289254h = itemView.findViewById(R.id.snu);
        this.f289255i = (TextView) itemView.findViewById(R.id.cb9);
        this.f289256m = (ImageView) itemView.findViewById(R.id.snt);
        this.f289257n = itemView.findViewById(R.id.cb1);
        this.f289258o = itemView.findViewById(R.id.cbi);
        this.f289259p = (TextView) itemView.findViewById(R.id.cbk);
        this.f289260q = (MMNeat7extView) itemView.findViewById(R.id.rds);
        this.f289261r = (MMNeat7extView) itemView.findViewById(R.id.aro);
        this.f289262s = (TextView) itemView.findViewById(R.id.arp);
        this.f289263t = itemView.findViewById(R.id.tle);
    }

    public final void h(String str, h5 h5Var, String str2, ig3.f fVar, boolean z16) {
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        MMNeat7extView mMNeat7extView = this.f289261r;
        SpannableString spannableStringSa = ((w90.e) xVar).Sa(mMNeat7extView.getContext(), str, (int) mMNeat7extView.getTextSize());
        mMNeat7extView.setMaxLines(Integer.MAX_VALUE);
        mMNeat7extView.b(spannableStringSa);
        Context context = this.f289252f;
        mMNeat7extView.setSpacingAdd(is4.a.b(context, 5));
        boolean z17 = str2 == null || str2.length() == 0;
        MMNeat7extView mMNeat7extView2 = this.f289260q;
        if (z17) {
            mMNeat7extView2.setVisibility(8);
            mMNeat7extView.setMinHeight(is4.a.b(context, 70));
        } else {
            mMNeat7extView2.setVisibility(0);
            mMNeat7extView2.b(str2);
            mMNeat7extView2.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            mMNeat7extView2.getPaint().setStrokeWidth(0.8f);
            mMNeat7extView.setMinHeight(0);
        }
        int iB = is4.a.B(context) - is4.a.b(context, 72);
        rb5.a aVarI = mMNeat7extView.i(iB, Integer.MAX_VALUE);
        rb5.a aVarI2 = mMNeat7extView2.i(iB, Integer.MAX_VALUE);
        int i16 = aVarI != null ? ((NeatLayout) aVarI).L : 0;
        int i17 = aVarI2 != null ? ((NeatLayout) aVarI2).L : 0;
        int i18 = i16 + i17;
        TextView textView = this.f289262s;
        int i19 = this.f289253g;
        if (i18 > i19) {
            mMNeat7extView.setMaxLines(i19 - i17);
            textView.setVisibility(0);
            textView.setText(R.string.m79);
            if (h5Var.f400529d.f405389e != 1 && h5Var.f400534i != null) {
                t tVar = t.f289346a;
                Context context2 = this.f289252f;
                ig3.j jVar = this.f289250d;
                kotlin.jvm.internal.o.d(textView);
                Object obj = h5Var.f400534i.f397930e.get(0);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                b5 BaseInfo = h5Var.f400534i.f397929d;
                kotlin.jvm.internal.o.f(BaseInfo, "BaseInfo");
                tVar.e(context2, jVar, textView, h5Var, (d5) obj, BaseInfo, getPosition(), fVar, z16);
            }
        } else {
            mMNeat7extView.setMaxLines(Integer.MAX_VALUE);
            textView.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = mMNeat7extView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = mMNeat7extView2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        int i26 = i18 <= 2 ? 17 : 19;
        layoutParams2.gravity = i26;
        layoutParams4.gravity = i26;
        mMNeat7extView.setLayoutParams(layoutParams2);
        mMNeat7extView2.setLayoutParams(layoutParams4);
        mMNeat7extView.setTextGravity(i26);
        mMNeat7extView2.setTextGravity(i26);
    }
}
