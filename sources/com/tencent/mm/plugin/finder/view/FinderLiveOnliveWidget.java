package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.Metadata;
import org.libpag.PAGFile;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u0019\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001f\u0010 B!\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010!\u001a\u00020\u0003\u00a2\u0006\u0004\b\u001f\u0010\"J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tJ\b\u0010\f\u001a\u0004\u0018\u00010\tR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00038B@\u0002X\u0082\u000e\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00038B@\u0002X\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00038B@\u0002X\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00038B@\u0002X\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveOnliveWidget;", "Landroid/widget/LinearLayout;", "Lm00/m0;", "", "visibility", "Loh5/f0;", "setVisibility", "style", "setLogoStyle", "", MimeTypes.BASE_TYPE_TEXT, "setText", "getText", "o", "Ljava/lang/Integer;", "getLogoViewW", "()Ljava/lang/Integer;", "logoViewW", "p", "getLogoViewH", "logoViewH", "y", "getDescW", "descW", "z", "getDescH", "descH", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/fc", "finder-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveOnliveWidget extends LinearLayout implements m00.m0 {
    public static final /* synthetic */ int G = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;

    /* renamed from: d */
    public int f123403d;

    /* renamed from: e */
    public int f123404e;

    /* renamed from: f */
    public Drawable f123405f;

    /* renamed from: g */
    public String f123406g;

    /* renamed from: h */
    public float f123407h;

    /* renamed from: i */
    public MMPAGView f123408i;

    /* renamed from: m */
    public ImageView f123409m;

    /* renamed from: n */
    public TextView f123410n;

    /* renamed from: o, reason: from kotlin metadata */
    public Integer logoViewW;

    /* renamed from: p, reason: from kotlin metadata */
    public Integer logoViewH;

    /* renamed from: q */
    public int f123413q;

    /* renamed from: r */
    public int f123414r;

    /* renamed from: s */
    public int f123415s;

    /* renamed from: t */
    public boolean f123416t;

    /* renamed from: u */
    public boolean f123417u;

    /* renamed from: v */
    public boolean f123418v;

    /* renamed from: w */
    public int f123419w;

    /* renamed from: x */
    public String f123420x;

    /* renamed from: y, reason: from kotlin metadata */
    public Integer descW;

    /* renamed from: z, reason: from kotlin metadata */
    public Integer descH;

    static {
        fc fcVar = new fc(null);
        ((mo2.i) ((m00.n0) bv4.n0.c(m00.n0.class))).getClass();
        x52.nl nlVar = x52.nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.C0).getValue()).p()).intValue() == 0) {
            md2.j4.f304079a.P("Finder.LiveOnliveWidget");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveOnliveWidget", "tryLoadLibrary pag start " + com.tencent.mm.sdk.platformtools.a0.c(), null);
        if (com.tencent.mm.sdk.platformtools.a0.c()) {
            ((mo2.i) ((m00.n0) bv4.n0.c(m00.n0.class))).getClass();
            ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("xlab");
            fcVar.a();
        } else {
            fcVar.a();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveOnliveWidget", "tryLoadLibrary pag end", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveOnliveWidget(Context context, AttributeSet attrs) throws Exception {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123403d = 2;
        this.f123407h = 1.0f;
        this.logoViewW = 0;
        this.logoViewH = 0;
        this.descW = 0;
        this.descH = 0;
        this.D = s65.x.a(getContext(), 10.0f);
        b(attrs, 0);
        a();
    }

    private final Integer getDescH() {
        Integer num;
        Integer num2 = this.descH;
        if ((num2 != null && num2.intValue() == 0) || (num = this.descH) == null) {
            return -2;
        }
        return num;
    }

    private final Integer getDescW() {
        Integer num;
        Integer num2 = this.descW;
        if ((num2 != null && num2.intValue() == 0) || (num = this.descW) == null) {
            return -2;
        }
        return num;
    }

    private final Integer getLogoViewH() {
        Integer num;
        Integer num2 = this.logoViewH;
        if ((num2 != null && num2.intValue() == 0) || (num = this.logoViewH) == null) {
            return -2;
        }
        return num;
    }

    private final Integer getLogoViewW() {
        Integer num;
        Integer num2 = this.logoViewW;
        if ((num2 != null && num2.intValue() == 0) || (num = this.logoViewW) == null) {
            return -2;
        }
        return num;
    }

    public final void a() throws Exception {
        MMPAGView mMPAGView;
        setOrientation(0);
        boolean z16 = this.f123416t;
        if (!z16 && !this.f123418v && this.f123419w == 0) {
            throw new Exception("neither amin or logo been set");
        }
        if (z16 && (this.f123418v || this.f123419w != 0)) {
            throw new Exception("either amin or logo been set");
        }
        if (this.f123404e != 0) {
            setBackground(this.f123405f);
        }
        if (this.f123416t) {
            ((mo2.i) ((m00.n0) bv4.n0.c(m00.n0.class))).getClass();
            ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("xlab");
            if (this.f123408i == null) {
                Context context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                MMPAGView mMPAGView2 = new MMPAGView(context);
                this.f123408i = mMPAGView2;
                mMPAGView2.o(qy1.d.g().i("clicfg_mmpagview_live_onlive_rfx_switch", 0, false, false) == 1);
            }
            Integer logoViewW = getLogoViewW();
            kotlin.jvm.internal.o.d(logoViewW);
            int iIntValue = logoViewW.intValue();
            Integer logoViewH = getLogoViewH();
            kotlin.jvm.internal.o.d(logoViewH);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iIntValue, logoViewH.intValue());
            layoutParams.setMargins(this.f123413q, 0, this.f123414r, 0);
            layoutParams.gravity = 16;
            MMPAGView mMPAGView3 = this.f123408i;
            if (mMPAGView3 != null) {
                mMPAGView3.setLayoutParams(layoutParams);
            }
            ((mo2.i) ((m00.n0) bv4.n0.c(m00.n0.class))).getClass();
            ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("pag");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f123406g)) {
                MMPAGView mMPAGView4 = this.f123408i;
                if (mMPAGView4 != null && mMPAGView4.getUseRfx()) {
                    MMPAGView mMPAGView5 = this.f123408i;
                    if (mMPAGView5 != null) {
                        mMPAGView5.setComposition(RfxPagFile.Load(getContext().getAssets(), this.f123406g));
                    }
                } else {
                    MMPAGView mMPAGView6 = this.f123408i;
                    if (mMPAGView6 != null) {
                        mMPAGView6.setComposition(PAGFile.Load(getContext().getAssets(), this.f123406g));
                    }
                }
            } else if (this.f123415s == getResources().getColor(R.color.pv)) {
                MMPAGView mMPAGView7 = this.f123408i;
                if (mMPAGView7 != null && mMPAGView7.getUseRfx()) {
                    MMPAGView mMPAGView8 = this.f123408i;
                    if (mMPAGView8 != null) {
                        mMPAGView8.setComposition(RfxPagFile.Load(getContext().getAssets(), "finder_live_logo_amin_red.pag"));
                    }
                } else {
                    MMPAGView mMPAGView9 = this.f123408i;
                    if (mMPAGView9 != null) {
                        mMPAGView9.setComposition(PAGFile.Load(getContext().getAssets(), "finder_live_logo_amin_red.pag"));
                    }
                }
            } else {
                MMPAGView mMPAGView10 = this.f123408i;
                if (mMPAGView10 != null && mMPAGView10.getUseRfx()) {
                    MMPAGView mMPAGView11 = this.f123408i;
                    if (mMPAGView11 != null) {
                        mMPAGView11.setComposition(RfxPagFile.Load(getContext().getAssets(), "finder_live_logo_amin_white.pag"));
                    }
                } else {
                    MMPAGView mMPAGView12 = this.f123408i;
                    if (mMPAGView12 != null) {
                        mMPAGView12.setComposition(PAGFile.Load(getContext().getAssets(), "finder_live_logo_amin_white.pag"));
                    }
                }
            }
            MMPAGView mMPAGView13 = this.f123408i;
            if (mMPAGView13 != null) {
                mMPAGView13.setAlpha(this.f123407h);
            }
            addView(this.f123408i, 0);
            MMPAGView mMPAGView14 = this.f123408i;
            if (mMPAGView14 != null) {
                mMPAGView14.setRepeatCount(-1);
            }
            if (this.f123417u && (mMPAGView = this.f123408i) != null) {
                mMPAGView.g();
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveOnliveWidget", "showAnim auto play:" + this.f123417u, null);
        }
        if (this.f123418v) {
            if (this.f123409m == null) {
                this.f123409m = new ImageView(getContext());
            }
            if (this.f123419w != 0) {
                ImageView imageView = this.f123409m;
                if (imageView != null) {
                    Resources resources = getContext().getResources();
                    int i16 = this.f123419w;
                    ThreadLocal threadLocal = w3.q.f388726a;
                    imageView.setImageDrawable(w3.l.a(resources, i16, null));
                }
            } else {
                ImageView imageView2 = this.f123409m;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(com.tencent.mm.ui.gk.e(getContext(), R.raw.finder_live_logo, this.f123415s));
                }
            }
            Integer logoViewW2 = getLogoViewW();
            kotlin.jvm.internal.o.d(logoViewW2);
            int iIntValue2 = logoViewW2.intValue();
            Integer logoViewH2 = getLogoViewH();
            kotlin.jvm.internal.o.d(logoViewH2);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iIntValue2, logoViewH2.intValue());
            layoutParams2.setMargins(this.f123413q, 0, this.f123414r, 0);
            layoutParams2.gravity = 16;
            ImageView imageView3 = this.f123409m;
            if (imageView3 != null) {
                imageView3.setLayoutParams(layoutParams2);
            }
            addView(this.f123409m, 0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveOnliveWidget", "showImage logoImgId:" + this.f123419w, null);
        }
        d();
    }

    public final void b(AttributeSet attributeSet, int i16) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, sc0.a.f354661a, i16, 0);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i17 = typedArrayObtainStyledAttributes.getInt(18, 0);
            this.f123404e = i17;
            switch (i17) {
                case 1:
                    this.f123405f = getContext().getResources().getDrawable(R.drawable.a4y, null);
                    this.f123415s = getResources().getColor(R.color.an);
                    this.logoViewW = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.logoViewH = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.C = getContext().getResources().getColor(R.color.an);
                    this.D = s65.x.a(getContext(), 10.0f);
                    this.A = s65.x.a(getContext(), 2.0f);
                    this.f123420x = getContext().getResources().getString(R.string.esk);
                    this.E = false;
                    break;
                case 2:
                    this.f123405f = getContext().getResources().getDrawable(R.drawable.a4r, null);
                    this.f123415s = getResources().getColor(R.color.pv);
                    this.logoViewW = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.logoViewH = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.C = getContext().getResources().getColor(R.color.pv);
                    this.D = s65.x.a(getContext(), 10.0f);
                    this.A = s65.x.a(getContext(), 2.0f);
                    this.f123420x = getContext().getResources().getString(R.string.esk);
                    this.E = false;
                    break;
                case 3:
                    this.f123405f = null;
                    this.f123415s = getResources().getColor(R.color.an);
                    this.logoViewW = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.cz));
                    this.logoViewH = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.cz));
                    this.C = getContext().getResources().getColor(R.color.an);
                    this.D = s65.x.a(getContext(), 17.0f);
                    this.A = s65.x.a(getContext(), 4.0f);
                    this.f123420x = getContext().getResources().getString(R.string.dcj);
                    this.E = true;
                    break;
                case 4:
                    this.f123405f = null;
                    this.f123415s = getResources().getColor(R.color.an);
                    this.logoViewW = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.cs));
                    this.logoViewH = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.cs));
                    this.C = getContext().getResources().getColor(R.color.an);
                    this.D = s65.x.a(getContext(), 15.0f);
                    this.A = s65.x.a(getContext(), 4.0f);
                    this.f123420x = getContext().getResources().getString(R.string.dcj);
                    this.E = true;
                    break;
                case 5:
                    this.f123405f = null;
                    this.f123415s = getResources().getColor(R.color.pv);
                    this.logoViewW = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.dv));
                    this.logoViewH = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.dv));
                    this.f123420x = "";
                    break;
                case 6:
                    this.f123405f = getContext().getResources().getDrawable(R.drawable.a4z, null);
                    this.f123415s = getResources().getColor(R.color.an);
                    this.logoViewW = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.logoViewH = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.C = getContext().getResources().getColor(R.color.an);
                    this.D = s65.x.a(getContext(), 10.0f);
                    this.A = s65.x.a(getContext(), 2.0f);
                    this.f123420x = getContext().getResources().getString(R.string.eaw);
                    this.E = false;
                    break;
                case 7:
                    this.f123405f = getContext().getResources().getDrawable(R.drawable.cuc, null);
                    this.f123415s = getResources().getColor(R.color.t);
                    this.logoViewW = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.logoViewH = Integer.valueOf(getContext().getResources().getDimensionPixelOffset(R.dimen.c9));
                    this.C = getContext().getResources().getColor(R.color.t);
                    this.D = s65.x.a(getContext(), 10.0f);
                    this.A = s65.x.a(getContext(), 2.0f);
                    this.f123420x = getContext().getResources().getString(R.string.mio);
                    this.E = false;
                    break;
            }
            int i18 = typedArrayObtainStyledAttributes.getInt(19, 2);
            this.f123403d = i18;
            if (i18 == 1) {
                this.f123416t = true;
                this.f123418v = false;
                this.f123417u = typedArrayObtainStyledAttributes.getBoolean(12, false);
                this.f123406g = typedArrayObtainStyledAttributes.getString(1);
                this.f123407h = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
            } else {
                this.f123416t = false;
                this.f123418v = true;
                this.f123419w = typedArrayObtainStyledAttributes.getResourceId(15, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(13)) {
                this.f123415s = typedArrayObtainStyledAttributes.getColor(13, getResources().getColor(R.color.an));
            }
            if (typedArrayObtainStyledAttributes.hasValue(20)) {
                this.logoViewW = Integer.valueOf((int) typedArrayObtainStyledAttributes.getDimension(20, 0.0f));
            }
            if (typedArrayObtainStyledAttributes.hasValue(14)) {
                this.logoViewH = Integer.valueOf((int) typedArrayObtainStyledAttributes.getDimension(14, 0.0f));
            }
            if (typedArrayObtainStyledAttributes.hasValue(16)) {
                this.f123413q = (int) typedArrayObtainStyledAttributes.getDimension(16, 0.0f);
            }
            if (typedArrayObtainStyledAttributes.hasValue(17)) {
                this.f123414r = (int) typedArrayObtainStyledAttributes.getDimension(17, 0.0f);
            }
            if (typedArrayObtainStyledAttributes.hasValue(7)) {
                this.f123420x = typedArrayObtainStyledAttributes.getString(7);
            }
            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                this.descW = Integer.valueOf((int) typedArrayObtainStyledAttributes.getDimension(11, 0.0f));
            }
            if (typedArrayObtainStyledAttributes.hasValue(4)) {
                this.descH = Integer.valueOf((int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f));
            }
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                this.A = (int) typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            }
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                this.B = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            }
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                this.C = typedArrayObtainStyledAttributes.getColor(3, this.f123415s);
            }
            if (typedArrayObtainStyledAttributes.hasValue(10)) {
                this.D = (int) typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
            }
            if (typedArrayObtainStyledAttributes.hasValue(8)) {
                this.E = typedArrayObtainStyledAttributes.getBoolean(8, false);
            }
            if (typedArrayObtainStyledAttributes.hasValue(9)) {
                this.F = typedArrayObtainStyledAttributes.getBoolean(9, false);
            }
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.f123405f = typedArrayObtainStyledAttributes.getDrawable(2);
            }
            typedArrayObtainStyledAttributes.recycle();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }

    public void c() {
        if (this.f123403d != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveOnliveWidget", "playAnim error logoStyle:" + this.f123403d, null);
        } else {
            MMPAGView mMPAGView = this.f123408i;
            if (mMPAGView != null) {
                mMPAGView.g();
            }
        }
    }

    public final void d() {
        TextView textView;
        String str = this.f123420x;
        if (str == null || str.length() == 0) {
            return;
        }
        if (this.f123410n == null) {
            this.f123410n = new TextView(getContext());
        }
        Integer descW = getDescW();
        kotlin.jvm.internal.o.d(descW);
        int iIntValue = descW.intValue();
        Integer descH = getDescH();
        kotlin.jvm.internal.o.d(descH);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iIntValue, descH.intValue());
        layoutParams.setMargins(this.A, 0, this.B, 0);
        layoutParams.gravity = 16;
        TextView textView2 = this.f123410n;
        if (textView2 != null) {
            textView2.setLayoutParams(layoutParams);
        }
        TextView textView3 = this.f123410n;
        if (textView3 != null) {
            textView3.setText(this.f123420x);
        }
        TextView textView4 = this.f123410n;
        if (textView4 != null) {
            textView4.setGravity(16);
        }
        TextView textView5 = this.f123410n;
        if (textView5 != null) {
            textView5.setTextSize(0, this.D);
        }
        TextView textView6 = this.f123410n;
        if (textView6 != null) {
            textView6.setTextColor(this.C);
        }
        TextView textView7 = this.f123410n;
        if (textView7 != null) {
            textView7.setIncludeFontPadding(false);
        }
        if (this.E) {
            TextView textView8 = this.f123410n;
            com.tencent.mm.ui.oj.o0(textView8 != null ? textView8.getPaint() : null, 0.8f);
        }
        if (this.F && (textView = this.f123410n) != null) {
            textView.setShadowLayer(4.0f, 0.0f, 1.0f, Color.parseColor("#66000000"));
        }
        int childCount = getChildCount();
        if (childCount >= 0 && childCount < 2) {
            addView(this.f123410n, getChildCount());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveOnliveWidget", "showDesc desc:" + this.f123420x, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveOnliveWidget", "showDesc fail,childCount:" + getChildCount() + ", desc:" + this.f123420x, null);
    }

    public void e() {
        MMPAGView mMPAGView = this.f123408i;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
    }

    /* renamed from: getText, reason: from getter */
    public final String getF123420x() {
        return this.f123420x;
    }

    public void setLogoStyle(int i16) {
        this.f123403d = i16;
    }

    public final void setText(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        if (kotlin.jvm.internal.o.b(this.f123420x, text)) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            vs4.c.a();
            return;
        }
        if (indexOfChild(this.f123410n) != -1) {
            removeView(this.f123410n);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveOnliveWidget", "hideDesc", null);
        }
        this.f123420x = text;
        d();
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        MMPAGView mMPAGView;
        MMPAGView mMPAGView2;
        super.setVisibility(i16);
        if (i16 != 0) {
            if (!this.f123416t || (mMPAGView2 = this.f123408i) == null) {
                return;
            }
            mMPAGView2.n();
            return;
        }
        if (this.f123417u && this.f123416t && (mMPAGView = this.f123408i) != null) {
            mMPAGView.g();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveOnliveWidget(Context context, AttributeSet attrs, int i16) throws Exception {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123403d = 2;
        this.f123407h = 1.0f;
        this.logoViewW = 0;
        this.logoViewH = 0;
        this.descW = 0;
        this.descH = 0;
        this.D = s65.x.a(getContext(), 10.0f);
        b(attrs, i16);
        a();
    }
}
