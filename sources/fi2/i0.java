package fi2;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public final class i0 implements sb5.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yh0.c f229535a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229536b;

    public i0(yh0.c cVar, PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        this.f229535a = cVar;
        this.f229536b = playTogetherVoiceRoomLinkMicView;
    }

    @Override // sb5.l
    public boolean a() {
        Context context = this.f229535a.f423675d;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return false;
        }
        int i16 = PlayTogetherVoiceRoomLinkMicView.B;
        this.f229536b.getClass();
        return (activity instanceof MMActivity ? ((MMActivity) activity).isStopped() : activity.isDestroyed()) ^ true;
    }
}
