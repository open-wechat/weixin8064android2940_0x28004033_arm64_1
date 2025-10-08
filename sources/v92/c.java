package v92;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;

/* loaded from: classes9.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveVoiceRoomLayoutView f380344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f380345e;

    public c(LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, di5.a aVar) {
        this.f380344d = liveVoiceRoomLayoutView;
        this.f380345e = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f380344d.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f380345e.invoke();
        return true;
    }
}
