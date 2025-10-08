package di1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarBaseView f211633d;

    public e(AudioPanelTaskBarBaseView audioPanelTaskBarBaseView) {
        this.f211633d = audioPanelTaskBarBaseView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarBaseView$initRecentView$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        try {
            AudioPanelTaskBarBaseView audioPanelTaskBarBaseView = this.f211633d;
            Context context = audioPanelTaskBarBaseView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            b bVar = AudioPanelTaskBarBaseView.f87571o;
            audioPanelTaskBarBaseView.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            i1Var.f198461i = g.f211640d;
            i1Var.f198469q = new j(audioPanelTaskBarBaseView);
            i1Var.u();
        } catch (Throwable th6) {
            m2.n("MicroMsg.AudioPanelTaskBarBaseView", th6, "onLongClickTaskBar exception", new Object[0]);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarBaseView$initRecentView$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
