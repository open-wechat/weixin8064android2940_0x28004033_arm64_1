package c75;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class h {
    public static final void a(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            long jA = fp.d.a();
            eVar.f20335c = jA;
            eVar.f20336d = jA - eVar.f20334b;
            m2.j("MicroMsg.EasyExposeTimeRecordListener", "updateTimeRecord: " + eVar, null);
        }
    }
}
