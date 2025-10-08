package d84;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import z74.e0;

/* loaded from: classes9.dex */
public final class i implements ITPPlayerListener.IOnErrorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f209032d;

    public i(q qVar) {
        this.f209032d = qVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public final void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        String str = "errorType:" + i16 + "|errorCode:" + i17 + "|arg1:" + j16 + "|arg2:" + j17;
        q qVar = this.f209032d;
        m2.e(qVar.f209070s, "tp OnError:" + str, null);
        if (1220 == i16) {
            return;
        }
        q.e(qVar);
        a84.a aVar = qVar.f209055d;
        if (aVar != null) {
            ((e0) aVar).b(12, str);
        }
    }
}
