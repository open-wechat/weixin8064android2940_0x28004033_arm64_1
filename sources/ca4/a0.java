package ca4;

import com.tencent.mm.plugin.trafficmonitor.TrafficClickFlowReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class a0 extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        Map map = TrafficClickFlowReceiver.f165368a;
        b0 b0Var = (b0) ((ConcurrentHashMap) map).get("Background");
        if (b0Var == null) {
            b0Var = new b0();
            ((ConcurrentHashMap) map).put("Background", b0Var);
        }
        b0Var.f21357a = "Background";
        b0Var.f21358b = System.currentTimeMillis();
        m2.j("MicroMsg.TrafficClickFlow", "Scene change, background[enter]", null);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        Map map = TrafficClickFlowReceiver.f165368a;
        if (((ConcurrentHashMap) map).containsKey("Background")) {
            b0 b0Var = (b0) ((ConcurrentHashMap) map).remove("Background");
            b0Var.f21359c = System.currentTimeMillis();
            Deque deque = TrafficClickFlowReceiver.f165369b;
            synchronized (deque) {
                ((ArrayDeque) deque).addLast(b0Var);
            }
        }
        m2.j("MicroMsg.TrafficClickFlow", "Scene change, background[exit]", null);
    }
}
