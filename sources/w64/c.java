package w64;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class c implements ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f389401d;

    public c(g gVar) {
        this.f389401d = gVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public final void onSeekComplete(ITPPlayer iTPPlayer) {
        Iterator it = this.f389401d.f389410s.iterator();
        while (it.hasNext()) {
            ((ITPPlayerListener.IOnSeekCompleteListener) it.next()).onSeekComplete(iTPPlayer);
        }
    }
}
