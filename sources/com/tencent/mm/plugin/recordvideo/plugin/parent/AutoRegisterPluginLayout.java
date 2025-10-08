package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.util.AttributeSet;
import ki3.r2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.h;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import th5.l;
import ui3.z;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AutoRegisterPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "Lkotlinx/coroutines/x0;", "Lth5/l;", "getCoroutineContext", "()Lth5/l;", "coroutineContext", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class AutoRegisterPluginLayout extends BasePluginLayout implements z, x0 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f146551h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRegisterPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f146551h = y0.b();
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public l getF7257e() {
        return ((h) this.f146551h).f293145d;
    }

    @Override // ui3.z
    public void m(r2 plugin) {
        o.g(plugin, "plugin");
        getPluginList().add(plugin);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        y0.c(this, null);
    }
}
