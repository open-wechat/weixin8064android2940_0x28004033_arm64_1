package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\b+\u0010,B#\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0006\u0010.\u001a\u00020-\u00a2\u0006\u0004\b+\u0010/R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\r\u001a\u00020\b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\u0006R\u001b\u0010\u001d\u001a\u00020\u00138FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\u0016R\u001b\u0010 \u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001f\u0010\u0006R\u001b\u0010#\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\u0006R\u001b\u0010&\u001a\u00020\u00138FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b%\u0010\u0016\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/HorizontalVideoSeekBarLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/View;", "d", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "contentView", "Lcom/tencent/mm/plugin/finder/video/FinderHorizontalLongVideoPlayerSeekBar;", "e", "Loh5/g;", "getLongVideoSeekBar", "()Lcom/tencent/mm/plugin/finder/video/FinderHorizontalLongVideoPlayerSeekBar;", "longVideoSeekBar", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "f", "getSpeedCtrlBtn", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "speedCtrlBtn", "Landroid/widget/TextView;", "g", "getSpeedCtrlTv", "()Landroid/widget/TextView;", "speedCtrlTv", "h", "getMemberWaterMark", "memberWaterMark", "i", "getDescTv", "descTv", "m", "getBulletBtnLayout", "bulletBtnLayout", "n", "getSubtitleBtnLayout", "subtitleBtnLayout", "o", "getLastTimeTv", "lastTimeTv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class HorizontalVideoSeekBarLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final View contentView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g longVideoSeekBar;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g speedCtrlBtn;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final oh5.g speedCtrlTv;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g memberWaterMark;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g descTv;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final oh5.g bulletBtnLayout;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final oh5.g subtitleBtnLayout;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final oh5.g lastTimeTv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoSeekBarLayout(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.b2k, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        this.longVideoSeekBar = oh5.h.a(new co(this));
        this.speedCtrlBtn = oh5.h.a(new eo(this));
        this.speedCtrlTv = oh5.h.a(new fo(this));
        this.memberWaterMark = oh5.h.a(new Cdo(this));
        this.descTv = oh5.h.a(new ao(this));
        this.bulletBtnLayout = oh5.h.a(new zn(this));
        this.subtitleBtnLayout = oh5.h.a(new go(this));
        this.lastTimeTv = oh5.h.a(new bo(this));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        addView(viewInflate, layoutParams);
    }

    public final View getBulletBtnLayout() {
        Object value = this.bulletBtnLayout.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final TextView getDescTv() {
        Object value = this.descTv.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView getLastTimeTv() {
        Object value = this.lastTimeTv.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final FinderHorizontalLongVideoPlayerSeekBar getLongVideoSeekBar() {
        Object value = this.longVideoSeekBar.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FinderHorizontalLongVideoPlayerSeekBar) value;
    }

    public final View getMemberWaterMark() {
        Object value = this.memberWaterMark.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final WeImageView getSpeedCtrlBtn() {
        Object value = this.speedCtrlBtn.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final TextView getSpeedCtrlTv() {
        Object value = this.speedCtrlTv.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final View getSubtitleBtnLayout() {
        Object value = this.subtitleBtnLayout.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoSeekBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.b2k, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        this.longVideoSeekBar = oh5.h.a(new co(this));
        this.speedCtrlBtn = oh5.h.a(new eo(this));
        this.speedCtrlTv = oh5.h.a(new fo(this));
        this.memberWaterMark = oh5.h.a(new Cdo(this));
        this.descTv = oh5.h.a(new ao(this));
        this.bulletBtnLayout = oh5.h.a(new zn(this));
        this.subtitleBtnLayout = oh5.h.a(new go(this));
        this.lastTimeTv = oh5.h.a(new bo(this));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        addView(viewInflate, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoSeekBarLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.b2k, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        this.longVideoSeekBar = oh5.h.a(new co(this));
        this.speedCtrlBtn = oh5.h.a(new eo(this));
        this.speedCtrlTv = oh5.h.a(new fo(this));
        this.memberWaterMark = oh5.h.a(new Cdo(this));
        this.descTv = oh5.h.a(new ao(this));
        this.bulletBtnLayout = oh5.h.a(new zn(this));
        this.subtitleBtnLayout = oh5.h.a(new go(this));
        this.lastTimeTv = oh5.h.a(new bo(this));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        addView(viewInflate, layoutParams);
    }
}
