package com.tencent.mm.plugin.media.view.gesture;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.z;
import j53.b;
import j53.e;
import j53.m;
import k53.k;
import k53.n;
import k53.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/media/view/gesture/XGestureInterceptorView;", "Landroid/widget/FrameLayout;", "Lj53/m;", "coordinator", "Loh5/f0;", "setupCoordinator", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class XGestureInterceptorView extends FrameLayout {

    /* renamed from: d */
    public b f139822d;

    /* renamed from: e */
    public e f139823e;

    /* renamed from: f */
    public boolean f139824f;

    /* renamed from: g */
    public m f139825g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XGestureInterceptorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a() {
        m mVar = new m();
        this.f139825g = mVar;
        Context context = getContext();
        o.f(context, "getContext(...)");
        mVar.a(new n(context));
        m mVar2 = this.f139825g;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        mVar2.a(new k(context2));
        m mVar3 = this.f139825g;
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        mVar3.a(new r(context3));
        this.f139825g.a(new k53.b());
        m mVar4 = this.f139825g;
        b bVar = this.f139822d;
        e eVar = this.f139823e;
        mVar4.f277345c = bVar;
        mVar4.f277346d = eVar;
        String str = z.f182616a;
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0346  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.media.view.gesture.XGestureInterceptorView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setupCoordinator(m coordinator) {
        o.g(coordinator, "coordinator");
        this.f139825g = coordinator;
        b bVar = this.f139822d;
        e eVar = this.f139823e;
        coordinator.f277345c = bVar;
        coordinator.f277346d = eVar;
        String str = z.f182616a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XGestureInterceptorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f139825g = new m();
    }
}
