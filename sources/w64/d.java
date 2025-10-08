package w64;

import com.tencent.thumbplayer.api.ITPPlayerListener;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class d implements ITPPlayerListener.IOnStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f389402d;

    public d(g gVar) {
        this.f389402d = gVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public final void onStateChange(int i16, int i17) {
        Iterator it = this.f389402d.f389414w.iterator();
        while (it.hasNext()) {
            ((ITPPlayerListener.IOnStateChangeListener) it.next()).onStateChange(i16, i17);
        }
    }
}
