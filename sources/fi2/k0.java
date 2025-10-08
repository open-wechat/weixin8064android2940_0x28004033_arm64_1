package fi2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        super(0);
        this.f229539d = playTogetherVoiceRoomLinkMicView;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229539d;
        boolean z17 = playTogetherVoiceRoomLinkMicView.f115220v;
        LinkedHashMap linkedHashMap = playTogetherVoiceRoomLinkMicView.f115209h;
        if (z17) {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                View viewFindViewById = ((View) ((Map.Entry) it.next()).getValue()).findViewById(R.id.rtz);
                RipperAnimateView ripperAnimateView = viewFindViewById instanceof RipperAnimateView ? (RipperAnimateView) viewFindViewById : null;
                if (ripperAnimateView != null) {
                    int i16 = RipperAnimateView.f105836o;
                    ripperAnimateView.e(false);
                }
            }
        } else {
            StringBuilder sb6 = new StringBuilder("[");
            for (Map.Entry entry : playTogetherVoiceRoomLinkMicView.f115207f.entrySet()) {
                int i17 = ((xd2.p) entry.getValue()).f422740v;
                View view = (View) linkedHashMap.get(entry.getKey());
                View viewFindViewById2 = view != null ? view.findViewById(R.id.rtz) : null;
                RipperAnimateView ripperAnimateView2 = viewFindViewById2 instanceof RipperAnimateView ? (RipperAnimateView) viewFindViewById2 : null;
                if (ripperAnimateView2 != null) {
                    z16 = true;
                    if (ah0.v.y(i17, 1)) {
                        int i18 = RipperAnimateView.f105836o;
                        ripperAnimateView2.e(false);
                        z16 = false;
                    } else {
                        ripperAnimateView2.setColor(playTogetherVoiceRoomLinkMicView.f115212n);
                        ripperAnimateView2.d();
                    }
                } else {
                    z16 = false;
                }
                sb6.append(((String) entry.getKey()) + '=' + z16 + ',');
            }
            sb6.append("]");
            PlayTogetherVoiceRoomLinkMicView.s(playTogetherVoiceRoomLinkMicView, "updateWaveView: " + ((Object) sb6), 0, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
