package mt3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b1 {

    /* renamed from: a */
    public final String f306639a;

    /* renamed from: b */
    public int f306640b = 0;

    /* renamed from: c */
    public int f306641c = 0;

    /* renamed from: d */
    public long f306642d = 0;

    /* renamed from: e */
    public long f306643e = 0;

    /* renamed from: f */
    public int f306644f = 0;

    /* renamed from: g */
    public int f306645g = 0;

    /* renamed from: h */
    public int f306646h = 0;

    /* renamed from: i */
    public nt3.b f306647i = new nt3.b();

    /* renamed from: j */
    public final LinkedList f306648j = new LinkedList();

    /* renamed from: k */
    public long f306649k = 0;

    /* renamed from: l */
    public long f306650l = 0;

    /* renamed from: m */
    public long f306651m;

    public b1(String str) {
        this.f306639a = "MicroMsg.SnsAdVideoStatistic";
        this.f306639a = "MicroMsg.SnsAdVideoStatistic:" + str;
    }

    public synchronized void a() {
        SnsMethodCalculate.markStartTimeMs("calcPauseTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        long j16 = this.f306650l;
        if (j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("calcPauseTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        this.f306650l = 0L;
        nt3.b bVar = this.f306647i;
        if (bVar != null) {
            bVar.f314654h += jElapsedRealtime;
            m2.j(this.f306639a, "calcPauseTime, thisPauseTime=" + jElapsedRealtime + ", total=" + this.f306647i.f314654h, null);
        }
        SnsMethodCalculate.markEndTimeMs("calcPauseTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        boolean z16 = x8.f182599a;
        this.f306649k = SystemClock.elapsedRealtime();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        long j16 = this.f306649k;
        if (j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
            return;
        }
        boolean z16 = x8.f182599a;
        this.f306643e += SystemClock.elapsedRealtime() - j16;
        this.f306649k = 0L;
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
    }

    public synchronized String d() {
        int iElapsedRealtime;
        String string;
        SnsMethodCalculate.markStartTimeMs("pullXml", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        long j16 = this.f306642d;
        if (j16 == 0) {
            iElapsedRealtime = 0;
        } else {
            boolean z16 = x8.f182599a;
            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j16);
        }
        this.f306641c = iElapsedRealtime;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<viewinfo>");
        stringBuffer.append("<downloadstatus>");
        stringBuffer.append(this.f306640b);
        stringBuffer.append("</downloadstatus>");
        stringBuffer.append("<staytotaltime>");
        stringBuffer.append(this.f306641c);
        stringBuffer.append("</staytotaltime>");
        LinkedList linkedList = this.f306648j;
        stringBuffer.append(String.format("<playitemlist count=\"%d\">", Integer.valueOf(linkedList.size())));
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            nt3.b bVar = (nt3.b) linkedList.get(i16);
            stringBuffer.append("<playitem>");
            stringBuffer.append(String.format("<playcount>%d</playcount>", Integer.valueOf(bVar.f314648b)));
            stringBuffer.append(String.format("<playtotaltime>%d</playtotaltime>", Integer.valueOf(bVar.f314649c)));
            stringBuffer.append(String.format("<videototaltime>%d</videototaltime>", Integer.valueOf(bVar.f314650d * 1000)));
            stringBuffer.append(String.format("<playmode>%d</playmode>", Integer.valueOf(bVar.f314651e)));
            stringBuffer.append(String.format("<playorientation>%d</playorientation>", Integer.valueOf(bVar.f314652f)));
            stringBuffer.append("</playitem>");
            u1.a(120, bVar.f314648b);
            u1.a(19, bVar.f314649c);
        }
        stringBuffer.append("</playitemlist>");
        stringBuffer.append("</viewinfo>");
        string = stringBuffer.toString();
        m2.j(this.f306639a, "xml " + string, null);
        SnsMethodCalculate.markEndTimeMs("pullXml", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        return string;
    }

    public synchronized void e(int i16) {
        int iElapsedRealtime;
        SnsMethodCalculate.markStartTimeMs("pushPlayItem", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        nt3.b bVar = this.f306647i;
        if (bVar.f314649c <= 0) {
            long j16 = bVar.f314653g;
            if (j16 == 0) {
                iElapsedRealtime = 0;
            } else {
                boolean z16 = x8.f182599a;
                iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j16);
            }
            bVar.f314649c = iElapsedRealtime;
            a();
            String str = this.f306639a;
            StringBuilder sb6 = new StringBuilder("endPlay, playTotaltime=");
            sb6.append(this.f306647i.f314649c);
            sb6.append(", pauseTotalTime=");
            sb6.append(this.f306647i.f314654h);
            sb6.append(", playTime=");
            sb6.append(r0.f314649c - this.f306647i.f314654h);
            m2.j(str, sb6.toString(), null);
            nt3.b bVar2 = this.f306647i;
            int i17 = bVar2.f314649c;
            long j17 = bVar2.f314654h;
            if (i17 - j17 > 0) {
                bVar2.f314649c = (int) (i17 - j17);
            }
        }
        if (i16 != 0) {
            this.f306647i.f314650d = i16;
        }
        m2.j(this.f306639a, "pushplayitem duration " + this.f306647i.f314649c + " " + this.f306647i.f314652f, null);
        this.f306648j.add(this.f306647i);
        this.f306647i = new nt3.b();
        SnsMethodCalculate.markEndTimeMs("pushPlayItem", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("settlePlayitemsStatistics", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        this.f306644f = 0;
        this.f306645g = 0;
        this.f306646h = 0;
        LinkedList linkedList = this.f306648j;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            nt3.b bVar = (nt3.b) it.next();
            this.f306644f += bVar.f314647a;
            this.f306645g += bVar.f314648b;
            this.f306646h += bVar.f314649c;
        }
        nt3.b bVar2 = this.f306647i;
        if (bVar2 != null && !linkedList.contains(bVar2)) {
            int i16 = this.f306644f;
            nt3.b bVar3 = this.f306647i;
            this.f306644f = i16 + bVar3.f314647a;
            this.f306645g += bVar3.f314648b;
            this.f306646h += bVar3.f314649c;
        }
        SnsMethodCalculate.markEndTimeMs("settlePlayitemsStatistics", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
    }
}
