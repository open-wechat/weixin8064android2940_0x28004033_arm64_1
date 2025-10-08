package rm1;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.plugin.card.ui.v2.CardLabelTextView;
import com.tencent.mm.plugin.card.widget.CardTagTextView;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ar;
import wq4.br;
import wq4.cr;
import wq4.er;
import wq4.jr;
import wq4.yr;

/* loaded from: classes4.dex */
public final class m extends h3 {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f347031z = 0;

    /* renamed from: d, reason: collision with root package name */
    public TextView f347032d;

    /* renamed from: e, reason: collision with root package name */
    public CdnImageView f347033e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f347034f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f347035g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f347036h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f347037i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f347038m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f347039n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f347040o;

    /* renamed from: p, reason: collision with root package name */
    public CardLabelTextView f347041p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f347042q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f347043r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f347044s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f347045t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f347046u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f347047v;

    /* renamed from: w, reason: collision with root package name */
    public View f347048w;

    /* renamed from: x, reason: collision with root package name */
    public a f347049x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347050y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(CardHomePageNewUI cardHomePageNewUI, View itemView, int i16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f347050y = cardHomePageNewUI;
        switch (i16) {
            case 0:
                View viewFindViewById = itemView.findViewById(R.id.bvk);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                this.f347033e = (CdnImageView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R.id.bvo);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                this.f347034f = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R.id.bve);
                kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                this.f347035g = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R.id.bvj);
                kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
                this.f347036h = (LinearLayout) viewFindViewById4;
                View viewFindViewById5 = itemView.findViewById(R.id.bvd);
                kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
                this.f347037i = (LinearLayout) viewFindViewById5;
                View viewFindViewById6 = itemView.findViewById(R.id.bvg);
                kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
                this.f347038m = (LinearLayout) viewFindViewById6;
                View viewFindViewById7 = itemView.findViewById(R.id.bvf);
                kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
                this.f347040o = (ImageView) viewFindViewById7;
                View viewFindViewById8 = itemView.findViewById(R.id.bvh);
                kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
                this.f347039n = (TextView) viewFindViewById8;
                View viewFindViewById9 = itemView.findViewById(R.id.bvl);
                kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
                this.f347041p = (CardLabelTextView) viewFindViewById9;
                View viewFindViewById10 = itemView.findViewById(R.id.bvi);
                kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
                break;
            case 1:
                View viewFindViewById11 = itemView.findViewById(R.id.bvm);
                kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
                this.f347032d = (TextView) viewFindViewById11;
                break;
            case 2:
                View viewFindViewById12 = itemView.findViewById(R.id.bvk);
                kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
                this.f347033e = (CdnImageView) viewFindViewById12;
                View viewFindViewById13 = itemView.findViewById(R.id.bvo);
                kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
                this.f347034f = (TextView) viewFindViewById13;
                View viewFindViewById14 = itemView.findViewById(R.id.bve);
                kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
                this.f347035g = (TextView) viewFindViewById14;
                View viewFindViewById15 = itemView.findViewById(R.id.bvl);
                kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
                this.f347041p = (CardLabelTextView) viewFindViewById15;
                break;
            case 3:
                View viewFindViewById16 = itemView.findViewById(R.id.bvk);
                kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
                this.f347033e = (CdnImageView) viewFindViewById16;
                View viewFindViewById17 = itemView.findViewById(R.id.bvo);
                kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
                this.f347034f = (TextView) viewFindViewById17;
                View viewFindViewById18 = itemView.findViewById(R.id.bve);
                kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
                this.f347035g = (TextView) viewFindViewById18;
                break;
            case 4:
                View viewFindViewById19 = itemView.findViewById(R.id.bwi);
                kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
                this.f347042q = (ImageView) viewFindViewById19;
                View viewFindViewById20 = itemView.findViewById(R.id.bwm);
                kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
                this.f347043r = (TextView) viewFindViewById20;
                View viewFindViewById21 = itemView.findViewById(R.id.bwg);
                kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
                this.f347044s = (TextView) viewFindViewById21;
                View viewFindViewById22 = itemView.findViewById(R.id.bwl);
                kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
                this.f347045t = (ImageView) viewFindViewById22;
                break;
            case 5:
                View viewFindViewById23 = itemView.findViewById(R.id.bwi);
                kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
                this.f347042q = (ImageView) viewFindViewById23;
                View viewFindViewById24 = itemView.findViewById(R.id.bwm);
                kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
                this.f347043r = (TextView) viewFindViewById24;
                View viewFindViewById25 = itemView.findViewById(R.id.bwg);
                kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
                this.f347044s = (TextView) viewFindViewById25;
                View viewFindViewById26 = itemView.findViewById(R.id.bwl);
                kotlin.jvm.internal.o.f(viewFindViewById26, "findViewById(...)");
                this.f347045t = (ImageView) viewFindViewById26;
                break;
            case 6:
                View viewFindViewById27 = itemView.findViewById(R.id.bwi);
                kotlin.jvm.internal.o.f(viewFindViewById27, "findViewById(...)");
                this.f347042q = (ImageView) viewFindViewById27;
                View viewFindViewById28 = itemView.findViewById(R.id.bwm);
                kotlin.jvm.internal.o.f(viewFindViewById28, "findViewById(...)");
                this.f347043r = (TextView) viewFindViewById28;
                View viewFindViewById29 = itemView.findViewById(R.id.bwg);
                kotlin.jvm.internal.o.f(viewFindViewById29, "findViewById(...)");
                this.f347044s = (TextView) viewFindViewById29;
                View viewFindViewById30 = itemView.findViewById(R.id.bwl);
                kotlin.jvm.internal.o.f(viewFindViewById30, "findViewById(...)");
                this.f347045t = (ImageView) viewFindViewById30;
                View viewFindViewById31 = itemView.findViewById(R.id.bwk);
                kotlin.jvm.internal.o.f(viewFindViewById31, "findViewById(...)");
                this.f347046u = (ImageView) viewFindViewById31;
                View viewFindViewById32 = itemView.findViewById(R.id.bwj);
                kotlin.jvm.internal.o.f(viewFindViewById32, "findViewById(...)");
                this.f347047v = (TextView) viewFindViewById32;
                View viewFindViewById33 = itemView.findViewById(R.id.bwh);
                kotlin.jvm.internal.o.f(viewFindViewById33, "findViewById(...)");
                this.f347048w = viewFindViewById33;
                break;
        }
    }

    public final void A(int i16) {
        a aVar = this.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar = aVar.f346961a;
        kotlin.jvm.internal.o.d(erVar);
        if (x8.K0(erVar.f398424q)) {
            return;
        }
        if (!x8.K0(erVar.f398425r)) {
            TextView textView = this.f347039n;
            if (textView == null) {
                kotlin.jvm.internal.o.o("chpiExpandTv");
                throw null;
            }
            textView.setTextColor(Color.parseColor(erVar.f398425r));
        }
        TextView textView2 = this.f347039n;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("chpiExpandTv");
            throw null;
        }
        textView2.setText(erVar.f398424q);
        l().setImageResource(R.drawable.byh);
        n().setOnClickListener(new l(erVar, this.f347050y, this, i16));
    }

    public final void B(List couponLabelList, LinearLayout labelLayout) {
        kotlin.jvm.internal.o.g(couponLabelList, "couponLabelList");
        kotlin.jvm.internal.o.g(labelLayout, "labelLayout");
        Iterator it = couponLabelList.iterator();
        while (it.hasNext()) {
            ar arVar = (ar) it.next();
            CardTagTextView cardTagTextView = new CardTagTextView(j().getContext());
            Context context = j().getContext();
            cardTagTextView.setMinHeight(is4.a.b(context, 18));
            cardTagTextView.setMinWidth(is4.a.b(context, 56));
            int iB = is4.a.b(context, 8);
            int iB2 = is4.a.b(context, 4);
            cardTagTextView.setPadding(iB, iB2, iB, iB2);
            cardTagTextView.setText(arVar.f395021d);
            cardTagTextView.setTextSize(1, 10.0f);
            if (x8.K0(arVar.f395022e)) {
                cardTagTextView.setTextColor(-1);
            } else {
                cardTagTextView.setTextColor(Color.parseColor(arVar.f395022e));
            }
            if (x8.K0(arVar.f395023f)) {
                cardTagTextView.setFillColor(um1.a0.a(-16777216, 26));
            } else {
                cardTagTextView.setFillColor(um1.a0.b(arVar.f395023f, arVar.f395026i));
            }
            labelLayout.addView(cardTagTextView);
        }
    }

    public final void C(boolean z16, int i16) {
        a aVar = this.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar = aVar.f346961a;
        if (!z16) {
            z(i16);
            return;
        }
        if (x8.K0(erVar != null ? erVar.f398424q : null)) {
            y(i16);
        } else {
            A(i16);
        }
    }

    public final void h(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        if (j().getChildCount() == 0) {
            j().addView(view);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, is4.a.b(j().getContext(), 84));
        marginLayoutParams.topMargin = is4.a.b(j().getContext(), 8);
        j().addView(view, new LinearLayout.LayoutParams(marginLayoutParams));
    }

    public final void i(int i16, int i17, int i18) {
        Iterator it;
        int i19;
        boolean z16;
        a aVar = this.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar = aVar.f346961a;
        kotlin.jvm.internal.o.d(erVar);
        Iterator it5 = erVar.f398423p.iterator();
        boolean z17 = false;
        int i26 = 0;
        int i27 = 0;
        while (it5.hasNext()) {
            int i28 = i26 + 1;
            br brVar = (br) it5.next();
            if (i26 < i16) {
                it = it5;
                i19 = i28;
                z16 = z17;
            } else {
                int i29 = brVar.f395858n;
                LinkedList coupon_label = brVar.f395857m;
                if (i29 == 1) {
                    View viewInflate = LayoutInflater.from(j().getContext()).inflate(R.layout.f44411ps, j(), z17);
                    kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) viewInflate;
                    TextView textView = (TextView) viewGroup.findViewById(R.id.buz);
                    CdnImageView cdnImageView = (CdnImageView) viewGroup.findViewById(R.id.buw);
                    TextView textView2 = (TextView) viewGroup.findViewById(R.id.bux);
                    LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.buy);
                    if (x8.K0(brVar.f395861q)) {
                        it = it5;
                    } else {
                        it = it5;
                        textView.setTextColor(um1.a0.b(brVar.f395861q, brVar.f395862r));
                    }
                    textView.setText(brVar.f395852e);
                    cdnImageView.setUrl(brVar.f395859o);
                    if (!x8.K0(brVar.f395863s)) {
                        textView2.setTextColor(um1.a0.b(brVar.f395863s, brVar.f395864t));
                    }
                    textView2.setText(brVar.f395853f);
                    kotlin.jvm.internal.o.f(coupon_label, "coupon_label");
                    kotlin.jvm.internal.o.d(linearLayout);
                    B(coupon_label, linearLayout);
                    viewGroup.setOnClickListener(new d(this.f347050y, erVar, this, brVar, j().getChildCount(), i18));
                    h(viewGroup);
                } else {
                    it = it5;
                    if (i29 == 2) {
                        View viewInflate2 = LayoutInflater.from(j().getContext()).inflate(R.layout.f44410pr, (ViewGroup) j(), false);
                        kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup viewGroup2 = (ViewGroup) viewInflate2;
                        TextView textView3 = (TextView) viewGroup2.findViewById(R.id.buz);
                        TextView textView4 = (TextView) viewGroup2.findViewById(R.id.bux);
                        LinearLayout linearLayout2 = (LinearLayout) viewGroup2.findViewById(R.id.buy);
                        MemberCardTopCropImageView memberCardTopCropImageView = (MemberCardTopCropImageView) viewGroup2.findViewById(R.id.buu);
                        ImageView imageView = (ImageView) viewGroup2.findViewById(R.id.buv);
                        if (x8.K0(brVar.f395861q)) {
                            i19 = i28;
                        } else {
                            i19 = i28;
                            textView3.setTextColor(um1.a0.b(brVar.f395861q, brVar.f395862r));
                        }
                        textView3.setText(brVar.f395852e);
                        textView4.setText(brVar.f395853f);
                        memberCardTopCropImageView.setRadius(is4.a.b(memberCardTopCropImageView.getContext(), 2));
                        if (x8.K0(brVar.f395856i)) {
                            z16 = false;
                            if (!x8.K0(brVar.f395855h)) {
                                memberCardTopCropImageView.setImageDrawable(new ColorDrawable(Color.parseColor(brVar.f395855h)));
                                imageView.setVisibility(0);
                            }
                        } else {
                            String coupon_back_url = brVar.f395856i;
                            kotlin.jvm.internal.o.f(coupon_back_url, "coupon_back_url");
                            wu0.f fVar = new wu0.f();
                            fVar.f417286g = vj0.b.D();
                            fVar.f417285f = gm1.q.m(coupon_back_url);
                            fVar.f417281b = true;
                            fVar.f417301v = true;
                            fVar.f417280a = true;
                            fVar.f417294o = R.drawable.f37912l0;
                            fVar.f417290k = is4.a.b(memberCardTopCropImageView.getContext(), 84);
                            fVar.f417289j = is4.a.B(memberCardTopCropImageView.getContext());
                            vu0.a.b().h(coupon_back_url, memberCardTopCropImageView, fVar.a());
                            memberCardTopCropImageView.setImageMatrix(new Matrix());
                            z16 = false;
                            imageView.setVisibility(0);
                        }
                        kotlin.jvm.internal.o.f(coupon_label, "coupon_label");
                        kotlin.jvm.internal.o.d(linearLayout2);
                        B(coupon_label, linearLayout2);
                        viewGroup2.setOnClickListener(new e(this.f347050y, erVar, this, brVar, j().getChildCount(), i18));
                        h(viewGroup2);
                    }
                    if (i17 > 0 && (i27 = i27 + 1) >= i17) {
                        return;
                    }
                }
                i19 = i28;
                z16 = false;
                if (i17 > 0) {
                    continue;
                }
            }
            z17 = z16;
            i26 = i19;
            it5 = it;
        }
    }

    public final LinearLayout j() {
        LinearLayout linearLayout = this.f347037i;
        if (linearLayout != null) {
            return linearLayout;
        }
        kotlin.jvm.internal.o.o("chpiCouponLayout");
        throw null;
    }

    public final TextView k() {
        TextView textView = this.f347035g;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("chpiDescTv");
        throw null;
    }

    public final ImageView l() {
        ImageView imageView = this.f347040o;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("chpiExpandIv");
        throw null;
    }

    public final LinearLayout n() {
        LinearLayout linearLayout = this.f347038m;
        if (linearLayout != null) {
            return linearLayout;
        }
        kotlin.jvm.internal.o.o("chpiExpandLayout");
        throw null;
    }

    public final LinearLayout o() {
        LinearLayout linearLayout = this.f347036h;
        if (linearLayout != null) {
            return linearLayout;
        }
        kotlin.jvm.internal.o.o("chpiLabelLayout");
        throw null;
    }

    public final CdnImageView p() {
        CdnImageView cdnImageView = this.f347033e;
        if (cdnImageView != null) {
            return cdnImageView;
        }
        kotlin.jvm.internal.o.o("chpiLogoIv");
        throw null;
    }

    public final CardLabelTextView q() {
        CardLabelTextView cardLabelTextView = this.f347041p;
        if (cardLabelTextView != null) {
            return cardLabelTextView;
        }
        kotlin.jvm.internal.o.o("chpiMchLabelTv");
        throw null;
    }

    public final TextView r() {
        TextView textView = this.f347034f;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("chpiNameTv");
        throw null;
    }

    public final TextView s() {
        TextView textView = this.f347044s;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("chtiDescTv");
        throw null;
    }

    public final void v(String cardId) {
        kotlin.jvm.internal.o.g(cardId, "cardId");
        m2.j("MicroMsg.CardHomePageNewUI", "go to card detail: %s", cardId);
        Intent intent = new Intent(this.itemView.getContext(), (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", cardId);
        intent.addFlags(131072);
        intent.putExtra("key_from_scene", 3);
        Context context = this.itemView.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH", "gotoCardDetailUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH", "gotoCardDetailUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void w(ImageView imageView, String url) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(url, "url");
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj0.b.D();
        fVar.f417285f = gm1.q.m(url);
        fVar.f417281b = true;
        fVar.f417299t = true;
        fVar.f417301v = true;
        fVar.f417280a = true;
        fVar.f417294o = R.raw.card_default_merchant_icon;
        vu0.a.b().h(url, imageView, fVar.a());
    }

    public final void x(a model, int i16, boolean z16) {
        yr yrVar;
        kotlin.jvm.internal.o.g(model, "model");
        this.f347049x = model;
        er erVar = model.f346961a;
        switch (model.f346962b) {
            case 0:
                kotlin.jvm.internal.o.d(erVar);
                CardHomePageNewUI cardHomePageNewUI = this.f347050y;
                p().setRoundCorner(true);
                if (x8.K0(erVar.f398415e)) {
                    p().setImageResource(R.raw.card_default_merchant_icon);
                } else {
                    CdnImageView cdnImageViewP = p();
                    String card_element_mch_icon = erVar.f398415e;
                    kotlin.jvm.internal.o.f(card_element_mch_icon, "card_element_mch_icon");
                    w(cdnImageViewP, card_element_mch_icon);
                }
                f fVar = new f(cardHomePageNewUI, erVar, erVar, this, i16);
                p().setOnClickListener(fVar);
                b bVar = new b(cardHomePageNewUI, cardHomePageNewUI.getContext().getResources().getColor(R.color.a0c), cardHomePageNewUI.getContext().getResources().getColor(R.color.f36337a61), new g(fVar));
                SpannableString spannableString = new SpannableString(erVar.f398416f);
                spannableString.setSpan(bVar, 0, spannableString.length(), 18);
                r().setClickable(true);
                r().setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(cardHomePageNewUI));
                r().setText(spannableString);
                if (x8.K0(erVar.f398417g)) {
                    k().setVisibility(8);
                } else {
                    k().setText(erVar.f398417g);
                    k().setVisibility(0);
                    k().setOnClickListener(fVar);
                }
                cr crVar = erVar.f398427t;
                if (crVar == null) {
                    q().setText("");
                    q().setVisibility(8);
                } else if (x8.K0(crVar.f396681d)) {
                    q().setVisibility(8);
                } else {
                    q().setText(erVar.f398427t.f396681d);
                    if (x8.K0(erVar.f398427t.f396682e)) {
                        q().setTextColor(cardHomePageNewUI.getResources().getColor(R.color.aaw));
                    } else {
                        q().setTextColor(Color.parseColor(erVar.f398427t.f396682e));
                    }
                    if (x8.K0(erVar.f398427t.f396683f)) {
                        q().setFillColor(0);
                    } else {
                        CardLabelTextView cardLabelTextViewQ = q();
                        cr crVar2 = erVar.f398427t;
                        cardLabelTextViewQ.setFillColor(um1.a0.b(crVar2.f396683f, crVar2.f396686i));
                    }
                    q().setVisibility(0);
                }
                j().removeAllViews();
                if ((z16 || !model.f346964d) ? erVar.f398428u == 1 : model.f346965e) {
                    LinkedList card_element_coupon_list = erVar.f398423p;
                    kotlin.jvm.internal.o.f(card_element_coupon_list, "card_element_coupon_list");
                    if (!card_element_coupon_list.isEmpty()) {
                        i(-1, erVar.f398423p.size(), i16);
                        j().setVisibility(0);
                        model.f346965e = true;
                    } else {
                        j().setVisibility(8);
                    }
                    if (!x8.K0(erVar.f398424q)) {
                        A(i16);
                        n().setVisibility(0);
                    } else if (erVar.f398430w < erVar.f398423p.size()) {
                        y(i16);
                    } else {
                        n().setVisibility(8);
                    }
                } else {
                    LinkedList card_element_coupon_list2 = erVar.f398423p;
                    kotlin.jvm.internal.o.f(card_element_coupon_list2, "card_element_coupon_list");
                    if (!card_element_coupon_list2.isEmpty()) {
                        i(-1, erVar.f398430w, i16);
                        j().setVisibility(0);
                        model.f346965e = false;
                    } else {
                        j().setVisibility(8);
                    }
                    if (erVar.f398430w < erVar.f398423p.size()) {
                        z(i16);
                        n().setVisibility(0);
                    } else if (x8.K0(erVar.f398424q)) {
                        n().setVisibility(8);
                    } else {
                        A(i16);
                        n().setVisibility(0);
                    }
                }
                LinkedList<cr> card_element_mch_label = erVar.f398418h;
                kotlin.jvm.internal.o.f(card_element_mch_label, "card_element_mch_label");
                o().removeAllViews();
                if (card_element_mch_label.isEmpty()) {
                    o().setVisibility(8);
                    break;
                } else {
                    int i17 = 0;
                    for (cr crVar3 : card_element_mch_label) {
                        int i18 = i17 + 1;
                        Context context = o().getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        CardLabelTextView cardLabelTextView = new CardLabelTextView(context);
                        Context context2 = o().getContext();
                        cardLabelTextView.setTextSize(1, 12.0f);
                        cardLabelTextView.setText(crVar3.f396681d);
                        int iB = is4.a.b(context2, 4);
                        cardLabelTextView.setPadding(iB, 0, iB, 0);
                        cardLabelTextView.setGravity(16);
                        if (x8.K0(crVar3.f396682e)) {
                            cardLabelTextView.setTextColor(-1);
                        } else {
                            cardLabelTextView.setTextColor(Color.parseColor(crVar3.f396682e));
                        }
                        if (x8.K0(crVar3.f396683f)) {
                            cardLabelTextView.setFillColor(0);
                        } else {
                            cardLabelTextView.setFillColor(um1.a0.b(crVar3.f396683f, crVar3.f396686i));
                        }
                        if (i17 > 0) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                            marginLayoutParams.leftMargin = is4.a.b(context2, 4);
                            o().addView(cardLabelTextView, new LinearLayout.LayoutParams(marginLayoutParams));
                        } else {
                            o().addView(cardLabelTextView);
                        }
                        i17 = i18;
                    }
                    o().setVisibility(0);
                    break;
                }
                break;
            case 1:
                TextView textView = this.f347032d;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("sectionTitleTv");
                    throw null;
                }
                String str = model.f346963c;
                if (str == null) {
                    kotlin.jvm.internal.o.o("sectionTitle");
                    throw null;
                }
                textView.setText(str);
                break;
            case 2:
                kotlin.jvm.internal.o.d(erVar);
                CardHomePageNewUI cardHomePageNewUI2 = this.f347050y;
                p().setRoundCorner(true);
                p().setUrl(erVar.f398415e);
                r().setText(erVar.f398416f);
                if (x8.K0(erVar.f398417g)) {
                    k().setVisibility(8);
                } else {
                    k().setText(erVar.f398417g);
                    k().setVisibility(0);
                }
                cr crVar4 = erVar.f398427t;
                if (crVar4 != null) {
                    if (x8.K0(crVar4.f396681d)) {
                        q().setVisibility(8);
                        break;
                    } else {
                        q().setText(erVar.f398427t.f396681d);
                        if (x8.K0(erVar.f398427t.f396682e)) {
                            q().setTextColor(cardHomePageNewUI2.getResources().getColor(R.color.aaw));
                        } else {
                            q().setTextColor(Color.parseColor(erVar.f398427t.f396682e));
                        }
                        if (x8.K0(erVar.f398427t.f396683f)) {
                            q().setFillColor(0);
                        } else {
                            CardLabelTextView cardLabelTextViewQ2 = q();
                            cr crVar5 = erVar.f398427t;
                            cardLabelTextViewQ2.setFillColor(um1.a0.b(crVar5.f396683f, crVar5.f396686i));
                        }
                        q().setVisibility(0);
                        break;
                    }
                } else {
                    q().setText("");
                    q().setVisibility(8);
                    break;
                }
            case 3:
                p().setRoundCorner(true);
                p().setImageResource(R.raw.card_default_merchant_icon);
                r().setText(a3.f181964e.getString(R.string.ast));
                k().setVisibility(8);
                break;
            case 4:
                TextView textView2 = this.f347043r;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("chtiTitleTv");
                    throw null;
                }
                textView2.setText(R.string.jxu);
                CardHomePageNewUI cardHomePageNewUI3 = this.f347050y;
                if (cardHomePageNewUI3.f89813t != null) {
                    s().setText(cardHomePageNewUI3.f89813t);
                    break;
                }
                break;
            case 5:
                TextView textView3 = this.f347043r;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("chtiTitleTv");
                    throw null;
                }
                textView3.setText(R.string.aui);
                if (this.f347050y.E != 1) {
                    s().setVisibility(8);
                    ImageView imageView = this.f347045t;
                    if (imageView == null) {
                        kotlin.jvm.internal.o.o("chtiRightIv");
                        throw null;
                    }
                    imageView.setVisibility(8);
                    break;
                } else {
                    s().setVisibility(0);
                    ImageView imageView2 = this.f347045t;
                    if (imageView2 == null) {
                        kotlin.jvm.internal.o.o("chtiRightIv");
                        throw null;
                    }
                    imageView2.setVisibility(0);
                    CardHomePageNewUI cardHomePageNewUI4 = this.f347050y;
                    Iterator it = cardHomePageNewUI4.G.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            yrVar = (yr) it.next();
                            if (yrVar.f415437d == cardHomePageNewUI4.F) {
                            }
                        } else {
                            yrVar = null;
                        }
                    }
                    if (yrVar == null) {
                        s().setText("");
                    } else {
                        s().setText(yrVar.f415439f);
                    }
                    s().setOnClickListener(new h(this.f347050y));
                    ImageView imageView3 = this.f347045t;
                    if (imageView3 == null) {
                        kotlin.jvm.internal.o.o("chtiRightIv");
                        throw null;
                    }
                    imageView3.setOnClickListener(new i(this.f347050y));
                    ImageView imageView4 = this.f347045t;
                    if (imageView4 == null) {
                        kotlin.jvm.internal.o.o("chtiRightIv");
                        throw null;
                    }
                    x8.q(imageView4, 50, 50, 50, 50);
                    break;
                }
            case 6:
                jr jrVar = model.f346966f;
                if (jrVar != null) {
                    TextView textView4 = this.f347043r;
                    if (textView4 == null) {
                        kotlin.jvm.internal.o.o("chtiTitleTv");
                        throw null;
                    }
                    textView4.setText(jrVar.f402638e);
                    s().setText(jrVar.f402639f);
                    ImageView imageView5 = this.f347042q;
                    if (imageView5 == null) {
                        kotlin.jvm.internal.o.o("chtiIconIv");
                        throw null;
                    }
                    String card_top_cell_icon = jrVar.f402637d;
                    kotlin.jvm.internal.o.f(card_top_cell_icon, "card_top_cell_icon");
                    w(imageView5, card_top_cell_icon);
                    TextView textView5 = this.f347047v;
                    if (textView5 == null) {
                        kotlin.jvm.internal.o.o("chtiNewTv");
                        throw null;
                    }
                    textView5.setVisibility(jrVar.f402645o == 1 ? 0 : 8);
                    ImageView imageView6 = this.f347046u;
                    if (imageView6 == null) {
                        kotlin.jvm.internal.o.o("chtiRedDotIv");
                        throw null;
                    }
                    imageView6.setVisibility(jrVar.f402644n == 1 ? 0 : 8);
                }
                if (!model.f346967g) {
                    View view = this.f347048w;
                    if (view == null) {
                        kotlin.jvm.internal.o.o("chtiDivider");
                        throw null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH", "setModel", "(Lcom/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$CardListModel;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH", "setModel", "(Lcom/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$CardListModel;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                } else {
                    View view2 = this.f347048w;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("chtiDivider");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH", "setModel", "(Lcom/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$CardListModel;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH", "setModel", "(Lcom/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$CardListModel;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                }
        }
        model.f346964d = true;
    }

    public final void y(int i16) {
        a aVar = this.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar = aVar.f346961a;
        TextView textView = this.f347039n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("chpiExpandTv");
            throw null;
        }
        textView.setText(a3.f181964e.getString(R.string.asq));
        n().setOnClickListener(new j(this, i16, erVar, this.f347050y));
        l().setImageResource(R.drawable.f37929bz1);
        l().setVisibility(0);
    }

    public final void z(int i16) {
        a aVar = this.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar = aVar.f346961a;
        TextView textView = this.f347039n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("chpiExpandTv");
            throw null;
        }
        Resources resources = a3.f181964e;
        kotlin.jvm.internal.o.d(erVar);
        textView.setText(resources.getString(R.string.ass, Integer.valueOf(erVar.f398429v - erVar.f398430w)));
        n().setOnClickListener(new k(this, i16, erVar, this.f347050y));
        l().setImageResource(R.drawable.f37928bz0);
        l().setVisibility(0);
    }
}
