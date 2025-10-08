package d74;

import com.tencent.mm.plugin.thumbplayer.view.MMMvVideoLayout;

/* loaded from: classes10.dex */
public final class j implements u64.a {

    /* renamed from: a */
    public final /* synthetic */ MMMvVideoLayout f208602a;

    public j(MMMvVideoLayout mMMvVideoLayout) {
        this.f208602a = mMMvVideoLayout;
    }

    public long a() {
        y64.v currentPlayer = this.f208602a.getCurrentPlayer();
        if (currentPlayer != null) {
            return currentPlayer.o();
        }
        return -1L;
    }
}
