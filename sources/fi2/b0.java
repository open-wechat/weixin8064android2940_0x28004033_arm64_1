package fi2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229512d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        super(1);
        this.f229512d = playTogetherVoiceRoomLinkMicView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229512d;
        playTogetherVoiceRoomLinkMicView.f115212n = iIntValue;
        Iterator it = playTogetherVoiceRoomLinkMicView.f115209h.entrySet().iterator();
        while (it.hasNext()) {
            RipperAnimateView ripperAnimateView = (RipperAnimateView) ((View) ((Map.Entry) it.next()).getValue()).findViewById(R.id.rtz);
            if (ripperAnimateView != null) {
                ripperAnimateView.setColor(playTogetherVoiceRoomLinkMicView.f115212n);
            }
        }
        return oh5.f0.f319900a;
    }
}
