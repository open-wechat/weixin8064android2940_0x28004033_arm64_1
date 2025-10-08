package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes14.dex */
public final class v implements com.tencent.wechat.aff.affroam.x0 {

    /* renamed from: c, reason: collision with root package name */
    public kh1.g f3508c;

    /* renamed from: d, reason: collision with root package name */
    public ih1.d f3509d;

    /* renamed from: e, reason: collision with root package name */
    public ExecutorService f3510e;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.w0 f3513h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f3514i;

    /* renamed from: a, reason: collision with root package name */
    public final String f3506a = "MicroMsg.CustomRoamDiskImpl";

    /* renamed from: b, reason: collision with root package name */
    public final String f3507b = "Roam-Custom-Pool";

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f3511f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f3512g = new ConcurrentHashMap();

    public final boolean a(Runnable runnable) {
        try {
            ExecutorService executorService = this.f3510e;
            if (executorService == null) {
                return true;
            }
            executorService.execute(runnable);
            return true;
        } catch (RejectedExecutionException e16) {
            m2.n(this.f3506a, e16, String.valueOf(runnable), new Object[0]);
            return false;
        }
    }
}
