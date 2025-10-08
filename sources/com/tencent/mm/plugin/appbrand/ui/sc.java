package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/sc;", "Lcom/tencent/mm/plugin/appbrand/ui/c7;", "com/tencent/mm/plugin/appbrand/ui/oc", "B", "Loh5/g;", "getKeyEventInterceptor", "()Lcom/tencent/mm/plugin/appbrand/ui/oc;", "keyEventInterceptor", "Lcom/tencent/mm/plugin/appbrand/k6;", "value", "C", "Lcom/tencent/mm/plugin/appbrand/k6;", "getRuntime", "()Lcom/tencent/mm/plugin/appbrand/k6;", "setRuntime", "(Lcom/tencent/mm/plugin/appbrand/k6;)V", "runtime", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "snapshot", "", "showActionBarLoading", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;Z)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class sc extends c7 {

    /* renamed from: B, reason: from kotlin metadata */
    public final oh5.g keyEventInterceptor;

    /* renamed from: C, reason: from kotlin metadata */
    public com.tencent.mm.plugin.appbrand.k6 runtime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sc(Context context, Bitmap snapshot) {
        this(context, snapshot, false, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
    }

    private final oc getKeyEventInterceptor() {
        return (oc) ((oh5.n) this.keyEventInterceptor).getValue();
    }

    public static final void setCanShowAlphaCover(boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null) {
            r4VarA.putBoolean("FakeNativeSnapshotDisplayLoadingSplash_SHOW_ALPHA_COVER", z16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.c7, com.tencent.mm.plugin.appbrand.ui.hc
    public String G() {
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.runtime;
        String str = k6Var != null ? k6Var.f70470m : null;
        if (str == null) {
            str = "null";
        }
        return "FakeNativeSnapshotDisplayLoadingSplash:".concat(str);
    }

    public final com.tencent.mm.plugin.appbrand.k6 getRuntime() {
        return this.runtime;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.c7, com.tencent.mm.plugin.appbrand.ui.hc, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.runtime;
        if (k6Var != null) {
            k6Var.Y0(getKeyEventInterceptor());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.c7, com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setAppServiceType(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.c7, com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setCanShowHideAnimation(boolean z16) {
    }

    public final void setRuntime(com.tencent.mm.plugin.appbrand.k6 k6Var) {
        this.runtime = k6Var;
        if (k6Var != null) {
            k6Var.j(4, 1, getKeyEventInterceptor());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.c7, com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
        t5.b(this);
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(Context context, Bitmap snapshot, boolean z16) {
        super(context, snapshot, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        this.keyEventInterceptor = oh5.h.a(new pc(this));
        setPromptVisible(false);
        if (z16) {
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            id idVar = new id(context2);
            rd1.l lVar = new rd1.l(getContext());
            lVar.addView(idVar);
            addView(lVar, new FrameLayout.LayoutParams(-1, -2));
            lVar.addOnAttachStateChangeListener(new rc(idVar, this, lVar));
        }
    }

    public /* synthetic */ sc(Context context, Bitmap bitmap, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(context, bitmap, (i16 & 4) != 0 ? true : z16);
    }
}
