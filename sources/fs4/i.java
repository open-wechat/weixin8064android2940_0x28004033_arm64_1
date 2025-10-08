package fs4;

import com.tencent.mm.autogen.mmdata.rpt.IntelligentMsgConsumingTimeLogStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f233206a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static long f233207b;

    /* renamed from: c, reason: collision with root package name */
    public static long f233208c;

    /* renamed from: d, reason: collision with root package name */
    public static long f233209d;

    /* renamed from: e, reason: collision with root package name */
    public static long f233210e;

    /* renamed from: f, reason: collision with root package name */
    public static long f233211f;

    /* renamed from: g, reason: collision with root package name */
    public static long f233212g;

    /* renamed from: h, reason: collision with root package name */
    public static long f233213h;

    /* renamed from: i, reason: collision with root package name */
    public static long f233214i;

    /* renamed from: j, reason: collision with root package name */
    public static long f233215j;

    /* renamed from: k, reason: collision with root package name */
    public static long f233216k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f233217l;

    public final void a(int i16) {
        if (f233217l) {
            m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "report is done, no to do again", null);
            return;
        }
        f233217l = true;
        long j16 = f233210e;
        long j17 = j16 != 0 ? f233209d / j16 : 0L;
        long j18 = f233213h;
        long j19 = j18 != 0 ? f233212g / j18 : 0L;
        long j26 = f233216k;
        long j27 = j26 != 0 ? f233215j / j26 : 0L;
        long j28 = j16 + j26;
        m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "report >> clsTime: " + f233209d + ", clsNum: " + f233210e + ", ocrTime: " + f233212g + ", ocrNum: " + f233213h + ", clusterTime: " + f233215j + ", clusterNum: " + f233216k + ", action: " + i16 + ", clsAverTime: " + j17 + ", ocrAverTime: " + j19 + ", clusterAverTime:" + j27, null);
        if (f233207b != 0 && j28 != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - f233207b;
            m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "total struct >> startTime: " + f233207b + ", totalNum: " + j28 + ", time: " + jCurrentTimeMillis, null);
            IntelligentMsgConsumingTimeLogStruct intelligentMsgConsumingTimeLogStruct = new IntelligentMsgConsumingTimeLogStruct();
            intelligentMsgConsumingTimeLogStruct.f55698f = 0L;
            intelligentMsgConsumingTimeLogStruct.f55697e = jCurrentTimeMillis / j28;
            intelligentMsgConsumingTimeLogStruct.f55696d = j28;
            intelligentMsgConsumingTimeLogStruct.k();
        }
        IntelligentMsgConsumingTimeLogStruct intelligentMsgConsumingTimeLogStruct2 = new IntelligentMsgConsumingTimeLogStruct();
        intelligentMsgConsumingTimeLogStruct2.f55698f = 1L;
        intelligentMsgConsumingTimeLogStruct2.f55697e = j17;
        intelligentMsgConsumingTimeLogStruct2.f55696d = f233210e;
        intelligentMsgConsumingTimeLogStruct2.k();
        l lVar = l.f233240a;
        long j29 = j27;
        lVar.c(f233210e, j17, 1, i16);
        IntelligentMsgConsumingTimeLogStruct intelligentMsgConsumingTimeLogStruct3 = new IntelligentMsgConsumingTimeLogStruct();
        intelligentMsgConsumingTimeLogStruct3.f55698f = 2L;
        intelligentMsgConsumingTimeLogStruct3.f55697e = j19;
        intelligentMsgConsumingTimeLogStruct3.f55696d = f233213h;
        intelligentMsgConsumingTimeLogStruct3.k();
        lVar.c(f233213h, j19, 2, i16);
        IntelligentMsgConsumingTimeLogStruct intelligentMsgConsumingTimeLogStruct4 = new IntelligentMsgConsumingTimeLogStruct();
        intelligentMsgConsumingTimeLogStruct4.f55698f = 3L;
        intelligentMsgConsumingTimeLogStruct4.f55697e = j29;
        intelligentMsgConsumingTimeLogStruct4.f55696d = f233216k;
        intelligentMsgConsumingTimeLogStruct4.k();
        lVar.c(f233216k, j29, 3, i16);
    }

    public final void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "stopPerOCR >> startTimeStamp: " + f233211f + ", stopTimeStamp: " + jCurrentTimeMillis + ", before totalNum: " + f233213h + ", before totalTime: " + f233212g, null);
        long j16 = f233211f;
        if (jCurrentTimeMillis < j16) {
            m2.e("MicroMsg.ImageQueryConsumeTimeReporter", "stopPerOCR >> time error", null);
        } else {
            f233213h++;
            f233212g += jCurrentTimeMillis - j16;
        }
    }
}
