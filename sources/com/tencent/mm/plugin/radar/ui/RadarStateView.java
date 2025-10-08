package com.tencent.mm.plugin.radar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import ch3.e;
import com.tencent.mm.R;
import dh3.c0;
import dh3.e0;
import dh3.f0;
import is4.a;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B!\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u0017\u0010\u001bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarStateView;", "Landroid/widget/RelativeLayout;", "Lch3/e;", "d", "Lch3/e;", "getState", "()Lch3/e;", "setState", "(Lch3/e;)V", "state", "Landroid/view/animation/Animation;", "g", "Loh5/g;", "getSlideOutAnim", "()Landroid/view/animation/Animation;", "slideOutAnim", "h", "getSlideInAnim", "slideInAnim", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RadarStateView extends RelativeLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f145795m = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public e state;

    /* renamed from: e, reason: collision with root package name */
    public boolean f145797e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f145798f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g slideOutAnim;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g slideInAnim;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f145801i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarStateView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.state = e.f23822d;
        this.f145797e = true;
        this.f145798f = new f0(this);
        this.slideOutAnim = h.a(new e0(this));
        this.slideInAnim = h.a(new c0(this));
    }

    private final Animation getSlideInAnim() {
        Object value = this.slideInAnim.getValue();
        o.f(value, "getValue(...)");
        return (Animation) value;
    }

    private final Animation getSlideOutAnim() {
        Object value = this.slideOutAnim.getValue();
        o.f(value, "getValue(...)");
        return (Animation) value;
    }

    public final void a() {
        if (this.f145801i == null) {
            this.f145801i = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.setMargins(0, 0, a.b(getContext(), 5), a.b(getContext(), 2));
            ImageView imageView = this.f145801i;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            addView(this.f145801i);
        }
    }

    public final void b() {
        if (this.f145797e) {
            a();
            d();
            startAnimation(getSlideInAnim());
        }
    }

    public final void c() {
        if (this.f145797e) {
            a();
            d();
            startAnimation(getSlideOutAnim());
        }
    }

    public final void d() {
        Objects.toString(this.state);
        if (!this.f145797e) {
            setVisibility(8);
            return;
        }
        int iOrdinal = this.state.ordinal();
        if (iOrdinal == 0) {
            setVisibility(8);
            return;
        }
        if (iOrdinal == 1) {
            setBackgroundResource(R.raw.radar_search_blue_bg);
            ImageView imageView = this.f145801i;
            o.d(imageView);
            imageView.setImageResource(R.raw.radar_search_waiting);
            setVisibility(0);
            return;
        }
        if (iOrdinal == 2) {
            setBackgroundResource(R.raw.radar_search_green_bg);
            ImageView imageView2 = this.f145801i;
            o.d(imageView2);
            imageView2.setImageResource(R.raw.radar_search_ok);
            setVisibility(0);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        setBackgroundResource(R.raw.radar_search_green_bg);
        ImageView imageView3 = this.f145801i;
        o.d(imageView3);
        imageView3.setImageResource(R.raw.radar_search_hi);
        setVisibility(0);
    }

    public final e getState() {
        return this.state;
    }

    public final void setState(e eVar) {
        o.g(eVar, "<set-?>");
        this.state = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarStateView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.state = e.f23822d;
        this.f145797e = true;
        this.f145798f = new f0(this);
        this.slideOutAnim = h.a(new e0(this));
        this.slideInAnim = h.a(new c0(this));
    }
}
