package di1;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV5 f211694d;

    public y0(AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5) {
        this.f211694d = audioPanelTaskBarViewV5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewV5$initClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AudioPanelTaskBarViewV5.f87613z;
        AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5 = this.f211694d;
        audioPanelTaskBarViewV5.getClass();
        m2.j("MicroMsg.AudioPanelTaskBarViewV4", "onClickTaskBarIcon enterAudioTab: false", null);
        bi1.a.f16231a.getClass();
        bi1.a.f16232b.l2();
        gi1.b currentPlayInfo = audioPanelTaskBarViewV5.getCurrentPlayInfo();
        wt.z zVar = (wt.z) bv4.n0.c(wt.z.class);
        Bundle bundle = new Bundle();
        bundle.putInt("key_enter_tab", 1);
        ((vt.b) zVar).k7(1, currentPlayInfo, 3, bundle, new e1(false, audioPanelTaskBarViewV5));
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewV5$initClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
