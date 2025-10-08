package di1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarBaseView f211664d;

    /* renamed from: e */
    public final /* synthetic */ gi1.b f211665e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AudioPanelTaskBarBaseView audioPanelTaskBarBaseView, gi1.b bVar) {
        super(0);
        this.f211664d = audioPanelTaskBarBaseView;
        this.f211665e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        AudioPanelTaskBarBaseView audioPanelTaskBarBaseView = this.f211664d;
        gi1.b bVar = this.f211665e;
        audioPanelTaskBarBaseView.setCurrentPlayInfo(bVar);
        String strF = audioPanelTaskBarBaseView.f(bVar);
        if (strF == null || strF.length() == 0) {
            TextView textView = audioPanelTaskBarBaseView.recentDescTextView;
            if (textView != null) {
                textView.setText(textView.getResources().getString(R.string.hja));
                textView.setTextColor(textView.getResources().getColor(R.color.BW_100_Alpha_0_5));
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = audioPanelTaskBarBaseView.recentDescTextView;
            if (textView2 != null) {
                textView2.setText(strF);
                textView2.setTextColor(textView2.getResources().getColor(R.color.BW_100_Alpha_0_8));
                textView2.setVisibility(0);
            }
        }
        audioPanelTaskBarBaseView.n(audioPanelTaskBarBaseView.getMCurrentPlayState());
        audioPanelTaskBarBaseView.k(bVar);
        return oh5.f0.f319900a;
    }
}
