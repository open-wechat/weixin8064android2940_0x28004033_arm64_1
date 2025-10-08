package com.tencent.mm.plugin.gamelive.playgame;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveIntPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LivePlayGamePayLoad;
import com.tencent.mm.sdk.platformtools.z9;
import j20.q;
import tw4.u7;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLiveAppbrandEventService$LiveIntPayload f133629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f133630e;

    public b(a aVar, GameLiveAppbrandEventService$LiveIntPayload gameLiveAppbrandEventService$LiveIntPayload) {
        this.f133630e = aVar;
        this.f133629d = gameLiveAppbrandEventService$LiveIntPayload;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f133629d.f133569d;
        a aVar = this.f133630e;
        if (i16 == 0) {
            Context context = aVar.f133607b;
            u7.i(context, context.getString(R.string.a0s), R.raw.icons_filled_done);
            return;
        }
        Context context2 = aVar.f133607b;
        u7.i(context2, context2.getString(R.string.a0t), R.raw.icons_filled_error);
        aVar.f133606a.q();
        GameLiveAppbrandEventService$LivePlayGamePayLoad gameLiveAppbrandEventService$LivePlayGamePayLoad = aVar.f133617l;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133584p = 1;
        l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276157y, null, 0, gameLiveAppbrandEventService$LivePlayGamePayLoad), q.class, null);
    }
}
