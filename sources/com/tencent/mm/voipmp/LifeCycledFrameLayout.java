package com.tencent.mm.voipmp;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u001c\u0010\t\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/voipmp/LifeCycledFrameLayout;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/y;", "Landroidx/lifecycle/o;", "getLifecycle", "Lkotlin/Function1;", "Landroid/content/res/Configuration;", "Loh5/f0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnConfigurationChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-voipmp_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class LifeCycledFrameLayout extends FrameLayout implements y {

    /* renamed from: d, reason: collision with root package name */
    public final b0 f200403d;

    /* renamed from: e, reason: collision with root package name */
    public l f200404e;

    public /* synthetic */ LifeCycledFrameLayout(Context context, AttributeSet attributeSet, int i16, i iVar) {
        this(context, (i16 & 2) != 0 ? null : attributeSet);
    }

    @Override // androidx.lifecycle.y
    public o getLifecycle() {
        return this.f200403d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("MicroMsg.ILinkVoIP.LifeCycledFrameLayout", "onAttachedToWindow: ", null);
        b0 b0Var = this.f200403d;
        b0Var.f(m.ON_START);
        b0Var.f(m.ON_RESUME);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2.j("MicroMsg.ILinkVoIP.LifeCycledFrameLayout", "onConfigurationChanged: " + configuration, null);
        l lVar = this.f200404e;
        if (lVar != null) {
            lVar.invoke(configuration);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("MicroMsg.ILinkVoIP.LifeCycledFrameLayout", "onDetachedFromWindow: ", null);
        b0 b0Var = this.f200403d;
        b0Var.f(m.ON_PAUSE);
        b0Var.f(m.ON_STOP);
    }

    public final void setOnConfigurationChangedListener(l listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f200404e = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCycledFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f200403d = new b0(this);
    }
}
