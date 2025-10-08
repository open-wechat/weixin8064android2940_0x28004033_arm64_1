package com.tencent.mm.mj_publisher.finder.movie_composing.music;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import com.tencent.mm.ui.ad;
import di5.a;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;
import po0.d0;
import po0.e0;
import po0.f0;
import po0.g0;
import po0.h0;
import po0.i0;
import po0.j0;
import po0.k0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\b+\u0010,R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R0\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R#\u0010\u001e\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010#\u001a\n \u0019*\u0004\u0018\u00010\u001f0\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R#\u0010&\u001a\n \u0019*\u0004\u0018\u00010\u001f0\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\"\u00a8\u0006-"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/music/MusicPickerVolumePanel;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "d", "Ldi5/a;", "getWillDismissListener", "()Ldi5/a;", "setWillDismissListener", "(Ldi5/a;)V", "willDismissListener", "Lkotlin/Function1;", "", "e", "Ldi5/l;", "getOnOSTVolumeChangedListener", "()Ldi5/l;", "setOnOSTVolumeChangedListener", "(Ldi5/l;)V", "onOSTVolumeChangedListener", "f", "getOnMusicVolumeChangedListener", "setOnMusicVolumeChangedListener", "onMusicVolumeChangedListener", "Landroid/view/View;", "kotlin.jvm.PlatformType", "g", "Loh5/g;", "getBackBtn", "()Landroid/view/View;", "backBtn", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJTextSeekBar;", "h", "getOstVolumeSeekBar", "()Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJTextSeekBar;", "ostVolumeSeekBar", "i", "getMusicVolumeSeekBar", "musicVolumeSeekBar", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MusicPickerVolumePanel extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a willDismissListener;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public l onOSTVolumeChangedListener;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public l onMusicVolumeChangedListener;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g backBtn;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g ostVolumeSeekBar;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g musicVolumeSeekBar;

    /* renamed from: m, reason: collision with root package name */
    public boolean f65107m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPickerVolumePanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        i iVar = i.f319905f;
        this.backBtn = h.b(iVar, new h0(this));
        this.ostVolumeSeekBar = h.b(iVar, new k0(this));
        this.musicVolumeSeekBar = h.b(iVar, new j0(this));
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setOnClickListener(new d0(this));
        addView(view);
        ad.b(context).inflate(R.layout.dfo, (ViewGroup) this, true);
        getBackBtn().setOnClickListener(new e0(this));
        getOstVolumeSeekBar().setOnSeekBarChangeListener(new f0(this));
        getMusicVolumeSeekBar().setOnSeekBarChangeListener(new g0(this));
    }

    private final View getBackBtn() {
        return (View) this.backBtn.getValue();
    }

    private final MJTextSeekBar getMusicVolumeSeekBar() {
        return (MJTextSeekBar) this.musicVolumeSeekBar.getValue();
    }

    private final MJTextSeekBar getOstVolumeSeekBar() {
        return (MJTextSeekBar) this.ostVolumeSeekBar.getValue();
    }

    public final void a() {
        if (this.f65107m) {
            return;
        }
        this.f65107m = true;
        a aVar = this.willDismissListener;
        if (aVar != null) {
            aVar.invoke();
        }
        setEnabled(false);
        animate().cancel();
        animate().translationY(is4.a.h(getContext(), R.dimen.agj)).setDuration(200L).withEndAction(new i0(this)).start();
    }

    public final l getOnMusicVolumeChangedListener() {
        return this.onMusicVolumeChangedListener;
    }

    public final l getOnOSTVolumeChangedListener() {
        return this.onOSTVolumeChangedListener;
    }

    public final a getWillDismissListener() {
        return this.willDismissListener;
    }

    public final void setOnMusicVolumeChangedListener(l lVar) {
        this.onMusicVolumeChangedListener = lVar;
    }

    public final void setOnOSTVolumeChangedListener(l lVar) {
        this.onOSTVolumeChangedListener = lVar;
    }

    public final void setWillDismissListener(a aVar) {
        this.willDismissListener = aVar;
    }
}
