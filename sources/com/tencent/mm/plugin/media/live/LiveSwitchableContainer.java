package com.tencent.mm.plugin.media.live;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import p43.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/media/live/LiveSwitchableContainer;", "Landroid/widget/RelativeLayout;", "Lp43/a;", "Landroid/graphics/PointF;", "getTranslationValues", "getTranslationScale", "d", "Lp43/a;", "getDelegate", "()Lp43/a;", "setDelegate", "(Lp43/a;)V", "delegate", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveSwitchableContainer extends RelativeLayout implements a {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a delegate;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveSwitchableContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // p43.a
    public l a(float f16, float f17) {
        l lVarA;
        a aVar = this.delegate;
        return (aVar == null || (lVarA = aVar.a(f16, f17)) == null) ? new l(Float.valueOf(0.0f), Float.valueOf(0.0f)) : lVarA;
    }

    @Override // p43.a
    public void b() {
        a aVar = this.delegate;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // p43.a
    public void c(float f16) {
        a aVar = this.delegate;
        if (aVar != null) {
            aVar.c(f16);
        }
    }

    public final a getDelegate() {
        return this.delegate;
    }

    @Override // p43.a
    public PointF getTranslationScale() {
        a aVar = this.delegate;
        if (aVar != null) {
            return aVar.getTranslationScale();
        }
        return null;
    }

    @Override // p43.a
    public PointF getTranslationValues() {
        a aVar = this.delegate;
        if (aVar != null) {
            return aVar.getTranslationValues();
        }
        return null;
    }

    public final void setDelegate(a aVar) {
        this.delegate = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSwitchableContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
