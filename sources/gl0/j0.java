package gl0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import gl0.g0;
import gl0.j0;
import java.util.Map;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes11.dex */
public final class j0 extends wg.f {

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f254108b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f254109c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f254110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context) {
        super(true);
        this.f254110d = context;
        oh5.i iVar = oh5.i.f319903d;
        this.f254108b = oh5.h.b(iVar, i0.f254105d);
        this.f254109c = oh5.h.b(iVar, h0.f254102d);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        try {
            context.registerReceiver(new BroadcastReceiver() { // from class: com.tencent.mm.matrix.battery.accumulate.ProcLifeAccMonitor$onInit$4$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    o.g(context2, "context");
                    o.g(intent, "intent");
                    String action = intent.getAction();
                    if (action != null) {
                        j0 j0Var = this.f64690a;
                        ((t0) t0.f344539d).g(new g0(j0Var, action));
                    }
                }
            }, intentFilter);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "registerReceiver failed: " + e16.getMessage(), null);
        }
    }

    @Override // wg.f, wg.g
    public boolean b(wg.c batteryState, int i16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        j(batteryState, "BatteryPowerChanged");
        return !this.f391855a;
    }

    @Override // wg.f, wg.g
    public boolean c(wg.c batteryState, String event) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        kotlin.jvm.internal.o.g(event, "event");
        j(batteryState, event);
        return super.c(batteryState, event);
    }

    public final Map h() {
        return (Map) this.f254109c.getValue();
    }

    public final boolean i() {
        return ((Boolean) this.f254108b.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(wg.c r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gl0.j0.j(wg.c, java.lang.String):void");
    }

    public final void k(String str, String str2, String str3, Map map) {
        oh5.l lVar;
        synchronized (h()) {
            if (h().containsKey(str2) && (lVar = (oh5.l) h().get(str2)) != null) {
                String str4 = (String) lVar.f319907d;
                if (kotlin.jvm.internal.o.b(str3, str4)) {
                    return;
                }
                zn.a.a(1, "battStateTrack", null, map, str, str2, str4 + ">>" + str3, String.valueOf((System.currentTimeMillis() - ((Number) lVar.f319908e).longValue()) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
            }
        }
    }
}
