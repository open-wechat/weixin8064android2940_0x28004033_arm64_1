package mh4;

import android.content.ComponentName;
import android.content.Intent;

/* loaded from: classes6.dex */
public class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f305249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f305250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f305251f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p2 f305252g;

    public o2(p2 p2Var, String str, int i16, boolean z16) {
        this.f305252g = p2Var;
        this.f305249d = str;
        this.f305250e = i16;
        this.f305251f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchPreloadExport", "sending broadcast", null);
        this.f305252g.getClass();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.booter.MMReceivers$ToolsProcessReceiver"));
        intent.putExtra("tools_param_preload_url", this.f305249d);
        intent.putExtra("tools_process_action_code_key", "com.tencent.mm.intent.ACTION_PRELOAD_SEARCH");
        intent.putExtra("tools_param_preload_search_biz", this.f305250e);
        intent.putExtra("tools_param_preload_search_biz_need_reset", this.f305251f);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
    }
}
