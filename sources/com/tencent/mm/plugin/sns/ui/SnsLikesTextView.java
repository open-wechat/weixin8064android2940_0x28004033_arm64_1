package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PBool;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class SnsLikesTextView extends RelativeLayout implements yp {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f157466z = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f157467d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f157468e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f157469f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f157470g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f157471h;

    /* renamed from: i, reason: collision with root package name */
    public MaskTextView f157472i;

    /* renamed from: m, reason: collision with root package name */
    public final SpannableStringBuilder f157473m;

    /* renamed from: n, reason: collision with root package name */
    public int f157474n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f157475o;

    /* renamed from: p, reason: collision with root package name */
    public int f157476p;

    /* renamed from: q, reason: collision with root package name */
    public q1 f157477q;

    /* renamed from: r, reason: collision with root package name */
    public PBool f157478r;

    /* renamed from: s, reason: collision with root package name */
    public HashMap f157479s;

    /* renamed from: t, reason: collision with root package name */
    public BaseTimeLineItem.BaseViewHolder f157480t;

    /* renamed from: u, reason: collision with root package name */
    public vs f157481u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f157482v;

    /* renamed from: w, reason: collision with root package name */
    public String f157483w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f157484x;

    /* renamed from: y, reason: collision with root package name */
    public final Runnable f157485y;

    public SnsLikesTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() {
        BaseTimeLineItem.BaseViewHolder baseViewHolder;
        SnsMethodCalculate.markStartTimeMs("checkShrinkMode", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        Integer num = (Integer) this.f157479s.get(this.f157467d);
        if (num != null) {
            int iIntValue = num.intValue();
            SpannableStringBuilder spannableStringBuilder = this.f157473m;
            if (iIntValue == 0) {
                int lineCount = this.f157472i.getLayout().getLineCount();
                this.f157471h.setVisibility(8);
                if (lineCount > this.f157474n && (baseViewHolder = this.f157480t) != null) {
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.Y(baseViewHolder.f159370i, this.f157481u, spannableStringBuilder.toString(), spannableStringBuilder.toString(), lineCount, lineCount, false, this.f157480t.f159358c, this.f157474n);
                }
            } else if (iIntValue == 1) {
                int lineCount2 = this.f157472i.getLayout().getLineCount();
                int iMax = Math.max(Math.min(this.f157474n, lineCount2), 0);
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(0, this.f157472i.getLayout().getLineVisibleEnd(iMax - 1));
                int iLastIndexOf = charSequenceSubSequence.toString().lastIndexOf(",");
                SpannableStringBuilder spannableStringBuilder2 = (iLastIndexOf <= 0 || iLastIndexOf >= charSequenceSubSequence.length()) ? new SpannableStringBuilder(charSequenceSubSequence) : new SpannableStringBuilder(charSequenceSubSequence.subSequence(0, iLastIndexOf));
                String string = spannableStringBuilder2.toString();
                spannableStringBuilder2.append((CharSequence) ",...");
                this.f157472i.setText(spannableStringBuilder2, TextView.BufferType.SPANNABLE);
                this.f157471h.setVisibility(0);
                this.f157469f.setText(getContext().getString(R.string.jca));
                this.f157470g.setRotation(90.0f);
                this.f157470g.setImageDrawable(com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_filled_arrow, getContext().getResources().getColor(R.color.f36137vo)));
                BaseTimeLineItem.BaseViewHolder baseViewHolder2 = this.f157480t;
                if (baseViewHolder2 != null) {
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.Y(baseViewHolder2.f159370i, this.f157481u, string, spannableStringBuilder.toString(), iMax, lineCount2, true, this.f157480t.f159358c, this.f157474n);
                }
            } else if (iIntValue == 2) {
                int lineCount3 = this.f157472i.getLayout().getLineCount();
                this.f157472i.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                this.f157471h.setVisibility(0);
                this.f157470g.setRotation(-90.0f);
                this.f157470g.setImageDrawable(com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_filled_arrow, getContext().getResources().getColor(R.color.f36137vo)));
                this.f157469f.setText(getContext().getString(R.string.jc_));
                BaseTimeLineItem.BaseViewHolder baseViewHolder3 = this.f157480t;
                if (baseViewHolder3 != null) {
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.Y(baseViewHolder3.f159370i, this.f157481u, spannableStringBuilder.toString(), spannableStringBuilder.toString(), lineCount3, lineCount3, false, this.f157480t.f159358c, this.f157474n);
                }
            } else if (iIntValue == 3) {
                int lineCount4 = this.f157472i.getLayout().getLineCount();
                String str = (String) rg0.j1.u().d().l(2, null);
                String str2 = (String) rg0.j1.u().d().l(4, null);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = getContext();
                float textSize = this.f157472i.getTextSize();
                ((w90.e) xVar).getClass();
                SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize);
                int iMax2 = Math.max(Math.min(this.f157474n, lineCount4), 0);
                CharSequence charSequenceSubSequence2 = spannableStringBuilder.subSequence(0, this.f157472i.getLayout().getLineVisibleEnd(iMax2 - 1));
                int iLastIndexOf2 = charSequenceSubSequence2.toString().lastIndexOf(",");
                SpannableStringBuilder spannableStringBuilder3 = (iLastIndexOf2 <= 0 || iLastIndexOf2 >= charSequenceSubSequence2.length()) ? new SpannableStringBuilder(charSequenceSubSequence2) : new SpannableStringBuilder(charSequenceSubSequence2.subSequence(0, iLastIndexOf2));
                spannableStringJ.setSpan(new com.tencent.mm.pluginsdk.ui.span.b1(getContext(), str, new bj(this, str), this.f157476p == 10 ? 3 : 2), 0, spannableStringJ.length(), 33);
                StringBuilder sb6 = new StringBuilder(spannableStringBuilder3.toString());
                spannableStringBuilder3.append((CharSequence) ",...").append((CharSequence) ",").append((CharSequence) spannableStringJ);
                this.f157472i.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                this.f157471h.setVisibility(0);
                this.f157469f.setText(getContext().getString(R.string.jca));
                this.f157470g.setRotation(90.0f);
                this.f157470g.setImageDrawable(com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_filled_arrow, getContext().getResources().getColor(R.color.f36137vo)));
                BaseTimeLineItem.BaseViewHolder baseViewHolder4 = this.f157480t;
                if (baseViewHolder4 != null) {
                    com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                    View view = baseViewHolder4.f159370i;
                    vs vsVar = this.f157481u;
                    sb6.append(",");
                    sb6.append((CharSequence) spannableStringJ);
                    l0Var.Y(view, vsVar, sb6.toString(), spannableStringBuilder.toString(), iMax2, lineCount4, true, this.f157480t.f159358c, this.f157474n);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShrinkMode", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(b65.c r25, int r26, com.tencent.mm.plugin.sns.ui.pp r27, java.lang.String r28, int r29, boolean r30, com.tencent.mm.pointers.PBool r31, com.tencent.mm.plugin.sns.ui.vs r32, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r33) {
        /*
            Method dump skipped, instructions count: 1146
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsLikesTextView.b(b65.c, int, com.tencent.mm.plugin.sns.ui.pp, java.lang.String, int, boolean, com.tencent.mm.pointers.PBool, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder):boolean");
    }

    public boolean c(b65.c cVar, int i16, String str, int i17, boolean z16, vs vsVar, boolean z17) {
        String str2;
        String str3;
        SnsInfo snsInfo;
        String strF;
        SnsInfo snsInfo2;
        String str4 = "  ";
        String str5 = ", ";
        SnsMethodCalculate.markStartTimeMs("setLikedListLayout", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        this.f157474n = i17;
        this.f157467d = str;
        this.f157476p = i16;
        this.f157475o = z16;
        this.f157481u = vsVar;
        SpannableStringBuilder spannableStringBuilder = this.f157473m;
        spannableStringBuilder.clear();
        StringBuffer stringBuffer = new StringBuffer();
        int iB = cVar.b();
        int[] iArr = new int[iB];
        int[] iArr2 = new int[cVar.b()];
        int i18 = 0;
        boolean z18 = true;
        while (i18 < cVar.b()) {
            try {
                String str6 = (String) ((h65.j) cVar.a(i18)).a(1);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                int i19 = iB;
                Context context = getContext();
                float textSize = this.f157472i.getTextSize();
                ((w90.e) xVar).getClass();
                SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str6, textSize);
                if (z18) {
                    if (vsVar == null || (snsInfo2 = vsVar.f160842a) == null || !snsInfo2.isSocialAttitudeAd()) {
                        spannableStringBuilder.append((CharSequence) " ");
                        stringBuffer.append(" ");
                    } else {
                        spannableStringBuilder.append((CharSequence) str4);
                        stringBuffer.append(str4);
                    }
                    z18 = false;
                } else {
                    spannableStringBuilder.append((CharSequence) str5);
                    stringBuffer.append(str5);
                }
                int length = spannableStringBuilder.length();
                iArr[i18] = length;
                iArr2[i18] = length + str6.length();
                stringBuffer.append(str6);
                spannableStringBuilder.append((CharSequence) spannableStringJ);
                String str7 = (String) ((h65.j) cVar.a(i18)).a(0);
                ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
                MaskTextView maskTextView = this.f157472i;
                String str8 = str4;
                String str9 = str5;
                ImageSpan imageSpanYa = ((ia0.f1) k0Var).ya(maskTextView, str7, s44.c.SNS_COMMENT, maskTextView.getTextSize());
                if (imageSpanYa != null) {
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.setSpan(imageSpanYa, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                }
                i18++;
                iB = i19;
                str4 = str8;
                str5 = str9;
            } catch (Exception e16) {
                str2 = "setLikedListLayout";
                str3 = "com.tencent.mm.plugin.sns.ui.SnsLikesTextView";
                boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsLikesTextView", "setLikedList  e:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            }
        }
        int i26 = iB;
        int iH = is4.a.h(getContext(), R.dimen.f36511cs);
        Drawable drawableG = pw3.d1.g(getContext(), iH, iH, is4.a.h(getContext(), R.dimen.f36464bn), z17);
        if (vsVar == null || (snsInfo = vsVar.f160842a) == null || !snsInfo.isSocialAttitudeAd()) {
            this.f157472i.setTag(R.id.n5q, "");
            y45.n nVar = new y45.n(drawableG, 1);
            drawableG.getIntrinsicHeight();
            this.f157472i.getTextSize();
            is4.a.b(getContext(), 2);
            spannableStringBuilder.setSpan(nVar, 0, 1, 33);
        } else {
            String str10 = vsVar.f160842a.getAdXml().adSocialInfo.cheerIcon;
            if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(vsVar.f160842a.getAdXml().adSocialInfo.cheerIconDark)) {
                str10 = vsVar.f160842a.getAdXml().adSocialInfo.cheerIconDark;
            }
            this.f157472i.setTag(R.id.n5q, str10);
            this.f157482v = drawableG;
            zx3.p pVar = vsVar.f160842a.getAdXml().adSocialInfo.f447926m;
            if (vsVar.f160842a.isFireworkCheerAd() && pVar != null) {
                Boolean bool = (Boolean) iv3.e4.f272785d.c(bv3.d0.c(vsVar.f160842a));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLikesTextView", "firework cheerIcon refresh canChange " + bool, null);
                if (bool == null || !bool.booleanValue()) {
                    strF = pVar.f();
                    if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.g())) {
                        strF = pVar.g();
                    }
                } else {
                    strF = pVar.d();
                    if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.e())) {
                        strF = pVar.e();
                    }
                }
                str10 = strF;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLikesTextView", "firework cheerIcon imgUrl " + str10, null);
            }
            this.f157483w = str10;
            Drawable drawable = this.f157484x;
            if (drawable != null) {
                drawableG = drawable;
            }
            spannableStringBuilder.setSpan(new y45.n(drawableG, 1), 0, 1, 33);
            bv3.m.g(str10, new ej(this));
        }
        int i27 = i16 == 10 ? 3 : 2;
        for (int i28 = 0; i28 < i26; i28++) {
            spannableStringBuilder.setSpan(new com.tencent.mm.pluginsdk.ui.span.b1(getContext(), (String) ((h65.j) cVar.a(i28)).a(0), new com.tencent.mm.pluginsdk.ui.span.a1() { // from class: com.tencent.mm.plugin.sns.ui.SnsLikesTextView$$a
                @Override // com.tencent.mm.pluginsdk.ui.span.a1
                public final void a(View view, Object obj) {
                    int i29 = SnsLikesTextView.f157466z;
                    SnsLikesTextView snsLikesTextView = this.f157486a;
                    snsLikesTextView.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$setLikedListLayout$0", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
                    q1 q1Var = snsLikesTextView.f157477q;
                    if (q1Var != null) {
                        q1Var.f160311b = 13;
                        q1Var.a(view, obj);
                    }
                    SnsMethodCalculate.markEndTimeMs("lambda$setLikedListLayout$0", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
                }
            }, i27), iArr[i28], iArr2[i28], 33);
        }
        SnsMethodCalculate.markStartTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        pw3.d1.f331405a.h(spannableStringBuilder, z17);
        SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
        this.f157472i.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        this.f157472i.setOriginText(stringBuffer.toString());
        if (i17 > 0) {
            if (getTag() != null && (getTag() instanceof String) && com.tencent.mm.sdk.platformtools.x8.D0((String) getTag(), spannableStringBuilder.toString())) {
                this.f157468e = true;
                a();
            }
            setTag(spannableStringBuilder.toString());
            this.f157471h.setVisibility(8);
            this.f157468e = false;
            requestLayout();
            SnsMethodCalculate.markEndTimeMs("setLikedListLayout", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
            return true;
        }
        str2 = "setLikedListLayout";
        str3 = "com.tencent.mm.plugin.sns.ui.SnsLikesTextView";
        SnsMethodCalculate.markEndTimeMs(str2, str3);
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.yp
    public String getKey() {
        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        String str = this.f157467d;
        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        return str;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        HashMap map;
        PBool pBool;
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        super.onLayout(z16, i16, i17, i18, i19);
        int lineCount = this.f157472i.getLineCount();
        int i26 = this.f157474n;
        if (i26 > 0 && lineCount > i26 && (pBool = this.f157478r) != null) {
            pBool.value = true;
        }
        if (i26 > 0 && (map = this.f157479s) != null) {
            if (this.f157468e) {
                SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
                return;
            }
            this.f157468e = true;
            if (map.get(this.f157467d) == null) {
                if (!this.f157475o || lineCount <= this.f157474n) {
                    this.f157479s.put(this.f157467d, 0);
                } else {
                    this.f157479s.put(this.f157467d, 1);
                }
            }
            post(this.f157485y);
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    public void setClickableCallBack(q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("setClickableCallBack", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        this.f157477q = q1Var;
        SnsMethodCalculate.markEndTimeMs("setClickableCallBack", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    public void setCollapseibleLikeMap(HashMap<String, Integer> map) {
        SnsMethodCalculate.markStartTimeMs("setCollapseibleLikeMap", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        this.f157479s = map;
        SnsMethodCalculate.markEndTimeMs("setCollapseibleLikeMap", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    public void setLikeTvTag(Object obj) {
        SnsMethodCalculate.markStartTimeMs("setLikeTvTag", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        MaskTextView maskTextView = this.f157472i;
        if (maskTextView != null) {
            maskTextView.setTag(obj);
        }
        SnsMethodCalculate.markEndTimeMs("setLikeTvTag", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    public void setLikedTextTouchListener(View.OnTouchListener onTouchListener) {
        SnsMethodCalculate.markStartTimeMs("setLikedTextTouchListener", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        MaskTextView maskTextView = this.f157472i;
        if (maskTextView != null) {
            maskTextView.setOnTouchListener(onTouchListener);
        }
        SnsMethodCalculate.markEndTimeMs("setLikedTextTouchListener", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    public void setOpClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOpClickListener", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        LinearLayout linearLayout = this.f157471h;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(onClickListener);
        }
        SnsMethodCalculate.markEndTimeMs("setOpClickListener", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    public void setOpTvTag(Object obj) {
        SnsMethodCalculate.markStartTimeMs("setOpTvTag", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        LinearLayout linearLayout = this.f157471h;
        if (linearLayout != null) {
            linearLayout.setTag(obj);
        }
        SnsMethodCalculate.markEndTimeMs("setOpTvTag", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }

    public SnsLikesTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f157467d = null;
        this.f157468e = true;
        this.f157469f = null;
        this.f157470g = null;
        this.f157471h = null;
        this.f157472i = null;
        this.f157473m = new SpannableStringBuilder(" ");
        this.f157474n = 0;
        this.f157475o = false;
        this.f157476p = 0;
        this.f157477q = null;
        this.f157478r = null;
        this.f157479s = null;
        this.f157480t = null;
        this.f157481u = null;
        this.f157485y = new dj(this);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        View.inflate(getContext(), R.layout.csd, this);
        this.f157469f = (TextView) findViewById(R.id.n9u);
        this.f157470g = (ImageView) findViewById(R.id.n9s);
        this.f157471h = (LinearLayout) findViewById(R.id.n9t);
        this.f157472i = (MaskTextView) findViewById(R.id.n9v);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
    }
}
