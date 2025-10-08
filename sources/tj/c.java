package tj;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.analyse.DownloadAnalyse$AnalyseData;
import com.tencent.mm.analyse.DownloadAnalyse$DownloadIndicator;
import com.tencent.mm.autogen.mmdata.rpt.RepeatDownloadStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f364938a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f364939b = r4.G();

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f364941d = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final DownloadAnalyse$AnalyseData f364940c = new DownloadAnalyse$AnalyseData(new HashSet());

    public final void a(String taskID, CdnLogic.C2CDownloadResult result, int i16) {
        Object next;
        o.g(taskID, "taskID");
        o.g(result, "result");
        Iterator it = f364940c.f50540d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (o.b(((DownloadAnalyse$DownloadIndicator) next).f50542e, taskID)) {
                    break;
                }
            }
        }
        DownloadAnalyse$DownloadIndicator downloadAnalyse$DownloadIndicator = (DownloadAnalyse$DownloadIndicator) next;
        if (downloadAnalyse$DownloadIndicator == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        long j16 = downloadAnalyse$DownloadIndicator.f50541d;
        sb6.append(j16);
        sb6.append('-');
        String str = downloadAnalyse$DownloadIndicator.f50542e;
        sb6.append(str);
        String string = sb6.toString();
        HashSet hashSet = f364941d;
        if (hashSet.contains(string)) {
            return;
        }
        hashSet.add(string);
        long j17 = result.fileSize;
        downloadAnalyse$DownloadIndicator.f50546i = j17;
        downloadAnalyse$DownloadIndicator.f50548n = 0L;
        if (j17 > 0) {
            long j18 = downloadAnalyse$DownloadIndicator.f50547m;
            if (j18 > j17) {
                downloadAnalyse$DownloadIndicator.f50548n = result.recvedBytes;
            } else {
                long j19 = result.recvedBytes;
                if (j18 + j19 > j17) {
                    downloadAnalyse$DownloadIndicator.f50548n = (j18 + j19) - j17;
                }
            }
        }
        downloadAnalyse$DownloadIndicator.f50547m += result.recvedBytes;
        m2.j("MicroMsg.DownloadAnalyse", "stopDownload type:" + i16 + " receive:" + result.recvedBytes + " target:" + downloadAnalyse$DownloadIndicator, null);
        RepeatDownloadStruct repeatDownloadStruct = new RepeatDownloadStruct();
        repeatDownloadStruct.f57061d = j16;
        repeatDownloadStruct.f57062e = repeatDownloadStruct.b("taskID", str, true);
        repeatDownloadStruct.f57063f = repeatDownloadStruct.b("mediaID", downloadAnalyse$DownloadIndicator.f50544g, true);
        repeatDownloadStruct.f57066i = repeatDownloadStruct.b("snsID", downloadAnalyse$DownloadIndicator.f50543f, true);
        repeatDownloadStruct.f57068k = repeatDownloadStruct.b("downloadFlag", downloadAnalyse$DownloadIndicator.f50545h, true);
        repeatDownloadStruct.f57067j = (int) result.recvedBytes;
        repeatDownloadStruct.f57064g = downloadAnalyse$DownloadIndicator.f50548n;
        repeatDownloadStruct.f57069l = i16;
        repeatDownloadStruct.f57070m = downloadAnalyse$DownloadIndicator.f50551q;
        repeatDownloadStruct.f57071n = repeatDownloadStruct.b("url", downloadAnalyse$DownloadIndicator.f50552r, true);
        repeatDownloadStruct.k();
    }
}
