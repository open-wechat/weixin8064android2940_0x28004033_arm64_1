package pk;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ok.l;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: e, reason: collision with root package name */
    public static e f327848e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f327849a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f327850b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f327851c;

    /* renamed from: d, reason: collision with root package name */
    public int f327852d;

    public e() {
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue(9);
        this.f327851c = new LinkedList();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        Object[] objArr = {Integer.valueOf(iAvailableProcessors)};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDownloadThreadPool", "getNormalCorePoolSize cpuCount:%d", objArr);
        int i17 = (iAvailableProcessors * 2) + 2;
        if (i17 > 8) {
            i17 = 8;
        } else if (i17 < 4) {
            i17 = 4;
        }
        this.f327852d = i17;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i17, 8, 120L, TimeUnit.SECONDS, priorityBlockingQueue, new l("AUDIO_DOWNLOAD_THREAD_POOL_GROUP", "audio_download_thread#"));
        this.f327850b = threadPoolExecutor;
        threadPoolExecutor.setMaximumPoolSize(8);
        m2.j("MicroMsg.Mix.AudioDownloadThreadPool", "new AudioThreadPool poolSize:%d", Integer.valueOf(i17));
    }

    public void a(int i16) {
        if (i16 > 8) {
            this.f327852d = 8;
        } else if (i16 < 4) {
            this.f327852d = 4;
        } else {
            this.f327852d = i16;
        }
        Object[] objArr = {Integer.valueOf(i16)};
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDownloadThreadPool", "setCorePoolSize poolSize:%d", objArr);
        this.f327850b.setCorePoolSize(i16);
    }
}
