package com.tencent.mm.plugin.finder.video;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.seek.FinderSeekBar;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import d05.z;
import de5.b;
import di5.a;
import di5.l;
import j42.a1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.j4;
import oh5.g;
import oh5.h;
import oh5.n;
import org.chromium.base.BaseSwitches;
import rd5.t0;
import rg0.j1;
import s42.e;
import wq4.v51;
import xm2.b0;
import xm2.c0;
import xm2.d0;
import xm2.e0;
import xm2.f0;
import xm2.g0;
import xm2.h0;
import xm2.i0;
import xm2.m0;
import xm2.m9;
import xm2.n0;
import xm2.n9;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010L\u001a\u00020K\u00a2\u0006\u0004\bM\u0010NB!\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010L\u001a\u00020K\u0012\u0006\u0010O\u001a\u00020\u0003\u00a2\u0006\u0004\bM\u0010PJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b \u0010!R\"\u0010)\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u00102\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0005\u0018\u00010*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b4\u0010\u001b\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\u001b\u001a\u0004\b:\u0010;R\u001b\u0010?\u001a\u0002088BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b=\u0010\u001b\u001a\u0004\b>\u0010;R\u001b\u0010A\u001a\u0002088BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b@\u0010;R*\u0010E\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010B8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H\u00a8\u0006Q"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lxm2/n9;", "", "visibility", "Loh5/f0;", "setSeekBarVisibility", "", "x", "setScaleProgress", "target", "setProgress", "getCurrentProgress", "getMaxProgress", "Lxm2/m9;", "callback", "setSeekBarCallback", "Lcom/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout;", BaseSwitches.V, "Lcom/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout;", "getFullSeekBarLayout", "()Lcom/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout;", "setFullSeekBarLayout", "(Lcom/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout;)V", "fullSeekBarLayout", "Lcom/tencent/mm/plugin/finder/video/seek/FinderSeekBar;", "w", "Loh5/g;", "getSeeker", "()Lcom/tencent/mm/plugin/finder/video/seek/FinderSeekBar;", "seeker", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "loadingView", "y", "F", "getSeekMaxProgress", "()F", "setSeekMaxProgress", "(F)V", "seekMaxProgress", "Lkotlin/Function1;", "", "z", "Ldi5/l;", "getOnThumbChange", "()Ldi5/l;", "setOnThumbChange", "(Ldi5/l;)V", "onThumbChange", "Landroid/view/ViewGroup;", "C", "getSeekerTimeLayout", "()Landroid/view/ViewGroup;", "seekerTimeLayout", "Landroid/widget/TextView;", "D", "getSeekerCurrentTitle", "()Landroid/widget/TextView;", "seekerCurrentTitle", ExifInterface.LONGITUDE_EAST, "getCurrentTimeTv", "currentTimeTv", "getSumTimeTv", "sumTimeTv", "Lkotlin/Function0;", "G", "Ldi5/a;", "isInScaleModeCallback", "()Ldi5/a;", "setInScaleModeCallback", "(Ldi5/a;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedNewSeekBarLayout extends ConstraintLayout implements n9 {
    public static final Set S = new LinkedHashSet();
    public boolean A;
    public AnimatorSet B;

    /* renamed from: C, reason: from kotlin metadata */
    public final g seekerTimeLayout;

    /* renamed from: D, reason: from kotlin metadata */
    public final g seekerCurrentTitle;

    /* renamed from: E */
    public final g currentTimeTv;

    /* renamed from: F, reason: from kotlin metadata */
    public final g sumTimeTv;

    /* renamed from: G, reason: from kotlin metadata */
    public a isInScaleModeCallback;
    public b H;
    public boolean I;

    /* renamed from: J */
    public MotionEvent f122739J;
    public MotionEvent K;
    public int L;
    public int M;
    public float N;
    public boolean P;
    public int Q;
    public List R;

    /* renamed from: v */
    public FinderFullSeekBarLayout fullSeekBarLayout;

    /* renamed from: w, reason: from kotlin metadata */
    public final g seeker;

    /* renamed from: x, reason: from kotlin metadata */
    public final g loadingView;

    /* renamed from: y, reason: from kotlin metadata */
    public float seekMaxProgress;

    /* renamed from: z, reason: from kotlin metadata */
    public l onThumbChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedNewSeekBarLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.seeker = h.a(new g0(this));
        this.loadingView = h.a(new d0(this));
        this.seekMaxProgress = a3.f181960a.getResources().getInteger(R.integer.w);
        this.seekerTimeLayout = h.a(new i0(this));
        this.seekerCurrentTitle = h.a(new h0(this));
        this.currentTimeTv = h.a(new b0(this));
        this.sumTimeTv = h.a(new n0(this));
        this.L = -1;
        this.N = Float.MIN_VALUE;
    }

    public static void F(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout, boolean z16, long j16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if (z16) {
            finderFeedNewSeekBarLayout.animate().alpha(0.0f).setDuration(200L).setListener(new c0(finderFeedNewSeekBarLayout)).start();
        } else {
            finderFeedNewSeekBarLayout.setSeekBarVisibility(4);
        }
    }

    private final TextView getCurrentTimeTv() {
        Object value = this.currentTimeTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getSeekerCurrentTitle() {
        Object value = this.seekerCurrentTitle.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final ViewGroup getSeekerTimeLayout() {
        Object value = this.seekerTimeLayout.getValue();
        o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final TextView getSumTimeTv() {
        Object value = this.sumTimeTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final void setScaleProgress(float f16) {
        MotionEvent motionEvent;
        float f17;
        String str;
        Object next;
        float f18;
        int max = getSeeker().getMax();
        if (max == 0 || (motionEvent = this.K) == null) {
            return;
        }
        float x16 = MotionEvent.obtain(motionEvent).getX();
        String str2 = "FinderFeedNewSeekBarLayout";
        if (!(this.N == Float.MIN_VALUE)) {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((n) a20.Nc).getValue()).p()).booleanValue()) {
                float fFloatValue = ((Number) ((o32.g) ((n) a20.Oc).getValue()).p()).floatValue() * this.Q;
                float fAbs = Math.abs(f16 - this.N);
                if (fAbs < fFloatValue) {
                    m2.j("FinderFeedNewSeekBarLayout", "checkOffset hit :" + fAbs + " threshold:" + fFloatValue + " x:" + f16 + " originX:" + this.N, null);
                    return;
                }
                m2.j("FinderFeedNewSeekBarLayout", "checkOffset: " + fAbs + " threshold:" + fFloatValue + "  x:" + f16 + " originX:" + this.N, null);
            }
        }
        a20 a20Var2 = a20.f118939a;
        float fIntValue = ((Number) ((o32.g) ((n) a20.f119278w9).getValue()).p()).intValue() / 100.0f;
        float f19 = this.M / max;
        float fIntValue2 = (f19 > 1.0f - fIntValue || f19 < fIntValue) ? ((Number) ((o32.g) ((n) a20.f119293x9).getValue()).p()).intValue() : ((Number) ((o32.g) ((n) a20.f119308y9).getValue()).p()).floatValue();
        int i16 = getContext().getResources().getDisplayMetrics().widthPixels;
        float f26 = f16 - x16;
        float f27 = (fIntValue2 * f26) / i16;
        int max2 = (int) (this.M + (getSeeker().getMax() * f27));
        if (max2 < 0) {
            max2 = 0;
        }
        if (max2 > getSeeker().getMax()) {
            max2 = getSeeker().getMax();
        }
        if (((Boolean) ((o32.g) ((n) a20.Nc).getValue()).p()).booleanValue()) {
            m2.j("FinderFeedNewSeekBarLayout", "setScaleProgress, ratio:" + f27 + " currentProcess: " + max2 + " startProgress: " + this.L + " x: " + f16 + " prePointX: " + x16 + " diff:" + f26 + " diffRatio:" + ((max2 - this.M) / getSeeker().getMax()) + " width: " + i16, null);
            Iterator it = getSeeker().tickMarkList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    f18 = -1.0f;
                    break;
                }
                hn2.b bVar = (hn2.b) it.next();
                if (bVar.a(max2 / r3.getMax())) {
                    f18 = bVar.f263426a;
                    break;
                }
            }
            if (f18 == -1.0f) {
                this.N = Float.MIN_VALUE;
            } else {
                max2 = (int) (f18 * getSeeker().getMax());
                this.N = f16;
                a1.v(this);
                m2.j("FinderFeedNewSeekBarLayout", "setScaleProgress hit currentProcess: " + max2 + " startProgress: " + this.L, null);
            }
        }
        Iterator it5 = getSeeker().highlightMarkList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                f17 = -1.0f;
                break;
            }
            hn2.a aVar = (hn2.a) it5.next();
            if (aVar.a(max2 / r3.getMax())) {
                f17 = aVar.f263426a;
                break;
            }
        }
        if (f17 == -1.0f) {
            this.N = Float.MIN_VALUE;
        } else {
            max2 = (int) (f17 * getSeeker().getMax());
            this.N = f16;
            a1.v(this);
            m2.j("FinderFeedNewSeekBarLayout", "setScaleProgress hit currentProcess: " + max2 + " startProgress: " + this.L, null);
        }
        this.M = max2;
        getSeeker().setProgress(max2);
        FinderSeekBar seekBar = getSeeker();
        o.g(seekBar, "seekBar");
        m2.j("FinderFeedNewSeekBarLayout", "onProgressChanged, progress: " + max2 + ", fromUser: true anchor " + seekBar.getF123031m(), null);
        float max3 = ((float) max2) / ((float) seekBar.getMax());
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.fullSeekBarLayout;
        if (finderFullSeekBarLayout != null) {
            float allSec = finderFullSeekBarLayout.getAllSec();
            finderFullSeekBarLayout.P((int) a4.a.a(max3 * allSec, 0.0f, allSec - 1.0f));
            long allSec2 = (long) (finderFullSeekBarLayout.getAllSec() * max3 * 1000);
            finderFullSeekBarLayout.getAllSec();
            List list = this.R;
            if (list == null) {
                getSeekerCurrentTitle().setVisibility(8);
                str = "FinderFeedNewSeekBarLayout";
            } else {
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        str = str2;
                        next = null;
                        break;
                    }
                    next = it6.next();
                    v51 v51Var = (v51) next;
                    str = str2;
                    if (((long) v51Var.getInteger(0)) * 1000 <= allSec2 && allSec2 <= ((long) v51Var.getInteger(1)) * 1000) {
                        break;
                    } else {
                        str2 = str;
                    }
                }
                v51 v51Var2 = (v51) next;
                if (v51Var2 != null) {
                    getSeekerCurrentTitle().setText(v51Var2.getString(2));
                    getSeekerCurrentTitle().setVisibility(0);
                } else {
                    getSeekerCurrentTitle().setVisibility(4);
                }
            }
        } else {
            str = "FinderFeedNewSeekBarLayout";
        }
        float f28 = 10 / this.seekMaxProgress;
        m2.j(str, "fromUserprogress: " + max3 + ' ' + seekBar.getF123031m(), null);
        if (!seekBar.getCheckAnchorIntersects() || max3 - f28 >= seekBar.getF123031m() || seekBar.getF123031m() >= max3 + f28) {
            this.A = false;
            return;
        }
        if (!this.A) {
            a1.v(seekBar);
        }
        this.A = true;
    }

    public final void setSeekBarVisibility(int i16) {
        getSeeker().setVisibility(i16);
        b bVar = this.H;
        if (bVar != null) {
            bVar.b();
        }
        this.H = null;
        if (i16 == 4) {
            getSeeker().setTickMarkVisibility(4);
            getSeeker().tickMarkList.clear();
        }
    }

    public final void C(MotionEvent ev5) throws Resources.NotFoundException {
        o.g(ev5, "ev");
        m2.j("FinderFeedNewSeekBarLayout", "do action: " + ev5, null);
        boolean z16 = false;
        if (!this.I || this.f122739J == null) {
            if (ev5.getAction() == 1 || ev5.getAction() == 3) {
                m2.j("FinderFeedNewSeekBarLayout", "error finish case", null);
                E();
            } else {
                this.I = true;
                ev5.getX();
                this.f122739J = ev5;
                FinderSeekBar seekBar = getSeeker();
                o.g(seekBar, "seekBar");
                this.L = getSeeker().getProgress();
                this.M = seekBar.getProgress();
                FinderFullSeekBarLayout finderFullSeekBarLayout = this.fullSeekBarLayout;
                if (finderFullSeekBarLayout != null) {
                    finderFullSeekBarLayout.setSeekMode(true);
                    finderFullSeekBarLayout.onStartTrackingTouch(seekBar);
                }
                getSeekerTimeLayout().setVisibility(0);
                getSeekerCurrentTitle().setVisibility(0);
                setSeekBarVisibility(0);
                b bVar = this.H;
                if (bVar != null) {
                    bVar.b();
                }
                Context context = getContext();
                o.f(context, "getContext(...)");
                z zVar = z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                e eVar = (e) zVar.a((AppCompatActivity) context).e(e.class);
                if (eVar != null) {
                    eVar.I3(8);
                }
                getSeeker().getLayoutParams().height = is4.a.b(getContext(), 8);
                getSeeker().setCheckAnchorIntersects(true);
                FinderSeekBar seeker = getSeeker();
                Drawable drawable = getResources().getDrawable(R.drawable.d4j);
                o.f(drawable, "getDrawable(...)");
                seeker.setAnchorDrawable(drawable);
                getSeeker().setThumb(is4.a.i(getContext(), R.drawable.cpe));
                getSeeker().setProgressDrawable(is4.a.i(getContext(), R.drawable.cpf));
                getSeeker().requestLayout();
                l lVar = this.onThumbChange;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
                this.Q = getSeeker().getThumb().getBounds().width();
                a20 a20Var = a20.f118939a;
                if (((Boolean) ((o32.g) ((n) a20.Nc).getValue()).p()).booleanValue()) {
                    getSeeker().post(new e0(this, seekBar));
                }
                FinderFullSeekBarLayout finderFullSeekBarLayout2 = this.fullSeekBarLayout;
                if (finderFullSeekBarLayout2 != null && !finderFullSeekBarLayout2.V) {
                    z16 = true;
                }
                if (z16) {
                    this.P = true;
                } else {
                    j1.u().d().x(y2.USERINFO_FINDER_NEW_SEEK_BAR_GUIDE_LAST_TIME_LONG_SYNC, -1L);
                }
                m2.j("FinderFeedNewSeekBarLayout", "is first action, locate to thumb", null);
            }
        } else if (ev5.getAction() == 3 || ev5.getAction() == 1) {
            MotionEvent motionEvent = this.K;
            if (motionEvent != null && motionEvent.getAction() == 0) {
                z16 = true;
            }
            if (z16) {
                m2.j("FinderFeedNewSeekBarLayout", "is click, to nothing", null);
            } else {
                setScaleProgress(ev5.getX());
                m2.j("FinderFeedNewSeekBarLayout", "is normal up, return thumb", null);
            }
            E();
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
            setScaleProgress(ev5.getX());
            m2.j("FinderFeedNewSeekBarLayout", "is normal action, return dis", null);
        }
        this.K = ev5;
    }

    public final void E() throws Resources.NotFoundException {
        if (this.I) {
            m2.j("FinderFeedNewSeekBarLayout", "isSeeking finish", null);
            getSeeker();
            getSeeker().setProgress(this.M);
            getSeeker().setTickMarkVisibility(4);
            Context context = getContext();
            o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            e eVar = (e) zVar.a((AppCompatActivity) context).e(e.class);
            if (eVar != null) {
                a aVar = this.isInScaleModeCallback;
                eVar.I3(aVar != null && ((Boolean) aVar.invoke()).booleanValue() ? 8 : 0);
            }
            getSeekerTimeLayout().setVisibility(8);
            getSeekerCurrentTitle().setVisibility(8);
            if (getSeeker().f123031m > 0.0f) {
                G();
            } else {
                getSeeker().getLayoutParams().height = is4.a.b(getContext(), 4);
                getSeeker().setThumb(is4.a.i(getContext(), R.drawable.cpd));
                getSeeker().setProgressDrawable(is4.a.i(getContext(), R.drawable.cpg));
            }
            l lVar = this.onThumbChange;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            getSeeker().setCheckAnchorIntersects(false);
            FinderSeekBar seeker = getSeeker();
            Drawable drawable = getResources().getDrawable(R.drawable.d4i);
            o.f(drawable, "getDrawable(...)");
            seeker.setAnchorDrawable(drawable);
            getSeeker().requestLayout();
            FinderFullSeekBarLayout finderFullSeekBarLayout = this.fullSeekBarLayout;
            if (finderFullSeekBarLayout != null) {
                finderFullSeekBarLayout.onStopTrackingTouch(getSeeker());
            }
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((n) a20.Nc).getValue()).p()).booleanValue()) {
                getSeeker().post(new f0(this));
            }
            if (this.P) {
                this.P = false;
                FinderFullSeekBarLayout finderFullSeekBarLayout2 = this.fullSeekBarLayout;
                if (finderFullSeekBarLayout2 != null) {
                    finderFullSeekBarLayout2.N();
                }
            }
            this.I = false;
            this.f122739J = null;
            this.K = null;
            this.L = -1;
        }
    }

    public final void G() {
        getSeeker().getLayoutParams().height = getContext().getResources().getDimensionPixelSize(R.dimen.bj);
        getSeeker().setThumb(null);
        getSeeker().setProgressDrawable(is4.a.i(getContext(), R.drawable.d4m));
        getSeeker().setVisibility(0);
        getSeeker().tickMarkList.clear();
        getSeeker().requestLayout();
    }

    public final void H() {
        getSeeker().getLayoutParams().height = getContext().getResources().getDimensionPixelSize(R.dimen.bl);
        getSeeker().setThumb(is4.a.i(getContext(), R.drawable.cpd));
        getSeeker().setProgressDrawable(is4.a.i(getContext(), R.drawable.cpg));
        getSeeker().requestLayout();
        getSeeker().setVisibility(0);
        setSeekBarVisibility(0);
        b bVar = this.H;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final void I(long j16, BaseFinderFeed feed) {
        o.g(feed, "feed");
        clearAnimation();
        setSeekBarVisibility(0);
        b bVar = this.H;
        if (bVar != null) {
            bVar.b();
        }
        m0 m0Var = new m0(feed, this);
        this.H = m0Var;
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        t0Var.z(m0Var, j16, false);
    }

    public final void J(int i16, int i17) {
        getSumTimeTv().setText(j4.f304079a.l(i17));
    }

    public final void K(int i16) {
        getCurrentTimeTv().setText(j4.f304079a.l(i16));
    }

    @Override // xm2.n9
    public void b(float f16) {
    }

    @Override // xm2.n9
    public boolean d() {
        return true;
    }

    @Override // xm2.n9
    public void f(String source, boolean z16) {
        o.g(source, "source");
    }

    @Override // xm2.n9
    /* renamed from: getCurrentProgress */
    public int getF122923p1() {
        return getSeeker().getProgress();
    }

    @Override // xm2.n9
    public /* bridge */ /* synthetic */ int getDragStyle() {
        return 0;
    }

    public final FinderFullSeekBarLayout getFullSeekBarLayout() {
        return this.fullSeekBarLayout;
    }

    public final View getLoadingView() {
        Object value = this.loadingView.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public int getMaxProgress() {
        return getSeeker().getMax();
    }

    public final l getOnThumbChange() {
        return this.onThumbChange;
    }

    public final float getSeekMaxProgress() {
        return this.seekMaxProgress;
    }

    public final FinderSeekBar getSeeker() {
        Object value = this.seeker.getValue();
        o.f(value, "getValue(...)");
        return (FinderSeekBar) value;
    }

    @Override // xm2.n9
    public void h(float f16, long j16, long j17) {
    }

    @Override // xm2.n9
    /* renamed from: i */
    public boolean getIsSeekBarTrackingTouch() {
        return false;
    }

    @Override // xm2.n9
    public void k(int i16, int i17) {
    }

    @Override // xm2.n9
    public boolean l() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSeekerTimeLayout().setVisibility(8);
        getSeekerCurrentTitle().setVisibility(8);
        m2.j("FinderFeedNewSeekBarLayout", "detach", null);
    }

    @Override // xm2.n9
    public void onVideoEnded() {
    }

    @Override // xm2.n9
    public void p(boolean z16) {
    }

    @Override // xm2.n9
    public void r(FeedData feed) {
        o.g(feed, "feed");
    }

    @Override // xm2.n9
    public void s(float f16, int i16, int i17) {
    }

    public final void setFullSeekBarLayout(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.fullSeekBarLayout = finderFullSeekBarLayout;
    }

    public final void setInScaleModeCallback(a aVar) {
        this.isInScaleModeCallback = aVar;
    }

    public final void setOnThumbChange(l lVar) {
        this.onThumbChange = lVar;
    }

    @Override // xm2.n9
    public void setProgress(int i16) {
    }

    @Override // xm2.n9
    public void setSeekBarCallback(m9 callback) {
        o.g(callback, "callback");
    }

    public final void setSeekMaxProgress(float f16) {
        this.seekMaxProgress = f16;
    }

    @Override // xm2.n9
    /* renamed from: t */
    public boolean getIsSeekMode() {
        return false;
    }

    @Override // xm2.n9
    public void u() {
    }

    @Override // xm2.n9
    public void v(String reason) {
        o.g(reason, "reason");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedNewSeekBarLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.seeker = h.a(new g0(this));
        this.loadingView = h.a(new d0(this));
        this.seekMaxProgress = a3.f181960a.getResources().getInteger(R.integer.w);
        this.seekerTimeLayout = h.a(new i0(this));
        this.seekerCurrentTitle = h.a(new h0(this));
        this.currentTimeTv = h.a(new b0(this));
        this.sumTimeTv = h.a(new n0(this));
        this.L = -1;
        this.N = Float.MIN_VALUE;
    }
}
