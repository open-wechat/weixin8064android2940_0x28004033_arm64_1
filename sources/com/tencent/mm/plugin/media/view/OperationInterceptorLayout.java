package com.tencent.mm.plugin.media.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import j53.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l43.n;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/media/view/OperationInterceptorLayout;", "Landroid/widget/FrameLayout;", "Ll43/n;", "d", "Ll43/n;", "getLayer", "()Ll43/n;", "setLayer", "(Ll43/n;)V", "layer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class OperationInterceptorLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public n layer;

    /* renamed from: e, reason: collision with root package name */
    public final String f139795e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f139796f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationInterceptorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final n getLayer() {
        return this.layer;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        n nVar = this.layer;
        if ((nVar != null && nVar.m(motionEvent)) && motionEvent.getAction() == 0) {
            p.a(motionEvent);
            this.f139796f = true;
            return false;
        }
        if (this.f139796f && motionEvent.getAction() == 1) {
            p.a(motionEvent);
            this.f139796f = false;
            return false;
        }
        if (this.f139796f) {
            p.a(motionEvent);
            return false;
        }
        m2.s(this.f139795e, "shouldDispatchToLayer interrupt", null);
        return true;
    }

    public final void setLayer(n nVar) {
        this.layer = nVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationInterceptorLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f139795e = "MediaGallery.OperationInterceptorLayout";
    }
}
