package aw2;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Law2/z;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class z implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        boolean z16 = f.f10092a;
        Long lValueOf = Long.valueOf(x8.r1((Long) j1.u().d().m(y2.USERINFO_GAME_CHAT_ROOM_ENABLE_LONG, 0L)));
        boolean z17 = true;
        boolean z18 = lValueOf.longValue() != 0 && Math.abs(x8.H1(lValueOf.longValue())) < 172800;
        if ((com.tencent.mm.plugin.game.commlib.i.b() == null || !com.tencent.mm.plugin.game.commlib.i.b().f386776d) && !z18) {
            z17 = false;
        }
        bundle.putBoolean("navigationToChatroom", z17);
        return bundle;
    }
}
