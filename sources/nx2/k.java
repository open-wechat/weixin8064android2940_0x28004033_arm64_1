package nx2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Collection;
import java.util.Iterator;
import ph5.p0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f315098a;

    /* renamed from: b, reason: collision with root package name */
    public Collection f315099b;

    public k(int i16, Collection items, long j16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        items = (i17 & 2) != 0 ? p0.f327427d : items;
        kotlin.jvm.internal.o.g(items, "items");
        this.f315098a = i16;
        this.f315099b = items;
    }

    public final String a(String deviceId, String networkStatus, int i16) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        kotlin.jvm.internal.o.g(networkStatus, "networkStatus");
        StringBuilder sb6 = new StringBuilder("\n        <handofflist opcode=\"");
        sb6.append(this.f315098a);
        sb6.append("\" seq=\"<![CSEQ]>\" devicevirtualid=\"");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(deviceId.getBytes()));
        sb6.append("\" networkstatus=\"");
        String lowerCase = networkStatus.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        sb6.append(lowerCase);
        sb6.append("\" availablecount=\"");
        sb6.append(i16);
        sb6.append("\">\n        ");
        Iterator it = this.f315099b.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((HandOff) it.next()).build();
        }
        sb6.append(str);
        sb6.append("\n        </handofflist>\n        ");
        return n0.q0(sb6.toString()).toString();
    }
}
