package com.tencent.mm.plugin.lite.test;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.websocket.WcWss;
import com.tencent.websocket.WssConfig;
import ea5.d;
import fa5.f;
import ie0.a;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import org.chromium.net.impl.CronetLibraryLoader;
import oy1.e;
import r03.i;
import r03.m;
import r03.n;
import wk5.i0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/test/LiteAppTestBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LiteAppTestBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f135630b;

    /* renamed from: a, reason: collision with root package name */
    public final String f135631a = "LiteAppTestBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        String stringExtra = intent.getStringExtra("url");
        String str = this.f135631a;
        m2.j(str, "receive:%s", stringExtra);
        if (stringExtra != null) {
            if (!((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_liteapp_enable_new_websocket, true)) {
                n nVar = n.f341303a;
                if (n.f341304b != null) {
                    n.f341305c.clear();
                    l lVar = n.f341304b;
                    o.d(lVar);
                    String str2 = (String) lVar.f319907d;
                    l lVar2 = n.f341304b;
                    o.d(lVar2);
                    int iIntValue = ((Number) lVar2.f319908e).intValue();
                    m2.s("LiteAppTestService", "close last socket: " + str2 + '(' + iIntValue + "), new url:" + stringExtra, null);
                    WcWss.closeSocket(str2, iIntValue, 0, "force init");
                    n.f341304b = null;
                }
                LiteAppCenter.setTestServiceEnable(true);
                LiteAppCenter.setDebugCallback(nVar);
                WcWss.a(new r03.l(), "liteapp", stringExtra, null, null, null, new WssConfig(5000, 12000, false, !i0.w(stringExtra, "wss", false), 0, false), null);
                return;
            }
            m2.j(str, "use new websocket for test", null);
            if (!f135630b) {
                f135630b = true;
                m2.j(str, "use new websocket load new cronet", null);
                String strLibraryName = CronetLibraryLoader.libraryName();
                ArrayList arrayList = new ArrayList();
                arrayList.add(strLibraryName);
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/test/LiteAppTestBroadcastReceiver", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                a.f(obj, "com/tencent/mm/plugin/lite/test/LiteAppTestBroadcastReceiver", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                Context context2 = a3.f181960a;
                o.f(context2, "getContext(...)");
                d.a(context2, new i());
            }
            n nVar2 = n.f341303a;
            f fVar = n.f341308f;
            if (fVar != null) {
                fVar.f227652b.closeConnect(n.f341309g, 100, "");
            }
            n.f341308f = new f("", "");
            LiteAppCenter.setTestServiceEnable(true);
            LiteAppCenter.setDebugCallback(nVar2);
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap();
            Integer numValueOf = Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            f fVar2 = n.f341308f;
            o.d(fVar2);
            m mVar = new m(stringExtra);
            long jConnectSocket = fVar2.f227652b.connectSocket(stringExtra, map, arrayList2, false, true, numValueOf != null ? numValueOf.intValue() : 30000L);
            fVar2.f227651a.put(Long.valueOf(jConnectSocket), mVar);
            n.f341309g = jConnectSocket;
            m2.j("LiteAppTestService", "websocket connectId is " + n.f341309g, null);
        }
    }
}
