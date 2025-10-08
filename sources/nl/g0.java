package nl;

import bv4.n0;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.k3;
import com.tencent.mm.app.x3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import ti1.q0;

/* loaded from: classes6.dex */
public final class g0 {

    /* renamed from: a */
    public static final g0 f312543a = new g0();

    /* renamed from: b */
    public static final oh5.g f312544b = oh5.h.a(e0.f312538d);

    public static final void e(String tag, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        m2.j("MiroMsg.proc.ProcLifeTracker", "noteReportedPid: " + i16 + ", tag=" + tag, null);
        List listI = ph5.c0.i("exception", MMBugReportContents.f50574c);
        String lowerCase = tag.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        if (listI.contains(lowerCase)) {
            x3.a(new k3(new f0(System.currentTimeMillis(), i16)));
        } else {
            m2.j("MiroMsg.proc.ProcLifeTracker", "skip, not crashing tag", null);
        }
    }

    public final r4 a() {
        return ((q0) ((co4.q) n0.c(co4.q.class))).fa();
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        try {
            byte[] bArrJ = a().j("def_proc_life_killed_pid");
            if (bArrJ != null) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrJ);
                while (byteBufferWrap.remaining() >= 4) {
                    arrayList.add(Integer.valueOf(byteBufferWrap.getInt()));
                }
            }
        } catch (Exception e16) {
            m2.n("MiroMsg.proc.ProcLifeTracker", e16, "loadKilledPidList err", new Object[0]);
        }
        return ph5.n0.Q0(arrayList);
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        try {
            byte[] bArrJ = a().j("def_proc_life_report_pid");
            if (bArrJ != null) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrJ);
                while (byteBufferWrap.remaining() >= 4) {
                    arrayList.add(Integer.valueOf(byteBufferWrap.getInt()));
                }
            }
        } catch (Exception e16) {
            m2.n("MiroMsg.proc.ProcLifeTracker", e16, "loadReportPidList err", new Object[0]);
        }
        return ph5.n0.Q0(arrayList);
    }

    public final void d(List pidList) {
        kotlin.jvm.internal.o.g(pidList, "pidList");
        ((Set) ((oh5.n) f312544b).getValue()).addAll(pidList);
        List listT0 = ph5.n0.T0(b());
        Iterator it = pidList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ArrayList arrayList = (ArrayList) listT0;
            if (!arrayList.contains(Integer.valueOf(iIntValue))) {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
        m2.s("MiroMsg.proc.ProcLifeTracker", "#markKillProcess: " + pidList, null);
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((ArrayList) listT0).size() * 4);
            Iterator it5 = ((ArrayList) listT0).iterator();
            while (it5.hasNext()) {
                byteBufferAllocate.putInt(((Number) it5.next()).intValue());
            }
            a().D("def_proc_life_killed_pid", byteBufferAllocate.array());
        } catch (Exception e16) {
            m2.n("MiroMsg.proc.ProcLifeTracker", e16, "markKillProcess err", new Object[0]);
        }
    }
}
