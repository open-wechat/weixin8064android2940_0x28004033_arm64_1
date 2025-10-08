package bn0;

import android.hardware.camera2.CaptureResult;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final CaptureResult f17106a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f17107b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17108c;

    public b(CaptureResult result, String mCameraId, ArrayList arrayList) {
        o.g(result, "result");
        o.g(mCameraId, "mCameraId");
        this.f17106a = result;
        this.f17107b = arrayList;
        this.f17108c = o.b(mCameraId, "0") ? 1 : 2;
    }

    public final CaptureResult.Key a(String key) {
        Object next;
        String str;
        o.g(key, "key");
        ArrayList arrayList = this.f17107b;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            a aVar = (a) next;
            boolean z16 = false;
            if (o.b(aVar.f17101a, key)) {
                Integer num = aVar.f17102b;
                if (!(num != null && (num.intValue() & this.f17108c) == 0)) {
                    z16 = true;
                }
            }
            if (z16) {
                break;
            }
        }
        a aVar2 = (a) next;
        if (aVar2 == null || (str = aVar2.f17105e) == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1808118735:
                if (!str.equals("String")) {
                    return null;
                }
                String str2 = aVar2.f17103c;
                o.d(str2);
                return c.a(str2, String.class);
            case -672261858:
                if (!str.equals(DownloadSetting.TYPE_INTEGER)) {
                    return null;
                }
                String str3 = aVar2.f17103c;
                o.d(str3);
                return c.a(str3, Integer.TYPE);
            case 2086184:
                if (!str.equals("Byte")) {
                    return null;
                }
                String str4 = aVar2.f17103c;
                o.d(str4);
                return c.a(str4, Byte.TYPE);
            case 1729365000:
                if (!str.equals("Boolean")) {
                    return null;
                }
                String str5 = aVar2.f17103c;
                o.d(str5);
                return c.a(str5, Boolean.TYPE);
            default:
                return null;
        }
    }
}
