package r92;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.live.mic.custom.LiveCustomRoomLayoutView;

/* loaded from: classes12.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveCustomRoomLayoutView f343547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f343548e;

    public a(LiveCustomRoomLayoutView liveCustomRoomLayoutView, di5.a aVar) {
        this.f343547d = liveCustomRoomLayoutView;
        this.f343548e = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f343547d.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f343548e.invoke();
        return true;
    }
}
