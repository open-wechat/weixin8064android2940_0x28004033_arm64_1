package hc4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout;
import java.util.ArrayList;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorPlatformVideoPluginLayout f260543d;

    public g(TimelineEditorPlatformVideoPluginLayout timelineEditorPlatformVideoPluginLayout) {
        this.f260543d = timelineEditorPlatformVideoPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorPlatformVideoPluginLayout$initPluginLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TimelineEditorPlatformVideoPluginLayout.f166029z;
        TimelineEditorPlatformVideoPluginLayout timelineEditorPlatformVideoPluginLayout = this.f260543d;
        if (timelineEditorPlatformVideoPluginLayout.isAttached) {
            z.p(timelineEditorPlatformVideoPluginLayout, y.f373228n2, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorPlatformVideoPluginLayout$initPluginLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
