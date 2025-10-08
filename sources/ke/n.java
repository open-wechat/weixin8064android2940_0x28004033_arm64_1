package ke;

import com.tencent.ilink.auth.FaceExtVerifyType;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.a3;
import h21.j2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static int f288661d;

    /* renamed from: a, reason: collision with root package name */
    public static final n f288658a = new n();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f288659b = new AtomicInteger(FaceExtVerifyType.kFaceExtVerifyType_WxPay_End_VALUE);

    /* renamed from: c, reason: collision with root package name */
    public static final String f288660c = j2.a(a3.f181960a, h21.k0.a());

    /* renamed from: e, reason: collision with root package name */
    public static final LinkedList f288662e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public static final HashSet f288663f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public static final Object f288664g = new Object();

    public final void a(int i16, String url, HashMap requestHeader) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(requestHeader, "requestHeader");
        synchronized (f288664g) {
            int i17 = f288661d;
            if (i17 > 10) {
                f288662e.addLast(new k(i16, url, requestHeader));
                return;
            }
            f288661d = i17 + 1;
            CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
            cronetRequestParams.url = url;
            String strValueOf = String.valueOf(f288659b.incrementAndGet());
            cronetRequestParams.taskId = strValueOf;
            f288663f.add(strValueOf);
            cronetRequestParams.followRedirect = true;
            cronetRequestParams.method = "GET";
            cronetRequestParams.useHttp2 = true;
            cronetRequestParams.useQuic = true;
            cronetRequestParams.useMemoryCache = false;
            requestHeader.put("Accept-Encoding", "gzip,compress,br,deflate");
            requestHeader.put("User-Agent", f288660c);
            cronetRequestParams.makeRequestHeader(requestHeader);
            cronetRequestParams.taskType = 1;
            l lVar = new l(cronetRequestParams);
            String taskId = CronetLogic.startCronetHttpTask(cronetRequestParams, new m(lVar, i16, cronetRequestParams)).taskId;
            kotlin.jvm.internal.o.f(taskId, "taskId");
            lVar.f288643e = taskId;
            ((rd5.t0) rd5.t0.f344539d).j(lVar, 30000L);
        }
    }
}
