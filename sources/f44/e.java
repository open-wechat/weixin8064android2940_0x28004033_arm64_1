package f44;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f225875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar) {
        super(0);
        this.f225875d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        View tingRedDotArea = this.f225875d.getTingRedDotArea();
        if (tingRedDotArea != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(tingRedDotArea, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/music/TaskBarSectionAudioPanelView$hideRedDotArea$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tingRedDotArea.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(tingRedDotArea, "com/tencent/mm/plugin/taskbar/ui/section/music/TaskBarSectionAudioPanelView$hideRedDotArea$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return f0.f319900a;
    }
}
