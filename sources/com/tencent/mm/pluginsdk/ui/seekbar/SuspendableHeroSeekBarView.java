package com.tencent.mm.pluginsdk.ui.seekbar;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMImageButton;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.vj;
import eq4.b;
import eq4.d0;
import eq4.e0;
import eq4.g0;
import eq4.q0;
import eq4.r0;
import eq4.s0;
import eq4.t0;
import eq4.u0;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0016R#\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\f0\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0017\u001a\n \r*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView;", "Lcom/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView;", "", "getLayoutId", "", "visible", "Loh5/f0;", "setBarVisible", "visibility", "setBarVisibleExcludeProgress", "drag", "setEnableDrag", "Lcom/tencent/mm/ui/base/MMImageButton;", "kotlin.jvm.PlatformType", "H", "Loh5/g;", "getPlayMediaBtn", "()Lcom/tencent/mm/ui/base/MMImageButton;", "playMediaBtn", "Landroid/view/ViewGroup;", "I", "getControlProcessArea", "()Landroid/view/ViewGroup;", "controlProcessArea", "Leq4/s0;", "J", "Leq4/s0;", "getVideoPlayStatusListener", "()Leq4/s0;", "setVideoPlayStatusListener", "(Leq4/s0;)V", "videoPlayStatusListener", "Leq4/e0;", "K", "Leq4/e0;", "getUserOperateListener", "()Leq4/e0;", "setUserOperateListener", "(Leq4/e0;)V", "userOperateListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-playvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class SuspendableHeroSeekBarView extends HeroSeekBarView {
    public static final /* synthetic */ int T = 0;

    /* renamed from: H, reason: from kotlin metadata */
    public final g playMediaBtn;

    /* renamed from: I, reason: from kotlin metadata */
    public final g controlProcessArea;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public s0 videoPlayStatusListener;

    /* renamed from: K, reason: from kotlin metadata */
    public e0 userOperateListener;
    public volatile boolean L;
    public float M;
    public float N;
    public float P;
    public long Q;
    public final int R;
    public boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendableHeroSeekBarView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        o.g(context, "context");
        this.playMediaBtn = h.a(new u0(this));
        this.controlProcessArea = h.a(new t0(this));
        getPlayMediaBtn().setBackground(gk.e(context, R.raw.play_filled, a.d(context, R.color.aby)));
        getPlayMediaBtn().setOnClickListener(new q0(this));
        getHeroSeekBar().setOnSeekBarChangeListener(null);
        getHeroSeekBar().setEnabled(false);
        getControlProcessArea().setOnTouchListener(new r0(this));
        this.R = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private final ViewGroup getControlProcessArea() {
        return (ViewGroup) ((n) this.controlProcessArea).getValue();
    }

    private final MMImageButton getPlayMediaBtn() {
        return (MMImageButton) ((n) this.playMediaBtn).getValue();
    }

    @Override // com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView
    public void d() throws JSONException {
        super.d();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", "light");
        vj.f197778a.b(jSONObject.toString());
    }

    @Override // com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView
    public void e() {
        e0 e0Var = this.userOperateListener;
        if (e0Var != null) {
            b bVar = (b) e0Var;
            if (bVar.f223188a.isAccessibilityEnable) {
                return;
            }
            bVar.f223188a.a();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView
    public int getLayoutId() {
        return R.layout.ecp;
    }

    public final e0 getUserOperateListener() {
        return this.userOperateListener;
    }

    public final s0 getVideoPlayStatusListener() {
        return this.videoPlayStatusListener;
    }

    public final boolean k(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.N += motionEvent.getX() - this.P;
                    this.P = motionEvent.getX();
                    if (getUserTouching()) {
                        int max = (int) (getHeroSeekBar().getMax() * (this.N / getHeroSeekBar().getWidth()));
                        if (max != 0) {
                            int progress = getHeroSeekBar().getProgress() + max;
                            getHeroSeekBar().getMax();
                            getHeroSeekBar().getProgress();
                            getHeroSeekBar().setProgress(progress);
                            d0 heroSeekBarChangeListener = getHeroSeekBarChangeListener();
                            if (heroSeekBarChangeListener != null) {
                                heroSeekBarChangeListener.onProgressChanged(getHeroSeekBar(), progress, true);
                            }
                            setUserSeekProgress(progress);
                            setLastProgressMs(getMTotalTimeMs() * progress);
                            j(progress);
                            this.N = 0.0f;
                        }
                    } else if (System.currentTimeMillis() - this.Q >= 100 || Math.abs(motionEvent.getX() - this.M) > this.R) {
                        setUserTouching(true);
                        setJumpSeekAnimation(true);
                        int iH = a.h(getContext(), R.dimen.f36489c8);
                        getHeroSeekBar().setPadding(iH, 0, iH, 0);
                        setHeroProgressDrawable(R.drawable.f38894d42);
                        setBarVisibleExcludeProgress(4);
                        TextView indCurrentTimeTv = getIndCurrentTimeTv();
                        View view = (View) (indCurrentTimeTv != null ? indCurrentTimeTv.getParent() : null);
                        if (view != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = c.f279565a;
                            arrayList.add(0);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "onSeekBarStartTrackingTouch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "onSeekBarStartTrackingTouch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        getHeroSeekBar().setVisibility(0);
                        g0 visibleChangeListener = getVisibleChangeListener();
                        if (visibleChangeListener != null) {
                            visibleChangeListener.a(false);
                        }
                        getHeroSeekBar().setThumb(a.i(getContext(), R.drawable.agi));
                        d0 heroSeekBarChangeListener2 = getHeroSeekBarChangeListener();
                        if (heroSeekBarChangeListener2 != null) {
                            heroSeekBarChangeListener2.o3(getHeroSeekBar(), getUserSeekProgress());
                        }
                        e();
                    }
                }
            } else if (getUserTouching()) {
                setUserTouching(false);
                d0 heroSeekBarChangeListener3 = getHeroSeekBarChangeListener();
                if (heroSeekBarChangeListener3 != null) {
                    heroSeekBarChangeListener3.b0(getHeroSeekBar(), getUserSeekProgress());
                }
                int iH2 = a.h(getContext(), R.dimen.f36462bl);
                getHeroSeekBar().setPadding(iH2, 0, iH2, 0);
                setHeroProgressDrawable(R.drawable.f38893d41);
                getHeroSeekBar().setThumb(a.i(getContext(), R.drawable.agh));
                setBarVisibleExcludeProgress(0);
                TextView indCurrentTimeTv2 = getIndCurrentTimeTv();
                View view2 = (View) (indCurrentTimeTv2 != null ? indCurrentTimeTv2.getParent() : null);
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "onSeekBarStopTrackingTouch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "onSeekBarStopTrackingTouch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                g0 visibleChangeListener2 = getVisibleChangeListener();
                if (visibleChangeListener2 != null) {
                    visibleChangeListener2.a(true);
                }
                e();
                e();
            } else {
                this.M = 0.0f;
                this.N = 0.0f;
                this.P = 0.0f;
                this.Q = 0L;
            }
        } else {
            float x16 = motionEvent.getX();
            this.M = x16;
            this.P = x16;
            this.Q = System.currentTimeMillis();
        }
        return true;
    }

    public final void l(boolean z16) throws Resources.NotFoundException {
        if (this.L == z16) {
            return;
        }
        this.L = z16;
        if (!getUserTouching()) {
            Object tag = getPlayMediaBtn().getTag(R.id.f43411tz4);
            if ((!this.L || !o.b(tag, "playing")) && (this.L || !o.b(tag, "pause"))) {
                if (this.L) {
                    getPlayMediaBtn().setBackground(gk.e(getContext(), R.raw.pause_filled, a.d(getContext(), R.color.aby)));
                    getPlayMediaBtn().setTag(R.id.f43411tz4, "playing");
                    getPlayMediaBtn().setContentDescription(getContext().getString(R.string.f49175dr));
                } else {
                    getPlayMediaBtn().setBackground(gk.e(getContext(), R.raw.play_filled, a.d(getContext(), R.color.aby)));
                    MMImageButton playMediaBtn = getPlayMediaBtn();
                    if (playMediaBtn != null) {
                        playMediaBtn.setTag(R.id.f43411tz4, "pause");
                    }
                    getPlayMediaBtn().setContentDescription(getContext().getString(R.string.f49176dt));
                }
            }
        }
        s0 s0Var = this.videoPlayStatusListener;
        if (s0Var != null) {
            s0Var.a(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S) {
            return k(motionEvent);
        }
        return false;
    }

    public final void setBarVisible(boolean z16) {
        if (z16) {
            View showInfoLayout = getShowInfoLayout();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(showInfoLayout, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            showInfoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(showInfoLayout, "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View showInfoLayout2 = getShowInfoLayout();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(showInfoLayout2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            showInfoLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(showInfoLayout2, "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        g0 visibleChangeListener = getVisibleChangeListener();
        if (visibleChangeListener != null) {
            visibleChangeListener.a(z16);
        }
        e();
    }

    public final void setBarVisibleExcludeProgress(int i16) {
        getPlayMediaBtn().setVisibility(i16);
        View showInfoLayout = getShowInfoLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(showInfoLayout, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "setBarVisibleExcludeProgress", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        showInfoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(showInfoLayout, "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView", "setBarVisibleExcludeProgress", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView
    public void setEnableDrag(boolean z16) {
        this.S = z16;
    }

    public final void setUserOperateListener(e0 e0Var) {
        this.userOperateListener = e0Var;
    }

    public final void setVideoPlayStatusListener(s0 s0Var) {
        this.videoPlayStatusListener = s0Var;
    }
}
