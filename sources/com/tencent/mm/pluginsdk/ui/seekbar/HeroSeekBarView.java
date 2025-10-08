package com.tencent.mm.pluginsdk.ui.seekbar;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ImagesContract;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import de5.c;
import eq4.a0;
import eq4.b0;
import eq4.d0;
import eq4.f0;
import eq4.g0;
import eq4.h0;
import eq4.i0;
import eq4.j0;
import eq4.k0;
import eq4.l0;
import eq4.m0;
import eq4.o0;
import eq4.p0;
import fi5.d;
import ie0.a;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.g;
import oh5.h;
import oh5.n;
import org.chromium.base.BaseSwitches;
import ph5.c0;
import rd5.t0;
import rd5.u0;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0006W\u0096\u0001go_B!\u0012\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001\u0012\f\b\u0002\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001\u00a2\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0004J\b\u0010\u0010\u001a\u00020\u000fH\u0016R#\u0010\u0017\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u001c\u001a\n \u0012*\u0004\u0018\u00010\u00180\u00188DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u001f\u001a\n \u0012*\u0004\u0018\u00010\u00180\u00188DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u001bR#\u0010\"\u001a\n \u0012*\u0004\u0018\u00010\u00180\u00188DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u001bR#\u0010'\u001a\n \u0012*\u0004\u0018\u00010#0#8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010&R$\u0010-\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010,R$\u00101\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010,R\"\u00108\u001a\u00020\n8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010?\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010F\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010J\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bG\u0010:\u001a\u0004\bH\u0010<\"\u0004\bI\u0010>R\"\u0010N\u001a\u00020\n8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bK\u00103\u001a\u0004\bL\u00105\"\u0004\bM\u00107R\"\u0010R\u001a\u00020\n8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bO\u00103\u001a\u0004\bP\u00105\"\u0004\bQ\u00107R\"\u0010V\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bS\u0010A\u001a\u0004\bT\u0010C\"\u0004\bU\u0010ER$\u0010^\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010f\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010n\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010v\u001a\u0004\u0018\u00010o8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR(\u0010~\u001a\b\u0012\u0002\b\u0003\u0018\u00010w8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u001f\u0010\u0084\u0001\u001a\u00020\u007f8\u0004X\u0084\u0004\u00a2\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R&\u0010\u0086\u0001\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0015\n\u0005\b\u0085\u0001\u0010A\u001a\u0005\b\u0086\u0001\u0010C\"\u0005\b\u0087\u0001\u0010ER*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001\u00a8\u0006\u0097\u0001"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView;", "Landroid/widget/LinearLayout;", "", "getLayoutId", "", "visible", "Loh5/f0;", "setInitVisible", "drag", "setEnableDrag", "", "timeMs", "setTotalTimeMs", "resId", "setHeroProgressDrawable", "", "getContentDescription", "Landroid/view/View;", "kotlin.jvm.PlatformType", "d", "Loh5/g;", "getShowInfoLayout", "()Landroid/view/View;", "showInfoLayout", "Landroid/widget/TextView;", "e", "getCurrentTimeTxt", "()Landroid/widget/TextView;", "currentTimeTxt", "f", "getTotalTimeText", "totalTimeText", "g", "getPlayRate", "playRate", "Landroid/widget/SeekBar;", "h", "getHeroSeekBar", "()Landroid/widget/SeekBar;", "heroSeekBar", "i", "Landroid/widget/TextView;", "getIndCurrentTimeTv", "setIndCurrentTimeTv", "(Landroid/widget/TextView;)V", "indCurrentTimeTv", "m", "getIndTotalTimeTv", "setIndTotalTimeTv", "indTotalTimeTv", "n", "J", "getMTotalTimeMs", "()J", "setMTotalTimeMs", "(J)V", "mTotalTimeMs", "o", "I", "getUserSeekProgress", "()I", "setUserSeekProgress", "(I)V", "userSeekProgress", "p", "Z", "getJumpSeekAnimation", "()Z", "setJumpSeekAnimation", "(Z)V", "jumpSeekAnimation", "q", "getLocal", "setLocal", ImagesContract.LOCAL, "r", "getLastUpdateTimeStamp", "setLastUpdateTimeStamp", "lastUpdateTimeStamp", "s", "getLastProgressMs", "setLastProgressMs", "lastProgressMs", "t", "getUserTouching", "setUserTouching", "userTouching", "Leq4/d0;", "u", "Leq4/d0;", "getHeroSeekBarChangeListener", "()Leq4/d0;", "setHeroSeekBarChangeListener", "(Leq4/d0;)V", "heroSeekBarChangeListener", "Leq4/h0;", BaseSwitches.V, "Leq4/h0;", "getVideoPlayDurationProvider", "()Leq4/h0;", "setVideoPlayDurationProvider", "(Leq4/h0;)V", "videoPlayDurationProvider", "Leq4/f0;", "w", "Leq4/f0;", "getVideoSpeedChangeListener", "()Leq4/f0;", "setVideoSpeedChangeListener", "(Leq4/f0;)V", "videoSpeedChangeListener", "Leq4/g0;", "x", "Leq4/g0;", "getVisibleChangeListener", "()Leq4/g0;", "setVisibleChangeListener", "(Leq4/g0;)V", "visibleChangeListener", "Lde5/c;", "y", "Lde5/c;", "getHideTask", "()Lde5/c;", "setHideTask", "(Lde5/c;)V", "hideTask", "Lkotlinx/coroutines/x0;", "z", "Lkotlinx/coroutines/x0;", "getScope", "()Lkotlinx/coroutines/x0;", "scope", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isSeekBarActive", "setSeekBarActive", "", "B", "F", "getCurrentSpeed", "()F", "setCurrentSpeed", "(F)V", "currentSpeed", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "eq4/e0", "plugin-playvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class HeroSeekBarView extends LinearLayout {
    public static final List G = c0.i(Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(2.0f));

    /* renamed from: A */
    public boolean isSeekBarActive;

    /* renamed from: B, reason: from kotlin metadata */
    public float currentSpeed;
    public boolean C;
    public float D;
    public boolean E;
    public final int F;

    /* renamed from: d, reason: from kotlin metadata */
    public final g showInfoLayout;

    /* renamed from: e, reason: from kotlin metadata */
    public final g currentTimeTxt;

    /* renamed from: f, reason: from kotlin metadata */
    public final g totalTimeText;

    /* renamed from: g, reason: from kotlin metadata */
    public final g playRate;

    /* renamed from: h, reason: from kotlin metadata */
    public final g heroSeekBar;

    /* renamed from: i, reason: from kotlin metadata */
    public TextView indCurrentTimeTv;

    /* renamed from: m, reason: from kotlin metadata */
    public TextView indTotalTimeTv;

    /* renamed from: n, reason: from kotlin metadata */
    public long mTotalTimeMs;

    /* renamed from: o, reason: from kotlin metadata */
    public int userSeekProgress;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean jumpSeekAnimation;

    /* renamed from: q, reason: from kotlin metadata */
    public int com.google.android.gms.common.internal.ImagesContract.LOCAL java.lang.String;

    /* renamed from: r, reason: from kotlin metadata */
    public long lastUpdateTimeStamp;

    /* renamed from: s, reason: from kotlin metadata */
    public long lastProgressMs;

    /* renamed from: t, reason: from kotlin metadata */
    public volatile boolean userTouching;

    /* renamed from: u, reason: from kotlin metadata */
    public d0 heroSeekBarChangeListener;

    /* renamed from: v */
    public h0 videoPlayDurationProvider;

    /* renamed from: w, reason: from kotlin metadata */
    public f0 videoSpeedChangeListener;

    /* renamed from: x, reason: from kotlin metadata */
    public g0 visibleChangeListener;

    /* renamed from: y, reason: from kotlin metadata */
    public c hideTask;

    /* renamed from: z, reason: from kotlin metadata */
    public final x0 scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeroSeekBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.showInfoLayout = h.a(new o0(this));
        this.currentTimeTxt = h.a(new i0(this));
        this.totalTimeText = h.a(new p0(this));
        this.playRate = h.a(new l0(this));
        this.heroSeekBar = h.a(new j0(this));
        this.userSeekProgress = -1;
        this.scope = y0.b();
        this.currentSpeed = 1.0f;
        LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true);
        setClipChildren(false);
        setClipToPadding(false);
        setOnClickListener(a0.f223187d);
        getHeroSeekBar().setMax(2500);
        getHeroSeekBar().setOnSeekBarChangeListener(new b0(this, context));
        getPlayRate().setOnClickListener(new eq4.c0(this));
        this.F = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public static final void a(HeroSeekBarView heroSeekBarView, long j16) {
        if (heroSeekBarView.mTotalTimeMs == 0 || heroSeekBarView.userTouching) {
            return;
        }
        long j17 = heroSeekBarView.lastProgressMs;
        if (j16 > j17 || Math.abs(j16 - j17) >= 5000) {
            if (j16 == heroSeekBarView.lastProgressMs) {
                j16 += System.currentTimeMillis() - heroSeekBarView.lastUpdateTimeStamp;
            }
            heroSeekBarView.lastUpdateTimeStamp = System.currentTimeMillis();
            heroSeekBarView.lastProgressMs = j16;
            int i16 = (int) ((j16 * 2500) / heroSeekBarView.mTotalTimeMs);
            if (heroSeekBarView.getVisibility() != 0) {
                return;
            }
            heroSeekBarView.j(i16);
            if (heroSeekBarView.userTouching) {
                return;
            }
            heroSeekBarView.i(i16, false);
        }
    }

    public static /* synthetic */ void h(HeroSeekBarView heroSeekBarView, float f16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPlayRatio");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        heroSeekBarView.g(f16, z16);
    }

    public final String b(long j16, boolean z16) {
        SimpleDateFormat simpleDateFormat;
        if (z16) {
            j16 = d.c((j16 * 1.0d) / 1000) * 1000;
            simpleDateFormat = new SimpleDateFormat("mm:ss", Locale.getDefault());
        } else {
            simpleDateFormat = new SimpleDateFormat("mm:ss.SSS", Locale.getDefault());
        }
        String str = simpleDateFormat.format(new Date(j16));
        o.f(str, "format(...)");
        return str;
    }

    public final long c(int i16) {
        return (i16 * this.mTotalTimeMs) / 2500;
    }

    public void d() {
        List list = G;
        int size = list.size();
        if (size <= 0) {
            m2.j("MicroMsg.HeroSeekBarView", "on speedRatioTextView click, speed range is empty", null);
            return;
        }
        float fFloatValue = ((Number) list.get((list.indexOf(Float.valueOf(this.currentSpeed)) + 1) % size)).floatValue();
        this.currentSpeed = fFloatValue;
        g(fFloatValue, false);
        f0 f0Var = this.videoSpeedChangeListener;
        if (f0Var != null) {
            f0Var.a(this.currentSpeed);
        }
        e();
    }

    public void e() {
        Object systemService = getContext().getSystemService("accessibility");
        o.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            m2.j("MicroMsg.HeroSeekBarView", "ignore post hide task", null);
            return;
        }
        c cVar = this.hideTask;
        if (cVar != null) {
            cVar.cancel(false);
        }
        u0 u0Var = t0.f344539d;
        k0 k0Var = new k0(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.hideTask = t0Var.z(k0Var, 3000L, false);
    }

    public final void f() {
        this.isSeekBarActive = true;
        l.d(this.scope, null, null, new m0(this, null), 3, null);
    }

    public final void g(float f16, boolean z16) {
        List list = G;
        int size = list.size();
        if (size <= 0) {
            return;
        }
        this.currentSpeed = f16;
        int iIndexOf = list.indexOf(Float.valueOf(f16));
        if (z16 && (iIndexOf == -1 || iIndexOf % size == 0)) {
            getPlayRate().setText(getContext().getString(R.string.mue));
        } else {
            getPlayRate().setText(getContext().getString(R.string.muf, String.valueOf(this.currentSpeed)));
        }
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        String string = getContext().getString(R.string.nzd, String.valueOf((getHeroSeekBar().getProgress() * 100) / 2500), getCurrentTimeTxt().getText(), getTotalTimeText().getText());
        o.f(string, "getString(...)");
        return string;
    }

    public final float getCurrentSpeed() {
        return this.currentSpeed;
    }

    public final TextView getCurrentTimeTxt() {
        return (TextView) ((n) this.currentTimeTxt).getValue();
    }

    public final SeekBar getHeroSeekBar() {
        return (SeekBar) ((n) this.heroSeekBar).getValue();
    }

    public final d0 getHeroSeekBarChangeListener() {
        return this.heroSeekBarChangeListener;
    }

    public final c getHideTask() {
        return this.hideTask;
    }

    public final TextView getIndCurrentTimeTv() {
        return this.indCurrentTimeTv;
    }

    public final TextView getIndTotalTimeTv() {
        return this.indTotalTimeTv;
    }

    public final boolean getJumpSeekAnimation() {
        return this.jumpSeekAnimation;
    }

    public final long getLastProgressMs() {
        return this.lastProgressMs;
    }

    public final long getLastUpdateTimeStamp() {
        return this.lastUpdateTimeStamp;
    }

    public int getLayoutId() {
        return R.layout.bje;
    }

    /* renamed from: getLocal, reason: from getter */
    public final int getCom.google.android.gms.common.internal.ImagesContract.LOCAL java.lang.String() {
        return this.com.google.android.gms.common.internal.ImagesContract.LOCAL java.lang.String;
    }

    public final long getMTotalTimeMs() {
        return this.mTotalTimeMs;
    }

    public final TextView getPlayRate() {
        return (TextView) ((n) this.playRate).getValue();
    }

    public final x0 getScope() {
        return this.scope;
    }

    public final View getShowInfoLayout() {
        return (View) ((n) this.showInfoLayout).getValue();
    }

    public final TextView getTotalTimeText() {
        return (TextView) ((n) this.totalTimeText).getValue();
    }

    public final int getUserSeekProgress() {
        return this.userSeekProgress;
    }

    public final boolean getUserTouching() {
        return this.userTouching;
    }

    public final h0 getVideoPlayDurationProvider() {
        return this.videoPlayDurationProvider;
    }

    public final f0 getVideoSpeedChangeListener() {
        return this.videoSpeedChangeListener;
    }

    public final g0 getVisibleChangeListener() {
        return this.visibleChangeListener;
    }

    public final void i(int i16, boolean z16) {
        this.com.google.android.gms.common.internal.ImagesContract.LOCAL java.lang.String = i16;
        if (Math.abs(i16 - getHeroSeekBar().getProgress()) > 10) {
            this.jumpSeekAnimation = true;
        }
        getHeroSeekBar().setProgress(i16, !this.jumpSeekAnimation && z16);
        this.jumpSeekAnimation = false;
    }

    public final void j(int i16) {
        String strB = b((this.mTotalTimeMs * i16) / 2500, true);
        getCurrentTimeTxt().setText(strB);
        TextView textView = this.indCurrentTimeTv;
        if (textView == null) {
            return;
        }
        textView.setText(strB);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            this.D = motionEvent.getX();
            this.E = getHeroSeekBar().getVisibility() == 0;
        } else if (motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.D) > this.F) {
                getHeroSeekBar().setVisibility(0);
                getHeroSeekBar().dispatchTouchEvent(motionEvent);
                this.C = true;
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.C) {
                getHeroSeekBar().dispatchTouchEvent(motionEvent);
            } else if (this.E) {
                View showInfoLayout = getShowInfoLayout();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                a.d(showInfoLayout, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                showInfoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(showInfoLayout, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                getHeroSeekBar().setVisibility(4);
                g0 g0Var = this.visibleChangeListener;
                if (g0Var != null) {
                    g0Var.a(false);
                }
            } else {
                View showInfoLayout2 = getShowInfoLayout();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(showInfoLayout2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                showInfoLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(showInfoLayout2, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                getHeroSeekBar().setVisibility(0);
                g0 g0Var2 = this.visibleChangeListener;
                if (g0Var2 != null) {
                    g0Var2.a(true);
                }
                e();
            }
            this.D = 0.0f;
            this.C = false;
            this.E = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i16, Bundle bundle) {
        if (i16 == 4096 || i16 == 8192) {
            super.sendAccessibilityEvent(4);
        }
        return super.performAccessibilityAction(i16, bundle);
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEvent(int i16) {
        if (i16 != 4) {
            super.sendAccessibilityEvent(i16);
        }
    }

    public final void setCurrentSpeed(float f16) {
        this.currentSpeed = f16;
    }

    public void setEnableDrag(boolean z16) {
        m2.j("MicroMsg.HeroSeekBarView", "setEnableDrag " + z16, null);
        getHeroSeekBar().setEnabled(z16);
    }

    public final void setHeroProgressDrawable(int i16) {
        Drawable drawable = getResources().getDrawable(i16);
        Rect bounds = getHeroSeekBar().getProgressDrawable().getBounds();
        o.f(bounds, "getBounds(...)");
        getHeroSeekBar().setProgressDrawable(drawable);
        getHeroSeekBar().getProgressDrawable().setBounds(bounds);
    }

    public final void setHeroSeekBarChangeListener(d0 d0Var) {
        this.heroSeekBarChangeListener = d0Var;
    }

    public final void setHideTask(c cVar) {
        this.hideTask = cVar;
    }

    public final void setIndCurrentTimeTv(TextView textView) {
        this.indCurrentTimeTv = textView;
    }

    public final void setIndTotalTimeTv(TextView textView) {
        this.indTotalTimeTv = textView;
    }

    public final void setInitVisible(boolean z16) {
        if (z16) {
            View showInfoLayout = getShowInfoLayout();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(showInfoLayout, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "setInitVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            showInfoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(showInfoLayout, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "setInitVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getHeroSeekBar().setVisibility(0);
            g0 g0Var = this.visibleChangeListener;
            if (g0Var != null) {
                g0Var.a(false);
            }
            e();
            return;
        }
        View showInfoLayout2 = getShowInfoLayout();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        a.d(showInfoLayout2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "setInitVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        showInfoLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(showInfoLayout2, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView", "setInitVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getHeroSeekBar().setVisibility(4);
        g0 g0Var2 = this.visibleChangeListener;
        if (g0Var2 != null) {
            g0Var2.a(false);
        }
    }

    public final void setJumpSeekAnimation(boolean z16) {
        this.jumpSeekAnimation = z16;
    }

    public final void setLastProgressMs(long j16) {
        this.lastProgressMs = j16;
    }

    public final void setLastUpdateTimeStamp(long j16) {
        this.lastUpdateTimeStamp = j16;
    }

    public final void setLocal(int i16) {
        this.com.google.android.gms.common.internal.ImagesContract.LOCAL java.lang.String = i16;
    }

    public final void setMTotalTimeMs(long j16) {
        this.mTotalTimeMs = j16;
    }

    public final void setSeekBarActive(boolean z16) {
        this.isSeekBarActive = z16;
    }

    public final void setTotalTimeMs(long j16) {
        m2.j("MicroMsg.HeroSeekBarView", "setTotalTimeMs " + j16, null);
        this.mTotalTimeMs = j16;
        getTotalTimeText().setText(b(j16, true));
        TextView textView = this.indTotalTimeTv;
        if (textView == null) {
            return;
        }
        textView.setText(b(j16, true));
    }

    public final void setUserSeekProgress(int i16) {
        this.userSeekProgress = i16;
    }

    public final void setUserTouching(boolean z16) {
        this.userTouching = z16;
    }

    public final void setVideoPlayDurationProvider(h0 h0Var) {
        this.videoPlayDurationProvider = h0Var;
    }

    public final void setVideoSpeedChangeListener(f0 f0Var) {
        this.videoSpeedChangeListener = f0Var;
    }

    public final void setVisibleChangeListener(g0 g0Var) {
        this.visibleChangeListener = g0Var;
    }
}
