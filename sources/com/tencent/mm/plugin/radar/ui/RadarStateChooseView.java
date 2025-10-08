package com.tencent.mm.plugin.radar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import ch3.o;
import com.tencent.mm.R;
import dh3.a0;
import dh3.y;
import kotlin.Metadata;
import oh5.g;
import oh5.h;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B!\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u0017\u0010\u001bR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarStateChooseView;", "Landroid/widget/RelativeLayout;", "Landroid/view/animation/Animation;", "d", "Loh5/g;", "getSlideOutAnim", "()Landroid/view/animation/Animation;", "slideOutAnim", "e", "getSlideInAnim", "slideInAnim", "Lch3/o;", "g", "Lch3/o;", "getMStatus", "()Lch3/o;", "setMStatus", "(Lch3/o;)V", "mStatus", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RadarStateChooseView extends RelativeLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f145790h = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g slideOutAnim;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g slideInAnim;

    /* renamed from: f, reason: collision with root package name */
    public boolean f145793f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public o mStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarStateChooseView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.slideOutAnim = h.a(new a0(this));
        this.slideInAnim = h.a(new y(this));
        this.f145793f = true;
        this.mStatus = o.f23862e;
    }

    private final Animation getSlideInAnim() {
        return (Animation) this.slideInAnim.getValue();
    }

    private final Animation getSlideOutAnim() {
        return (Animation) this.slideOutAnim.getValue();
    }

    public final void a() {
        int iOrdinal = this.mStatus.ordinal();
        if (iOrdinal == 0) {
            setBackgroundResource(R.raw.radar_select);
            setVisibility(0);
        } else if (iOrdinal != 1) {
            setVisibility(4);
        } else {
            setVisibility(4);
        }
    }

    public final void b(o status) {
        kotlin.jvm.internal.o.g(status, "status");
        if (this.mStatus != status) {
            this.mStatus = status;
            int iOrdinal = status.ordinal();
            if (iOrdinal == 0) {
                if (this.f145793f) {
                    a();
                    startAnimation(getSlideOutAnim());
                    return;
                }
                return;
            }
            if (iOrdinal == 1 && this.f145793f) {
                a();
                startAnimation(getSlideInAnim());
            }
        }
    }

    public final o getMStatus() {
        return this.mStatus;
    }

    public final void setMStatus(o oVar) {
        kotlin.jvm.internal.o.g(oVar, "<set-?>");
        this.mStatus = oVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarStateChooseView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.slideOutAnim = h.a(new a0(this));
        this.slideInAnim = h.a(new y(this));
        this.f145793f = true;
        this.mStatus = o.f23862e;
    }
}
