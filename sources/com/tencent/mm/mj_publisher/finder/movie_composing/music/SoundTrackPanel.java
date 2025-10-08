package com.tencent.mm.mj_publisher.finder.movie_composing.music;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di5.l;
import fj3.f;
import fj3.u;
import gj3.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import je0.c;
import js0.m7;
import js0.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import oh5.g;
import oh5.h;
import po0.m0;
import po0.s0;
import po0.w0;
import po0.x0;
import po0.y0;
import zj0.k0;
import zj0.l0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001:\u0001$R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0010R0\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR0\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR0\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001a\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel;", "Landroid/widget/FrameLayout;", "", "e", "Loh5/g;", "getExpandHeight", "()F", "expandHeight", "Lfj3/u;", "f", "getMmDrawer", "()Lfj3/u;", "mmDrawer", "Landroid/widget/ViewFlipper;", "g", "getViewFlipper", "()Landroid/widget/ViewFlipper;", "viewFlipper", "Lkotlin/Function1;", "", "Loh5/f0;", "i", "Ldi5/l;", "getOnLyricVisibleChangedListener", "()Ldi5/l;", "setOnLyricVisibleChangedListener", "(Ldi5/l;)V", "onLyricVisibleChangedListener", "m", "getOnOSTVolumeChangedListener", "setOnOSTVolumeChangedListener", "onOSTVolumeChangedListener", "n", "getOnBgmVolumeChangedListener", "setOnBgmVolumeChangedListener", "onBgmVolumeChangedListener", "po0/m0", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SoundTrackPanel extends FrameLayout {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f65108s = 0;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f65109d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g expandHeight;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g mmDrawer;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g viewFlipper;

    /* renamed from: h, reason: collision with root package name */
    public boolean f65113h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public l onLyricVisibleChangedListener;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public l onOSTVolumeChangedListener;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public l onBgmVolumeChangedListener;

    /* renamed from: o, reason: collision with root package name */
    public MJTextSeekBar f65117o;

    /* renamed from: p, reason: collision with root package name */
    public MJTextSeekBar f65118p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f65119q;

    /* renamed from: r, reason: collision with root package name */
    public WeImageView f65120r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SoundTrackPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 12, null);
        o.g(context, "context");
    }

    public static final u a(SoundTrackPanel soundTrackPanel) {
        soundTrackPanel.getClass();
        s0 s0Var = new s0(soundTrackPanel);
        f fVar = new f();
        fVar.f229798a = soundTrackPanel.getExpandHeight();
        fVar.f229800c = new d(soundTrackPanel.getViewFlipper());
        fVar.a(s0Var);
        return fVar.b(soundTrackPanel);
    }

    public static final void b(SoundTrackPanel soundTrackPanel) {
        soundTrackPanel.getClass();
        ((o0) ((k0) n0.c(k0.class))).getClass();
        v vVar = (v) n0.c(v.class);
        Map mapDa = ((m7) ((l0) n0.c(l0.class))).da();
        mapDa.put("view_id", "mjpublisher_touch_bgm_adjust_volume");
        ((a) vVar).Qb("mjpublisher_touch_bgm_adjust_volume", null, mapDa, 6, false);
        soundTrackPanel.getViewFlipper().getDisplayedChild();
        m0[] m0VarArr = m0.f329159d;
        soundTrackPanel.getViewFlipper().setInAnimation(AnimationUtils.loadAnimation(soundTrackPanel.getContext(), R.anim.f34797g2));
        soundTrackPanel.getViewFlipper().setOutAnimation(AnimationUtils.loadAnimation(soundTrackPanel.getContext(), R.anim.f34796g1));
        soundTrackPanel.getViewFlipper().setDisplayedChild(1);
    }

    public static final void c(SoundTrackPanel soundTrackPanel) {
        soundTrackPanel.getViewFlipper().getDisplayedChild();
        m0[] m0VarArr = m0.f329159d;
        soundTrackPanel.getViewFlipper().setInAnimation(AnimationUtils.loadAnimation(soundTrackPanel.getContext(), R.anim.f34795g0));
        soundTrackPanel.getViewFlipper().setOutAnimation(AnimationUtils.loadAnimation(soundTrackPanel.getContext(), R.anim.f34798g3));
        soundTrackPanel.getViewFlipper().setDisplayedChild(0);
    }

    private final float getExpandHeight() {
        return ((Number) this.expandHeight.getValue()).floatValue();
    }

    private final u getMmDrawer() {
        return (u) this.mmDrawer.getValue();
    }

    private final ViewFlipper getViewFlipper() {
        return (ViewFlipper) this.viewFlipper.getValue();
    }

    public final boolean d() {
        if (getVisibility() != 0) {
            return false;
        }
        MMCustomDraggableLayout.a(getMmDrawer(), false, 1, null);
        return true;
    }

    public final void e() {
        if (this.f65113h) {
            TextView textView = this.f65119q;
            if (textView == null) {
                o.o("lyricTitle");
                throw null;
            }
            textView.setText(getContext().getText(R.string.nzb));
            WeImageView weImageView = this.f65120r;
            if (weImageView != null) {
                weImageView.setImageResource(R.drawable.d1n);
                return;
            } else {
                o.o("lyricIcon");
                throw null;
            }
        }
        TextView textView2 = this.f65119q;
        if (textView2 == null) {
            o.o("lyricTitle");
            throw null;
        }
        textView2.setText(getContext().getText(R.string.nza));
        WeImageView weImageView2 = this.f65120r;
        if (weImageView2 != null) {
            weImageView2.setImageResource(R.drawable.d1m);
        } else {
            o.o("lyricIcon");
            throw null;
        }
    }

    public final void f(float f16, float f17, boolean z16, boolean z17) throws Resources.NotFoundException {
        getViewFlipper().setInAnimation(null);
        getViewFlipper().setOutAnimation(null);
        ViewFlipper viewFlipper = getViewFlipper();
        m0[] m0VarArr = m0.f329159d;
        viewFlipper.setDisplayedChild(0);
        setVisibility(0);
        u mmDrawer = getMmDrawer();
        mmDrawer.l(-mmDrawer.edgeAttached, false);
        MJTextSeekBar mJTextSeekBar = this.f65118p;
        if (mJTextSeekBar == null) {
            o.o("ostVolumeSeekBar");
            throw null;
        }
        float f18 = 100;
        mJTextSeekBar.setValue(f16 * f18);
        MJTextSeekBar mJTextSeekBar2 = this.f65117o;
        if (mJTextSeekBar2 == null) {
            o.o("bgmVolumeSeekBar");
            throw null;
        }
        mJTextSeekBar2.setValue(f17 * f18);
        this.f65113h = z16;
        e();
        View viewFindViewById = getViewFlipper().findViewById(R.id.txu);
        int i16 = z17 ? 4 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel", "initViewState", "(FFZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel", "initViewState", "(FFZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final l getOnBgmVolumeChangedListener() {
        return this.onBgmVolumeChangedListener;
    }

    public final l getOnLyricVisibleChangedListener() {
        return this.onLyricVisibleChangedListener;
    }

    public final l getOnOSTVolumeChangedListener() {
        return this.onOSTVolumeChangedListener;
    }

    public final void setOnBgmVolumeChangedListener(l lVar) {
        this.onBgmVolumeChangedListener = lVar;
    }

    public final void setOnLyricVisibleChangedListener(l lVar) {
        this.onLyricVisibleChangedListener = lVar;
    }

    public final void setOnOSTVolumeChangedListener(l lVar) {
        this.onOSTVolumeChangedListener = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SoundTrackPanel(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, false, 8, null);
        o.g(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SoundTrackPanel(Context context, AttributeSet attributeSet, int i16, boolean z16, int i17, i iVar) {
        attributeSet = (i17 & 2) != 0 ? null : attributeSet;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        z16 = (i17 & 8) != 0 ? false : z16;
        o.g(context, "context");
        super(context, attributeSet, i16);
        this.f65109d = z16;
        oh5.i iVar2 = oh5.i.f319905f;
        this.expandHeight = h.b(iVar2, new w0(context));
        this.mmDrawer = h.b(iVar2, new x0(this));
        this.viewFlipper = h.b(iVar2, new y0(this));
        setOnClickListener(new po0.l0(this));
    }
}
