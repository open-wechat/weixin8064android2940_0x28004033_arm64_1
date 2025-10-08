package hc4;

import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout;
import dc4.d1;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorPlatformVideoPluginLayout f260544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TimelineEditorPlatformVideoPluginLayout timelineEditorPlatformVideoPluginLayout) {
        super(1);
        this.f260544d = timelineEditorPlatformVideoPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        d1 d1Var = (d1) this.f260544d.j(d1.class);
        if (d1Var != null) {
            d1Var.z();
        }
        return f0.f319900a;
    }
}
