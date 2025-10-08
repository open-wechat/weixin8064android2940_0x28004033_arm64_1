package w64;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class a implements ITPPlayerListener.IOnCompletionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f389399d;

    public a(g gVar) {
        this.f389399d = gVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public final void onCompletion(ITPPlayer iTPPlayer) {
        Iterator it = this.f389399d.f389412u.iterator();
        while (it.hasNext()) {
            ((ITPPlayerListener.IOnCompletionListener) it.next()).onCompletion(iTPPlayer);
        }
    }
}
