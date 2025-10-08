package r61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import ph5.p0;

/* loaded from: classes8.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final u[] f342800a = {new u(k.f342777g, 3), new u(k.f342775e, 3), new u(k.f342776f, 1)};

    public List a(long j16) {
        long j17;
        u[] uVarArr;
        long j18;
        List list;
        long j19;
        LinkedList linkedList = new LinkedList();
        u[] uVarArr2 = this.f342800a;
        int length = uVarArr2.length;
        long j26 = 0;
        int i16 = 0;
        long j27 = 0;
        while (i16 < length) {
            u uVar = uVarArr2[i16];
            synchronized (uVar.f342798c) {
                j17 = uVar.f342799d;
            }
            long length2 = j16 - j27;
            synchronized (uVar.f342798c) {
                if (uVar.f342798c.isEmpty()) {
                    list = p0.f327427d;
                    uVarArr = uVarArr2;
                    j18 = j26;
                } else {
                    if (length2 < j26) {
                        length2 = ((x) uVar.f342798c.peekFirst()).f342808c.length();
                    }
                    LinkedList linkedList2 = new LinkedList();
                    long length3 = length2;
                    while (!uVar.f342798c.isEmpty() && length3 > 0) {
                        Object objPollFirst = uVar.f342798c.pollFirst();
                        ((x) objPollFirst).f342812g++;
                        length3 -= r5.f342808c.length();
                        linkedList2.addLast(objPollFirst);
                        uVarArr2 = uVarArr2;
                    }
                    uVarArr = uVarArr2;
                    long j28 = uVar.f342799d - (length2 - length3);
                    uVar.f342799d = j28;
                    if (j28 < 0) {
                        m2.e("MicroMsg.AppBrand.JsApiOperateRealtimeReport.RealtimeReportQueue.BufferQueue", '[' + uVar.f342796a.name() + "] poll(" + length2 + ") final bytesCount becomes minus", null);
                        j18 = 0;
                        uVar.f342799d = 0L;
                    } else {
                        j18 = 0;
                    }
                    list = linkedList2;
                }
            }
            linkedList.addAll(list);
            synchronized (uVar.f342798c) {
                j19 = uVar.f342799d;
            }
            j27 += j17 - j19;
            i16++;
            uVarArr2 = uVarArr;
            j26 = j18;
        }
        return linkedList;
    }

    public boolean b(x entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        for (u uVar : this.f342800a) {
            if (uVar.f342796a == entry.f342809d) {
                if (entry.f342812g <= uVar.f342797b) {
                    synchronized (uVar.f342798c) {
                        uVar.f342798c.addLast(entry);
                        uVar.f342799d += entry.f342808c.length();
                    }
                    return true;
                }
                m2.e("MicroMsg.AppBrand.JsApiOperateRealtimeReport.RealtimeReportQueue.BufferQueue", "push reach TryCountLimit priority[" + uVar.f342796a.name() + "], entry[" + entry.f342811f + ", " + entry.f342806a + ", " + entry.f342807b + ']', null);
                return false;
            }
        }
        return false;
    }
}
