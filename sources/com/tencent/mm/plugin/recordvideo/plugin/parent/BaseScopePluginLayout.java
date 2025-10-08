package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.util.AttributeSet;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z0;
import th5.l;
import th5.m;
import ui3.z;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00038\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BaseScopePluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "Lkotlinx/coroutines/x0;", "h", "Lkotlinx/coroutines/x0;", "getScope", "()Lkotlinx/coroutines/x0;", "scope", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class BaseScopePluginLayout extends BasePluginLayout implements z {

    /* renamed from: h, reason: from kotlin metadata */
    public final x0 scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseScopePluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.scope = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
    }

    public static q2 y(BaseScopePluginLayout baseScopePluginLayout, l context, z0 start, p block, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launch");
        }
        if ((i16 & 1) != 0) {
            context = m.f364638d;
        }
        if ((i16 & 2) != 0) {
            start = z0.DEFAULT;
        }
        baseScopePluginLayout.getClass();
        o.g(context, "context");
        o.g(start, "start");
        o.g(block, "block");
        return kotlinx.coroutines.l.c(baseScopePluginLayout.scope, context, start, block);
    }

    public final x0 getScope() {
        return this.scope;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        y0.d(this.scope, this + " release.", null, 2, null);
    }
}
