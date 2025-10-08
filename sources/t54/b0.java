package t54;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import wk5.n0;

/* loaded from: classes9.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f361605d;

    /* renamed from: e */
    public final /* synthetic */ String f361606e;

    /* renamed from: f */
    public final /* synthetic */ boolean f361607f;

    public b0(String str, String str2, boolean z16) {
        this.f361605d = str;
        this.f361606e = str2;
        this.f361607f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map = c0.f361612b;
        String str = this.f361605d;
        String str2 = this.f361606e;
        boolean z16 = this.f361607f;
        synchronized (map) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (kotlin.jvm.internal.o.b(((r) entry.getValue()).f361650a, str)) {
                    if (((r) entry.getValue()).a().get() == null) {
                        arrayList.add(entry.getKey());
                    } else {
                        String str3 = ((r) entry.getValue()).f361651b;
                        if (str3 == null || n0.K(str3)) {
                            r rVar = (r) entry.getValue();
                            if (z16) {
                                if (!(rVar instanceof q) && rVar.a().get() != null) {
                                    Objects.toString(rVar.a().get());
                                    rVar.b();
                                }
                            } else if (rVar.a().get() != null) {
                                Objects.toString(rVar.a().get());
                                rVar.b();
                            }
                        } else if (str2 == null || n0.K(str2)) {
                            r rVar2 = (r) entry.getValue();
                            if (z16) {
                                if (!(rVar2 instanceof q) && rVar2.a().get() != null) {
                                    Objects.toString(rVar2.a().get());
                                    rVar2.b();
                                }
                            } else if (rVar2.a().get() != null) {
                                Objects.toString(rVar2.a().get());
                                rVar2.b();
                            }
                        } else if (kotlin.jvm.internal.o.b(((r) entry.getValue()).f361651b, str2)) {
                            r rVar3 = (r) entry.getValue();
                            if (z16) {
                                if (!(rVar3 instanceof q) && rVar3.a().get() != null) {
                                    Objects.toString(rVar3.a().get());
                                    rVar3.b();
                                }
                            } else if (rVar3.a().get() != null) {
                                Objects.toString(rVar3.a().get());
                                rVar3.b();
                            }
                        }
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c0.f361612b.remove(Integer.valueOf(((Number) it.next()).intValue()));
            }
        }
    }
}
