package nd2;

import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import qb2.nc;
import tw4.t4;

/* loaded from: classes3.dex */
public final class g2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public static final g2 f310157d = new g2();

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        sh0.u uVar;
        xh0.w wVar;
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
        xh0.d0 d0VarK = (sVar == null || (uVar = sVar.G1) == null || (wVar = uVar.f356126a) == null) ? null : ((xh0.t) wVar).k();
        kotlin.jvm.internal.o.e(d0VarK, "null cannot be cast to non-null type com.tencent.mm.live.core.core.player.LiveTXPlayerTicker");
        if (menuItem.getItemId() == -2301) {
            Bundle bundle = new Bundle();
            bundle.putInt("disconnected_code", 404);
            d0VarK.onPlayEvent(TXLiveConstants.PLAY_ERR_NET_DISCONNECT, bundle);
            return;
        }
        if (menuItem.getItemId() == -2304) {
            d0VarK.onPlayEvent(-2304, null);
            return;
        }
        if (menuItem.getItemId() == -2307) {
            d0VarK.onPlayEvent(TXLiveConstants.PLAY_ERR_STREAM_SWITCH_FAIL, null);
            return;
        }
        if (menuItem.getItemId() == 2103) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("disconnected_code", 404);
            d0VarK.onPlayEvent(TXLiveConstants.PLAY_WARNING_RECONNECT, bundle2);
        } else if (menuItem.getItemId() == 1003) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("disconnected_code", 1003);
            d0VarK.onPlayEvent(TXLiveConstants.PLAY_WARNING_RECONNECT, bundle3);
        }
    }
}
