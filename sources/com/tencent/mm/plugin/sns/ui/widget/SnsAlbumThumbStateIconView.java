package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.gk;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/widget/SnsAlbumThumbStateIconView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/sns/ui/widget/c1", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SnsAlbumThumbStateIconView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f161000d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f161001e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f161002f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsAlbumThumbStateIconView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f161000d = "MicroMsg.SnsAlbumThumbStateIconView";
        LayoutInflater.from(getContext()).inflate(R.layout.ctx, (ViewGroup) this, true);
    }

    public final void a(c1 state) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("showIconFG2", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView");
        kotlin.jvm.internal.o.g(state, "state");
        c(state, getContext().getResources().getColor(R.color.FG_2), false);
        SnsMethodCalculate.markEndTimeMs("showIconFG2", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView");
    }

    public final void b(c1 state) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("showIconWhite", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView");
        kotlin.jvm.internal.o.g(state, "state");
        c(state, getContext().getResources().getColor(R.color.aaz), false);
        SnsMethodCalculate.markEndTimeMs("showIconWhite", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView");
    }

    public final void c(c1 c1Var, int i16, boolean z16) throws Resources.NotFoundException {
        Drawable drawableE;
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("showIconWithState", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView");
        if (this.f161001e == null) {
            this.f161001e = (FrameLayout) findViewById(R.id.h7l);
        }
        if (this.f161002f == null) {
            FrameLayout frameLayout2 = this.f161001e;
            this.f161002f = frameLayout2 != null ? (ImageView) frameLayout2.findViewById(R.id.h7k) : null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f161000d, "showIconWithState state: " + c1Var, null);
        int iOrdinal = c1Var.ordinal();
        if (iOrdinal == 0) {
            drawableE = gk.e(getContext(), R.raw.icons_filled_group_detail, i16);
        } else if (iOrdinal == 1) {
            drawableE = gk.e(getContext(), R.raw.icons_filled_lock, i16);
        } else {
            if (iOrdinal != 2) {
                oh5.j jVar = new oh5.j();
                SnsMethodCalculate.markEndTimeMs("showIconWithState", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView");
                throw jVar;
            }
            drawableE = is4.a.i(getContext(), R.drawable.bl8);
        }
        if (drawableE != null) {
            if (z16 && (frameLayout = this.f161001e) != null) {
                frameLayout.setBackground(is4.a.i(getContext(), R.drawable.b2t));
            }
            ImageView imageView = this.f161002f;
            if (imageView != null) {
                imageView.setImageDrawable(drawableE);
            }
            ImageView imageView2 = this.f161002f;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("showIconWithState", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnsAlbumThumbStateIconView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }
}
