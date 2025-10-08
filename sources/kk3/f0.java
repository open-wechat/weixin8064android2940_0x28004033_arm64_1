package kk3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f290928a = new f0();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f290929b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final String f290930c = "MicroMsg.MemLeakUtil";

    public final void a() {
        String str = f290930c;
        m2.j(str, "release panel ", null);
        ArrayList arrayList = f290929b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fk3.a aVar = (fk3.a) it.next();
            m2.j(str, "release panel " + aVar, null);
            aVar.f306169c.a();
        }
        arrayList.clear();
    }
}
