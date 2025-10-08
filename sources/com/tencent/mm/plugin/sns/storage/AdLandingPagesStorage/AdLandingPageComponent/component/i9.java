package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i9 extends a2 {

    /* renamed from: s */
    public TextView f155533s;

    /* renamed from: t */
    public ViewGroup f155534t;

    /* renamed from: u */
    public de5.b f155535u;

    /* renamed from: v */
    public volatile boolean f155536v;

    public i9(Context context, nx3.m0 m0Var, ViewGroup viewGroup) {
        super(context, m0Var, viewGroup);
        this.f155536v = false;
    }

    public static /* synthetic */ TextView L(i9 i9Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        TextView textView = i9Var.f155533s;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        return textView;
    }

    public static /* synthetic */ nx3.m0 N(i9 i9Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        nx3.m0 m0VarO = i9Var.O();
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        return m0VarO;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            nx3.d0 d0Var = this.f155307e;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) d0Var.f315128h, (int) d0Var.f315126f, (int) d0Var.f315129i, (int) d0Var.f315127g);
        }
        this.f155313n.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        super.I();
        de5.b bVar = this.f155535u;
        if (bVar != null) {
            bVar.b();
        }
        this.f155536v = true;
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        super.K();
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
    }

    public final nx3.m0 O() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        nx3.m0 m0Var = (nx3.m0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        return m0Var;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        View view = this.f155313n;
        view.setBackgroundColor(this.f155308f);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.n4e);
        this.f155534t = viewGroup;
        viewGroup.setBackgroundColor(this.f155308f);
        view.findViewById(R.id.n4f).setBackgroundColor(this.f155308f);
        this.f155533s = (TextView) view.findViewById(R.id.n4f);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        if (O().G > 0.0f) {
            this.f155533s.setTextSize(0, O().G);
        }
        if (O().f315133p == 1) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(O().F)) {
                String strReplace = O().F.trim().replace("<icon", "<img");
                de5.b bVar = this.f155535u;
                if (bVar != null) {
                    bVar.b();
                }
                this.f155535u = new h9(this, strReplace);
                ((rd5.t0) rd5.t0.f344539d).g(this.f155535u);
            }
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(O().F)) {
            this.f155533s.setText(com.tencent.mm.smiley.w1.ga().sa(O().F.trim(), true));
        }
        if (O().H == 0) {
            this.f155533s.setGravity(3);
        } else if (O().H == 1) {
            this.f155533s.setGravity(17);
        } else if (O().H == 2) {
            this.f155533s.setGravity(5);
        }
        int i16 = O().Q;
        if (i16 != 0) {
            try {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f155534t.getLayoutParams();
                this.f155533s.setIncludeFontPadding(false);
                if (i16 == 1) {
                    layoutParams.addRule(10, -1);
                } else if (i16 == 2) {
                    layoutParams.addRule(15, -1);
                } else if (i16 == 3) {
                    layoutParams.addRule(12, -1);
                }
                this.f155534t.setLayoutParams(layoutParams);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageTextComponent", "textVerticalAlignment is " + i16 + ", " + th6.toString(), null);
            }
        }
        if (O().I == null || O().I.length() <= 0) {
            this.f155533s.setTextColor(Color.parseColor("#FFFFFF"));
        } else {
            try {
                this.f155533s.setTextColor(Color.parseColor(O().I));
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageTextComponent", "parse the color is error : " + O().I, null);
            }
        }
        if (O().P > 0.0f) {
            this.f155533s.setLineSpacing(0.0f, O().P + 1.0f);
        }
        TextPaint paint = this.f155533s.getPaint();
        if (O().f315170J) {
            paint.setFakeBoldText(true);
        }
        if (O().K) {
            paint.setTextSkewX(-0.25f);
        }
        if (O().L) {
            paint.setUnderlineText(true);
        }
        if (O().M > 0) {
            this.f155533s.setMaxLines(O().M);
        }
        if (O().N == 1) {
            TextView textView = this.f155533s;
            Context context = this.f155306d;
            SnsMethodCalculate.markStartTimeMs("getWechatNumTypeFace", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            if (ka.f155587a == null) {
                ka.f155587a = Typeface.createFromAsset(context.getAssets(), "fonts/WeChatNum.ttf");
            }
            Typeface typeface = ka.f155587a;
            SnsMethodCalculate.markEndTimeMs("getWechatNumTypeFace", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            textView.setTypeface(typeface);
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent");
        return R.layout.cq0;
    }
}
