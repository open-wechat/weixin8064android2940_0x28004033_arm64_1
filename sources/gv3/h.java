package gv3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.y;
import au3.n;
import bv3.d0;
import bv3.m;
import bv3.v0;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.l;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.ui.oj;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import mt3.a1;
import oh5.f0;
import pw3.p;
import uq3.z0;
import y45.r1;

/* loaded from: classes4.dex */
public abstract class h extends l {

    /* renamed from: o, reason: collision with root package name */
    public final View f256405o;

    /* renamed from: p, reason: collision with root package name */
    public final n f256406p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f256407q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f256408r;

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f256409s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f256410t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f256411u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f256412v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f256413w;

    public h(String str, y yVar, View view, int i16, a1 a1Var, n nVar) {
        super(str, yVar, view);
        this.f256405o = view;
        this.f256406p = nVar;
        this.f256407q = oh5.h.a(new c(this));
        this.f256410t = oh5.h.a(new d(this));
        this.f256411u = oh5.h.a(new g(this));
        this.f256412v = oh5.h.a(new e(this));
        this.f256413w = oh5.h.a(new f(this));
        oh5.h.a(new b(this));
    }

    public static final /* synthetic */ FrameLayout x(h hVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMWxaGameGiftTagViewContent$p", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        FrameLayout frameLayout = hVar.f256409s;
        SnsMethodCalculate.markEndTimeMs("access$getMWxaGameGiftTagViewContent$p", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        return frameLayout;
    }

    public final TextView A() {
        SnsMethodCalculate.markStartTimeMs("getMWxaTagClickText", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        TextView textView = (TextView) ((oh5.n) this.f256413w).getValue();
        SnsMethodCalculate.markEndTimeMs("getMWxaTagClickText", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        return textView;
    }

    public final TextView B() {
        SnsMethodCalculate.markStartTimeMs("getMWxaTagText", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        TextView textView = (TextView) ((oh5.n) this.f256411u).getValue();
        SnsMethodCalculate.markEndTimeMs("getMWxaTagText", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        return textView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        Object objM311constructorimpl;
        Context context;
        Resources resources;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        o.g(model, "model");
        Integer numValueOf = null;
        View view = this.f256405o;
        Context context2 = view != null ? view.getContext() : null;
        if (context2 == null) {
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        } else {
            if (!this.f256408r) {
                SnsMethodCalculate.markStartTimeMs("getMWxaGameGiftTagViewStub", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
                ViewStub viewStub = (ViewStub) ((oh5.n) this.f256407q).getValue();
                SnsMethodCalculate.markEndTimeMs("getMWxaGameGiftTagViewStub", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
                View viewG = y0.g(viewStub);
                this.f256409s = viewG instanceof FrameLayout ? (FrameLayout) viewG : null;
                this.f256408r = true;
            }
            z0 z0Var = model.getAdXml().adWeAppGameGiftTagInfo;
            if (z0Var == null) {
                SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
            } else {
                FrameLayout frameLayout = this.f256409s;
                SnsMethodCalculate.markStartTimeMs("scaleHeightWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
                if (frameLayout == null || frameLayout.getLayoutParams() == null) {
                    SnsMethodCalculate.markEndTimeMs("scaleHeightWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
                } else {
                    frameLayout.getLayoutParams().height = (int) (is4.a.b(context2, 36) * is4.a.q(context2));
                    SnsMethodCalculate.markEndTimeMs("scaleHeightWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
                }
                v0.a(context2, y(), 36, 36);
                v0.a(context2, z(), 16, 16);
                TextView textViewB = B();
                ViewGroup.LayoutParams layoutParams = textViewB != null ? textViewB.getLayoutParams() : null;
                if (x8.K0(z0Var.e())) {
                    ImageView imageViewY = y();
                    if (imageViewY != null) {
                        imageViewY.setVisibility(8);
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = d0.a(12);
                    }
                } else {
                    ImageView imageViewY2 = y();
                    if (imageViewY2 != null) {
                        imageViewY2.setVisibility(0);
                    }
                    m.a(z0Var.e(), y());
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = d0.a(8);
                    }
                }
                TextView textViewB2 = B();
                if (textViewB2 != null) {
                    textViewB2.setLayoutParams(layoutParams);
                }
                w1 w1VarGa = w1.ga();
                SnsMethodCalculate.markStartTimeMs("getDescText", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
                SnsMethodCalculate.markEndTimeMs("getDescText", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
                SpannableString spannableStringSa = w1VarGa.sa(z0Var.f375072b, true);
                TextView textViewB3 = B();
                if (textViewB3 != null) {
                    textViewB3.setText(spannableStringSa);
                }
                TextView textViewA = A();
                if (textViewA != null) {
                    SnsMethodCalculate.markStartTimeMs("getClickText", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
                    SnsMethodCalculate.markEndTimeMs("getClickText", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
                    textViewA.setText(z0Var.f375073c);
                }
                TextView textViewA2 = A();
                ViewGroup.LayoutParams layoutParams2 = textViewA2 != null ? textViewA2.getLayoutParams() : null;
                if (x8.K0(z0Var.b()) || x8.K0(z0Var.c())) {
                    ImageView imageViewZ = z();
                    if (imageViewZ != null) {
                        imageViewZ.setVisibility(8);
                    }
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = d0.a(8);
                    }
                } else {
                    ImageView imageViewZ2 = z();
                    if (imageViewZ2 != null) {
                        imageViewZ2.setVisibility(0);
                    }
                    m.a(oj.C() ? z0Var.c() : z0Var.b(), z());
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = d0.a(2);
                    }
                }
                TextView textViewA3 = A();
                if (textViewA3 != null) {
                    textViewA3.setLayoutParams(layoutParams2);
                }
                TextView textViewB4 = B();
                if (textViewB4 != null && (context = textViewB4.getContext()) != null && (resources = context.getResources()) != null) {
                    numValueOf = Integer.valueOf(resources.getColor(R.color.Link_100));
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SnsMethodCalculate.markStartTimeMs("getClickTextColor", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
                    SnsMethodCalculate.markEndTimeMs("getClickTextColor", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
                    numValueOf = Integer.valueOf(Color.parseColor(z0Var.f375074d));
                    if (oj.C() && !x8.K0(z0Var.d())) {
                        numValueOf = Integer.valueOf(Color.parseColor(z0Var.d()));
                    }
                    objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                if (Result.m317isFailureimpl(objM311constructorimpl)) {
                    p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
                }
                Result.m317isFailureimpl(objM311constructorimpl);
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    TextView textViewA4 = A();
                    if (textViewA4 != null) {
                        textViewA4.setTextColor(iIntValue);
                    }
                }
                FrameLayout frameLayout2 = this.f256409s;
                if (frameLayout2 != null) {
                    frameLayout2.setClipToOutline(true);
                }
                FrameLayout frameLayout3 = this.f256409s;
                if (frameLayout3 != null) {
                    frameLayout3.setOutlineProvider(new r1(d0.a(4)));
                }
                FrameLayout frameLayout4 = this.f256409s;
                if (frameLayout4 != null) {
                    frameLayout4.setOnClickListener(new a(this, z0Var, model));
                }
                FrameLayout frameLayout5 = this.f256409s;
                if (frameLayout5 != null) {
                    frameLayout5.setVisibility(0);
                }
                SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
            }
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        super.u((SnsInfo) obj);
        FrameLayout frameLayout = this.f256409s;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
    }

    public final ImageView y() {
        SnsMethodCalculate.markStartTimeMs("getMWxaGameIcon", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        ImageView imageView = (ImageView) ((oh5.n) this.f256410t).getValue();
        SnsMethodCalculate.markEndTimeMs("getMWxaGameIcon", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        return imageView;
    }

    public final ImageView z() {
        SnsMethodCalculate.markStartTimeMs("getMWxaTagClickIcon", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        ImageView imageView = (ImageView) ((oh5.n) this.f256412v).getValue();
        SnsMethodCalculate.markEndTimeMs("getMWxaTagClickIcon", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
        return imageView;
    }
}
