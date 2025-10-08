package d84;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes9.dex */
public final class a implements ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d */
    public final /* synthetic */ q f209024d;

    public a(q qVar) {
        this.f209024d = qVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public final void onSeekComplete(ITPPlayer iTPPlayer) {
        q qVar = this.f209024d;
        m2.j(qVar.f209070s, "onSeekEnd}", null);
        qVar.f209069r = false;
        a84.a aVar = qVar.f209055d;
        if (aVar != null) {
            a84.a.a(aVar, 10, null, 2, null);
        }
    }
}
