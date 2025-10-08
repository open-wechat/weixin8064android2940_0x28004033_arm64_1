package di1;

import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV5;
import java.util.ArrayList;
import urgen.ur_0025.UR_5379;

/* loaded from: classes9.dex */
public final class z0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV5 f211696d;

    public z0(AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5) {
        this.f211696d = audioPanelTaskBarViewV5;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewV5$initClickListener$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = AudioPanelTaskBarViewV5.f87613z;
        AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5 = this.f211696d;
        audioPanelTaskBarViewV5.getClass();
        b94.c cVarA = b94.e.f13456d.a();
        ah0.v.V(new h1(audioPanelTaskBarViewV5, cVarA != null ? UR_5379.UR_94F1(((b94.e) cVarA).getCppPointer()) : false));
        ie0.a.i(true, this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewV5$initClickListener$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
