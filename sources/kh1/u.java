package kh1;

import com.tencent.mm.sdk.platformtools.r4;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u f289499d = new u();

    public u() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        r4 r4VarE = r4.E("roam_backup_device_info", hh1.q.f261632a.c(), 1);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String[] strArrB = r4VarE.b();
        kotlin.jvm.internal.o.f(strArrB, "allKeys(...)");
        for (String str : strArrB) {
            ih1.d dVarB = ih1.d.f270020i.b(r4VarE.s(str));
            if (dVarB != null) {
                kotlin.jvm.internal.o.d(str);
                concurrentHashMap.put(str, dVarB);
            }
        }
        return concurrentHashMap;
    }
}
