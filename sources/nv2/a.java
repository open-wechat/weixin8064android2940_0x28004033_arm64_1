package nv2;

import android.os.SystemClock;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a extends k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String activity) {
        o.g(activity, "activity");
        Set setEntrySet = b.f314802b.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            o.f(value, "<get-value>(...)");
            for (Map.Entry entry : ((Map) value).entrySet()) {
                if (((c) entry.getValue()).f314813j != 0) {
                    if (((c) entry.getValue()).f314812i) {
                        c cVar = (c) entry.getValue();
                        long j16 = cVar.f314811h;
                        boolean z16 = x8.f182599a;
                        cVar.f314811h = j16 + (SystemClock.elapsedRealtime() - ((c) entry.getValue()).f314813j);
                    } else {
                        c cVar2 = (c) entry.getValue();
                        long j17 = cVar2.f314811h;
                        boolean z17 = x8.f182599a;
                        cVar2.f314811h = j17 + ((SystemClock.elapsedRealtime() - ((c) entry.getValue()).f314813j) / 1000);
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String activity) {
        o.g(activity, "activity");
        Set setEntrySet = b.f314802b.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            o.f(value, "<get-value>(...)");
            for (Map.Entry entry : ((Map) value).entrySet()) {
                if (((c) entry.getValue()).f314813j != 0) {
                    c cVar = (c) entry.getValue();
                    boolean z16 = x8.f182599a;
                    cVar.f314813j = SystemClock.elapsedRealtime();
                }
            }
        }
    }
}
