package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class s implements c {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f383701d;

    /* renamed from: a, reason: collision with root package name */
    public static final s f383698a = new s();

    /* renamed from: b, reason: collision with root package name */
    public static final b f383699b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f383700c = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f383702e = new ConcurrentHashMap();

    public static final boolean a(b bVar, TransferRequestInfo requestInfo) {
        kotlin.jvm.internal.o.g(requestInfo, "requestInfo");
        if (bVar == null) {
            return false;
        }
        if (!(bVar.f383678a.length() > 0)) {
            return false;
        }
        if (requestInfo.f88501n) {
            if (!(bVar.f383679b.length() > 0)) {
                return false;
            }
        }
        return true;
    }
}
