package pv2;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.events.GameWeakNetEvent;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.z;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static volatile boolean f331125d;

    /* renamed from: a, reason: collision with root package name */
    public static final i f331122a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final h f331123b = new h();

    /* renamed from: c, reason: collision with root package name */
    public static final g f331124c = new g();

    /* renamed from: e, reason: collision with root package name */
    public static volatile int f331126e = 4;

    public static final void a(i iVar) {
        iVar.getClass();
        int iB = b();
        boolean z16 = iB != 4;
        GameWeakNetEvent gameWeakNetEvent = new GameWeakNetEvent();
        gameWeakNetEvent.f51718g.getClass();
        gameWeakNetEvent.e();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isUnderWeakNet", z16);
            jSONObject.put("weakNetDetailFlags", iB);
            Bundle bundle = new Bundle();
            bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "onNetworkChange");
            bundle.putString("data", jSONObject.toString());
            ((z30.k) ((j0) n0.c(j0.class))).getClass();
            ToolsProcessIPCService.a(bundle, mj4.a.class, null);
        } catch (JSONException unused) {
        }
    }

    public static final int b() {
        int i16 = f331125d ? 2 : 4;
        if (z.E(new Integer[]{4, 6}, Integer.valueOf(f331126e))) {
            return i16;
        }
        return 1;
    }
}
