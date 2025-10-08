package com.tencent.mm.view;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aB'\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001cJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/view/VoiceAnimImageView;", "Landroid/widget/RelativeLayout;", "", "iconColor", "Loh5/f0;", "setIconColor", "", "d", "J", "getDuration", "()J", "setDuration", "(J)V", "duration", "", "e", "Z", "isPlaying", "()Z", "setPlaying", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class VoiceAnimImageView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public long duration;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean isPlaying;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f200175f;

    /* renamed from: g, reason: collision with root package name */
    public final AnimationDrawable f200176g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceAnimImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final long getDuration() {
        return this.duration;
    }

    public final void setDuration(long j16) {
        this.duration = j16;
    }

    public final void setIconColor(int i16) {
        WeImageView weImageView = this.f200175f;
        if (weImageView == null) {
            o.o("animShape");
            throw null;
        }
        weImageView.setIconColor(i16);
        if (weImageView == null) {
            o.o("animShape");
            throw null;
        }
        weImageView.setColorFilter(i16);
        if (weImageView != null) {
            weImageView.invalidate();
        } else {
            o.o("animShape");
            throw null;
        }
    }

    public final void setPlaying(boolean z16) {
        this.isPlaying = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceAnimImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.duration = 300L;
        ad.b(context).inflate(R.layout.ecz, this);
        View viewFindViewById = findViewById(R.id.tav);
        o.f(viewFindViewById, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById;
        this.f200175f = weImageView;
        Drawable drawable = weImageView.getDrawable();
        o.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
        this.f200176g = (AnimationDrawable) drawable;
    }
}
