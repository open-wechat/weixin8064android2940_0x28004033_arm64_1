package xg1;

import com.tencent.mm.sdk.platformtools.m2;
import eo.l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f423384a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f423385b = new ArrayList();

    public final synchronized void a(String deviceId) {
        o.g(deviceId, "deviceId");
        m2.j("CustomDiskInitErrorCache", "clearError: deviceId=".concat(deviceId), null);
        ArrayList arrayList = f423385b;
        d dVar = new d(deviceId);
        o.g(arrayList, "<this>");
        int i16 = 0;
        int i17 = 0;
        while (i16 < arrayList.size()) {
            int i18 = i16 + 1;
            Object obj = arrayList.get(i16);
            if (((Boolean) dVar.invoke(obj)).booleanValue()) {
                i16 = i18;
            } else {
                arrayList.set(i17, obj);
                i16 = i18;
                i17++;
            }
        }
        arrayList.size();
        while (arrayList.size() > i17) {
            l.b(arrayList);
        }
    }

    public final synchronized void b(String deviceId, c errorType) {
        o.g(deviceId, "deviceId");
        o.g(errorType, "errorType");
        Object obj = null;
        m2.s("CustomDiskInitErrorCache", "markError: deviceId=" + deviceId + ", errorType=" + errorType, null);
        Iterator it = f423385b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (o.b(((b) next).f423375a, deviceId)) {
                obj = next;
                break;
            }
        }
        b bVar = (b) obj;
        if (bVar != null) {
            bVar.f423376b = errorType;
        } else {
            f423385b.add(new b(deviceId, errorType));
        }
    }
}
