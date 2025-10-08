package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AutoRegisterLifeCyclePluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AutoRegisterPluginLayout;", "Landroidx/lifecycle/y;", "Landroidx/lifecycle/o;", "getLifecycle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class AutoRegisterLifeCyclePluginLayout extends AutoRegisterPluginLayout implements y {

    /* renamed from: i, reason: collision with root package name */
    public final b0 f146550i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRegisterLifeCyclePluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f146550i = new b0(this);
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f146550i;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(uh3.y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        this.f146550i.f(m.ON_CREATE);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() {
        super.onPause();
        this.f146550i.f(m.ON_PAUSE);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        super.onResume();
        this.f146550i.f(m.ON_RESUME);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        this.f146550i.f(m.ON_DESTROY);
    }
}
