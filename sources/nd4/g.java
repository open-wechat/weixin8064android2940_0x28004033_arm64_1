package nd4;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import com.tencent.matrix.util.PssInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes11.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f310412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f310413e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Continuation continuation) {
        super(2, continuation);
        this.f310413e = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f310413e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        int i16;
        long jD;
        int iA;
        Double dValueOf;
        double dDoubleValue;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f310412d;
        if (i17 != 0 && i17 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            i iVar = this.f310413e;
            y yVar = (y) iVar.f310419b.getValue();
            yVar.getClass();
            Intent intentRegisterReceiver = yVar.f310506a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            boolean z16 = iVar.f310430m;
            oh5.g gVar = iVar.f310419b;
            if (z16) {
                ((y) gVar.getValue()).getClass();
                Object systemService = a3.f181960a.getSystemService("batterymanager");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
                if (((BatteryManager) systemService).isCharging()) {
                    iVar.f310430m = false;
                }
            }
            ((y) gVar.getValue()).getClass();
            int intExtra = (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("temperature", 0) : 0) / 10;
            if (intExtra != Integer.MAX_VALUE && intExtra != Integer.MIN_VALUE) {
                ((ArrayList) iVar.f310427j).add(new Integer(intExtra));
            }
            ((y) gVar.getValue()).getClass();
            Iterator it = y.f310505b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i16 = Integer.MIN_VALUE;
                    break;
                }
                try {
                    FileInputStream fileInputStream = new FileInputStream(new File((String) it.next()));
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    inputStreamReader.close();
                    fileInputStream.close();
                    dValueOf = Double.valueOf(Double.parseDouble(line));
                } catch (NumberFormatException | Exception unused) {
                    dValueOf = null;
                }
                if (dValueOf != null) {
                    double dDoubleValue2 = dValueOf.doubleValue();
                    if (-30.0d <= dDoubleValue2 && dDoubleValue2 <= 250.0d) {
                        dDoubleValue = dValueOf.doubleValue();
                    } else {
                        double d16 = 1000;
                        double dDoubleValue3 = dValueOf.doubleValue() / d16;
                        dDoubleValue = ((-30.0d) > dDoubleValue3 ? 1 : ((-30.0d) == dDoubleValue3 ? 0 : -1)) <= 0 && (dDoubleValue3 > 250.0d ? 1 : (dDoubleValue3 == 250.0d ? 0 : -1)) <= 0 ? dValueOf.doubleValue() / d16 : 0.0d;
                    }
                    i16 = (int) dDoubleValue;
                }
            }
            if (i16 != Integer.MAX_VALUE && i16 != Integer.MIN_VALUE) {
                ((ArrayList) iVar.f310428k).add(new Integer(i16));
            }
            m2.j("MicroMsg.ProfilerMonitor", "startMonitor: currentTmp battery " + intExtra + " cpu " + i16, null);
            if (eo.e0.e() && (iA = (int) wi.h.a()) != -1) {
                ((ArrayList) iVar.f310429l).add(new Integer(iA));
                m2.j("MicroMsg.ProfilerMonitor", "startMonitor: currentTmp phone " + iA, null);
            }
            iVar.f310423f = (iVar.f310423f + PssInfo.f34526s.b().f34527d) / 2;
            int i18 = xk5.a.f424571f;
            jD = xk5.c.d(1, xk5.d.f424576h);
            this.f310412d = 1;
        } while (j1.c(jD, this) != aVar);
        return aVar;
    }
}
