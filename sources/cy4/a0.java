package cy4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import cy4.a0;
import gx4.m;
import kotlin.jvm.internal.o;
import nt0.n8;
import wm.p;

/* loaded from: classes9.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final BroadcastReceiver f206852a = new BroadcastReceiver() { // from class: com.tencent.mm.ui.chatting.half.HalfScreenChattingStarter$msgReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            o.g(context, "context");
            o.g(intent, "intent");
            a3.q();
            AppUIForegroundOwner.INSTANCE.isForeground();
            ProcessUIResumedStateOwner processUIResumedStateOwner = ProcessUIResumedStateOwner.INSTANCE;
            processUIResumedStateOwner.isForeground();
            intent.toString();
            Intent intent2 = (Intent) intent.getParcelableExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
            if (processUIResumedStateOwner.isForeground()) {
                BroadcastReceiver broadcastReceiver = a0.f206852a;
                if (intent2 == null) {
                    m2.e("HalfScreenChattingStarter", "startHalfScreenAct err extraData is null", null);
                    return;
                }
                intent2.setExtrasClassLoader(a0.class.getClassLoader());
                String stringExtra = intent2.getStringExtra("Chat_User");
                if (o.b(a3.q() ? ((x) n8.f()).f60610b : "", stringExtra)) {
                    m2.s("HalfScreenChattingStarter", "curTalker is same, do nothing", null);
                    return;
                }
                Context contextN = com.tencent.mm.app.x.f51230r.n();
                if (contextN == null) {
                    return;
                }
                ((m) ((wm.o) n0.c(p.f393493a.getClass()))).ga(contextN, stringExtra, intent2);
            }
        }
    };
}
