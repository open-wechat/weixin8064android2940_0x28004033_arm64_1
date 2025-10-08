package eu4;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.app.x;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.mmdata.rpt.SystemServiceHookStatusStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes8.dex */
public final class a implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f224061d = new a();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        o.g(msg, "msg");
        CopyOnWriteArrayList copyOnWriteArrayList = g.f224074c;
        if (copyOnWriteArrayList.size() > 100) {
            ArrayList arrayList = g.f224076e;
            arrayList.add(Long.valueOf(SystemClock.uptimeMillis()));
            if (arrayList.size() == 5) {
                if (((Number) n0.g0(arrayList)).longValue() - ((Number) n0.V(arrayList)).longValue() < g.f224077f) {
                    SystemServiceHookStatusStruct systemServiceHookStatusStruct = new SystemServiceHookStatusStruct();
                    systemServiceHookStatusStruct.f58107d = 0;
                    systemServiceHookStatusStruct.f58114k = systemServiceHookStatusStruct.b("ProcessName", z.f51272c, true);
                    systemServiceHookStatusStruct.f58115l = systemServiceHookStatusStruct.b("ErrStack", "too freq!; report 5 times in 2 seconds", true);
                    systemServiceHookStatusStruct.f58110g = systemServiceHookStatusStruct.b("CurrentActivity", x.INSTANCE.h(), true);
                    systemServiceHookStatusStruct.k();
                    m2.j(g.f224073b, "reportTooFrequency", null);
                }
                arrayList.clear();
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(copyOnWriteArrayList);
            copyOnWriteArrayList.clear();
            Iterator it = arrayList2.iterator();
            o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                o.f(next, "next(...)");
                SystemServiceHookStatusStruct systemServiceHookStatusStruct2 = (SystemServiceHookStatusStruct) next;
                int i16 = systemServiceHookStatusStruct2.f58107d;
                String strA = i16 == 0 ? z2.a(systemServiceHookStatusStruct2.f58115l) : i16 == 1 ? z2.a(systemServiceHookStatusStruct2.f58111h) : null;
                if (strA != null) {
                    HashMap map = g.f224075d;
                    SystemServiceHookStatusStruct systemServiceHookStatusStruct3 = (SystemServiceHookStatusStruct) map.get(strA);
                    if (systemServiceHookStatusStruct3 == null) {
                        map.put(strA, systemServiceHookStatusStruct2);
                    } else {
                        systemServiceHookStatusStruct3.f58113j = systemServiceHookStatusStruct3.b("MethodOffsetTime", systemServiceHookStatusStruct3.f58113j + ';' + systemServiceHookStatusStruct2.f58113j, true);
                        it.remove();
                    }
                }
            }
            g.f224075d.clear();
            m2.j(g.f224073b, "report\uff0csize = " + arrayList2.size(), null);
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                ((SystemServiceHookStatusStruct) it5.next()).k();
            }
            arrayList2.clear();
        }
        return false;
    }
}
