package d84;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes9.dex */
public final class c implements ITPPlayerListener.IOnInfoListener {

    /* renamed from: d */
    public final /* synthetic */ q f209026d;

    public c(q qVar) {
        this.f209026d = qVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public final void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        a84.a aVar;
        q qVar = this.f209026d;
        if (i16 < 1000) {
            m2.j(qVar.f209070s, "OnInfoListener, what:" + i16 + ", arg1:" + j16 + ", arg2:" + j17 + ", extraObject:" + obj, null);
        }
        if (i16 != 200) {
            if (i16 == 201 && (aVar = qVar.f209055d) != null) {
                a84.a.a(aVar, 8, null, 2, null);
                return;
            }
            return;
        }
        a84.a aVar2 = qVar.f209055d;
        if (aVar2 != null) {
            a84.a.a(aVar2, 7, null, 2, null);
        }
    }
}
