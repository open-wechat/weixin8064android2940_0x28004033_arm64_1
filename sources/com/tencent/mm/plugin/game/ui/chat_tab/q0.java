package com.tencent.mm.plugin.game.ui.chat_tab;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.autogen.events.GameLifecycleNotifyEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;
import dl.re;

/* loaded from: classes6.dex */
public abstract class q0 {
    public static yv2.u a(Activity activity, View view) {
        if (activity == null || !(view instanceof FrameLayout)) {
            return null;
        }
        GameTabData2 gameTabData2 = (GameTabData2) activity.getIntent().getParcelableExtra("game_tab_data");
        String stringExtra = activity.getIntent().getStringExtra("game_tab_key");
        if (gameTabData2 == null || gameTabData2.f132712d.size() <= 1) {
            return null;
        }
        yv2.u uVar = new yv2.u(activity, gameTabData2, stringExtra);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        ((FrameLayout) view).addView(uVar, layoutParams);
        return uVar;
    }

    public static void b(Context context) {
        int iIdentityHashCode = System.identityHashCode(context);
        Intent intent = new Intent("com.tencent.mm.game.ACTION_EXIT");
        intent.setPackage(a3.f181961b);
        intent.putExtra("game_finish_activity_id", iIdentityHashCode);
        context.sendBroadcast(intent, com.tencent.mm.plugin.game.g0.f131039a);
        GameLifecycleNotifyEvent gameLifecycleNotifyEvent = new GameLifecycleNotifyEvent();
        re reVar = gameLifecycleNotifyEvent.f51710g;
        reVar.f213990a = "com.tencent.mm.game.ACTION_EXIT";
        reVar.f213991b = iIdentityHashCode;
        gameLifecycleNotifyEvent.e();
        if (!a3.q()) {
            if (a3.p()) {
                com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCInteger(iIdentityHashCode), p0.class, null);
            }
        } else {
            String str = z9.f182651c;
            if (a3.r(str)) {
                com.tencent.mm.ipcinvoker.d0.d(str, new IPCInteger(iIdentityHashCode), p0.class, null);
            }
        }
    }
}
