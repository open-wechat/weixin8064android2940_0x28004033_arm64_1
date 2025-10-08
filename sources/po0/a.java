package po0;

import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes10.dex */
public final class a extends y64.i {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f329112e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(bVar);
        this.f329112e = bVar;
    }

    @Override // y64.i, com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        di5.a aVar;
        super.onInfo(iTPPlayer, i16, j16, j17, obj);
        if (i16 != 105 || (aVar = this.f329112e.f329118c0) == null) {
            return;
        }
        aVar.invoke();
    }
}
