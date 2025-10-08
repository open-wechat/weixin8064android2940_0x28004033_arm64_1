package com.tencent.mm.plugin.trafficmonitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ca4.a0;
import ca4.b0;
import ca4.o0;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class TrafficClickFlowReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f165368a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Deque f165369b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public static long f165370c = System.currentTimeMillis();

    /* renamed from: d, reason: collision with root package name */
    public static boolean f165371d;

    static {
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new a0());
    }

    public static List a(long j16) {
        ArrayList arrayList = new ArrayList();
        f165371d = false;
        Deque deque = f165369b;
        synchronized (deque) {
            try {
                Iterator it = ((ArrayDeque) deque).iterator();
                while (it.hasNext()) {
                    b0 b0Var = (b0) it.next();
                    if ("MsgRetransmitUI".equals(b0Var.f21357a)) {
                        f165371d = true;
                    }
                    long j17 = b0Var.f21359c;
                    if (j17 > j16) {
                        b0 b0Var2 = new b0();
                        b0Var2.f21357a = b0Var.f21357a;
                        long j18 = b0Var.f21358b;
                        b0Var2.f21358b = j18;
                        b0Var2.f21359c = j17;
                        b0Var2.f21358b = Math.max(j18, j16);
                        arrayList.add(b0Var2);
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        for (b0 b0Var3 : ((ConcurrentHashMap) f165368a).values()) {
            b0 b0Var4 = new b0();
            b0Var4.f21358b = Math.max(b0Var3.f21358b, j16);
            b0Var4.f21357a = b0Var3.f21357a;
            b0Var4.f21359c = System.currentTimeMillis();
            arrayList.add(b0Var4);
        }
        return arrayList;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (!"com.tencent.mm.Intent.ACTION_NET_STATS".equals(action)) {
            if ("android.intent.action.SCREEN_ON".equals(action)) {
                m2.j("MicroMsg.TrafficClickFlow", "Scene change, screen[on]", null);
                return;
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                m2.j("MicroMsg.TrafficClickFlow", "Scene change, screen[off]", null);
                return;
            } else {
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    m2.j("MicroMsg.TrafficClickFlow", "Scene change, screen[unlock]", null);
                    return;
                }
                return;
            }
        }
        String stringExtra = intent.getStringExtra("ui");
        int intExtra = intent.getIntExtra("opCode", 0);
        if (stringExtra == null) {
            stringExtra = "null";
        } else {
            int iLastIndexOf = stringExtra.lastIndexOf(".");
            if (iLastIndexOf >= 0) {
                stringExtra = stringExtra.substring(iLastIndexOf + 1);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f165370c = jCurrentTimeMillis;
        if (intExtra == 3) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f165368a;
            b0 b0Var = (b0) concurrentHashMap.get(stringExtra);
            if (b0Var == null) {
                b0Var = new b0();
                concurrentHashMap.put(stringExtra, b0Var);
            }
            b0Var.f21357a = stringExtra;
            b0Var.f21358b = jCurrentTimeMillis;
            m2.j("MicroMsg.TrafficClickFlow", "Scene change, ui@%s[enter]", stringExtra);
            return;
        }
        if (intExtra == 4) {
            b0 b0Var2 = (b0) ((ConcurrentHashMap) f165368a).remove(stringExtra);
            if (b0Var2 != null) {
                b0Var2.f21359c = jCurrentTimeMillis;
                Deque deque = f165369b;
                synchronized (deque) {
                    ((ArrayDeque) deque).offer(b0Var2);
                    long j16 = jCurrentTimeMillis - o0.b().f21421b;
                    while (true) {
                        Deque deque2 = f165369b;
                        if (((ArrayDeque) deque2).size() <= 0 || ((b0) ((ArrayDeque) deque2).peekFirst()).f21359c > j16) {
                            break;
                        } else {
                            ((ArrayDeque) deque2).pollFirst();
                        }
                    }
                }
            }
            m2.j("MicroMsg.TrafficClickFlow", "Scene change, ui@%s[exit]", stringExtra);
        }
    }
}
