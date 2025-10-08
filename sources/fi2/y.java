package fi2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import org.json.JSONException;
import wq4.y6;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229595d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        super(1);
        this.f229595d = playTogetherVoiceRoomLinkMicView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        y6 it = (y6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229595d;
        yh0.c player = playTogetherVoiceRoomLinkMicView.getPlayer();
        Context context = playTogetherVoiceRoomLinkMicView.getContext();
        if (!Boolean.valueOf(context instanceof AppCompatActivity).booleanValue()) {
            context = null;
        }
        if (context == null) {
            context = w1.f97146a.b();
        }
        player.p(playTogetherVoiceRoomLinkMicView.o(context), playTogetherVoiceRoomLinkMicView.f115221w, it.getInteger(0), it.getInteger(1));
        return oh5.f0.f319900a;
    }
}
