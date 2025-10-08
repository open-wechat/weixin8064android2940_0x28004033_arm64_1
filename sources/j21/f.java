package j21;

import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.live2.V2TXLivePremier;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.skyline.SkylineLogic;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f276188a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f276189b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f276190c = new LinkedHashMap(5, 0.7f, true);

    static {
        com.tencent.mm.sdk.platformtools.h.f182108a = a.f276178d;
    }

    public static final void b(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        LinkedHashMap linkedHashMap = f276190c;
        synchronized (linkedHashMap) {
        }
        zf5.j.d(CodecError.FLUSH_CODECEXCEPTION, new Object[]{runtime.f70470m});
    }

    public String a() {
        String strZ0;
        c cVar;
        LinkedList linkedList = new LinkedList();
        ICommLibReader iCommLibReader = p7.f71324a;
        linkedList.add(new oh5.l("weapp_lib_version_int", Integer.valueOf(iCommLibReader != null ? iCommLibReader.i() : -1)));
        if (iCommLibReader == null || (strZ0 = iCommLibReader.Z0()) == null) {
            strZ0 = Platform.UNKNOWN;
        }
        linkedList.add(new oh5.l("weapp_lib_version_str", strZ0));
        LinkedHashMap linkedHashMap = f276190c;
        synchronized (linkedHashMap) {
            if (linkedHashMap.size() > 0) {
                Iterator it = linkedHashMap.keySet().iterator();
                StringBuilder sb6 = new StringBuilder();
                while (true) {
                    Object next = it.next();
                    kotlin.jvm.internal.o.f(next, "next(...)");
                    cVar = (c) next;
                    if (!it.hasNext()) {
                        break;
                    }
                    sb6.append(cVar.f276180d);
                    sb6.append(',');
                }
                linkedList.add(new oh5.l("weapp_id", cVar.f276180d));
                linkedList.add(new oh5.l("weapp_name", cVar.f276181e));
                linkedList.add(new oh5.l("weapp_version", Integer.valueOf(cVar.f276183g)));
                linkedList.add(new oh5.l("weapp_service_type", Integer.valueOf(cVar.f276184h)));
                linkedList.add(new oh5.l("weapp_render_backend", Integer.valueOf(cVar.f276185i)));
                String string = sb6.toString();
                kotlin.jvm.internal.o.d(string);
                String strSubstring = string.substring(0, Math.max(n0.L(string, ',', 0, false, 6, null), 0));
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                if (!TextUtils.isEmpty(strSubstring)) {
                    linkedList.add(new oh5.l("weapp_other_ids", strSubstring));
                }
            }
        }
        String strVersion = SkylineLogic.version();
        kotlin.jvm.internal.o.f(strVersion, "version(...)");
        linkedList.add(new oh5.l("weapp_skyline_version", i0.r(strVersion, ";", "_", false)));
        linkedList.add(new oh5.l("liteav_version", V2TXLivePremier.getSDKVersionStr()));
        linkedList.add(new oh5.l("flutter_revision", qq2.h.b()));
        StringBuilder sb7 = new StringBuilder();
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            oh5.l lVar = (oh5.l) it5.next();
            String str = (String) lVar.f319907d;
            Object obj = lVar.f319908e;
            sb7.append(str);
            sb7.append(':');
            sb7.append(obj.toString());
            sb7.append(';');
        }
        String string2 = sb7.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }
}
