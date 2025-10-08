package com.tencent.mm.pluginsdk.model;

import com.google.android.gms.gcm.Task;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class p2 implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public String f179100d;

    /* renamed from: e, reason: collision with root package name */
    public String f179101e;

    /* renamed from: f, reason: collision with root package name */
    public String f179102f;

    /* renamed from: g, reason: collision with root package name */
    public String f179103g;

    /* renamed from: h, reason: collision with root package name */
    public int f179104h;

    /* renamed from: i, reason: collision with root package name */
    public int f179105i;

    /* renamed from: m, reason: collision with root package name */
    public String f179106m;

    /* renamed from: n, reason: collision with root package name */
    public VideoTransPara f179107n;

    /* renamed from: o, reason: collision with root package name */
    public ABAPrams f179108o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f179109p;

    /* renamed from: r, reason: collision with root package name */
    public int f179111r;

    /* renamed from: s, reason: collision with root package name */
    public int f179112s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f179113t;

    /* renamed from: x, reason: collision with root package name */
    public mu0.m f179117x;

    /* renamed from: q, reason: collision with root package name */
    public boolean f179110q = false;

    /* renamed from: u, reason: collision with root package name */
    public int f179114u = 0;

    /* renamed from: v, reason: collision with root package name */
    public boolean f179115v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f179116w = false;

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() throws Throwable {
        boolean z16;
        this.f179116w = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_c2c_fail_send_when_remuxing_fail, 1) == 1;
        synchronized (q2.f179120w) {
            z16 = !q2.f179119v.containsKey(this.f179100d);
        }
        if (!z16) {
            z16 = aw0.b3.g(this.f179100d) == null;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImportMultiVideo", "remuxing job has been removed, filename %s", this.f179100d);
            return true;
        }
        c();
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "onPostExecute", null);
        synchronized (q2.f179120w) {
            q2.f179119v.remove(this.f179100d);
        }
        if (this.f179113t) {
            String str = this.f179102f;
            if (this.f179105i == 2) {
                int iL = (int) (w6.l(str) / 1024);
                int[] iArr = {512, 1024, 2048, 5120, 8192, Task.EXTRAS_LIMIT_BYTES, 15360, 20480};
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                int iQ1 = x8.q1((Integer) ql3.f.u(iL, iArr, 247, 255));
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.idkeyStat(106L, iQ1, 1L, false);
                g0Var2.idkeyStat(106L, 246L, 1L, false);
            }
        } else {
            q2.i(this.f179102f, this.f179105i);
        }
        q2.g(this.f179113t, this.f179101e, this.f179102f);
        int i16 = this.f179114u;
        String str2 = this.f179101e;
        String str3 = this.f179102f;
        int i17 = this.f179104h;
        long jL = w6.l(str2);
        if (jL > 0) {
            long jL2 = w6.l(str3);
            int i18 = (int) ((100 * jL2) / jL);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "kv report video compression isNew[%d], oriSize[%d], remuxingSize[%d], compressionRatio[%d], bitrate[%d], preset[%d], retDuration[%d]", 1, Long.valueOf(jL), Long.valueOf(jL2), Integer.valueOf(i18), Integer.valueOf(i16), 0, Integer.valueOf(i17));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13432, 1, Long.valueOf(jL), Long.valueOf(jL2), Integer.valueOf(i18), Integer.valueOf(i16), 0, Integer.valueOf(i17));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImportMultiVideo", "file canot be empty", null);
        }
        aw0.g2.aa().fa(this.f179101e, this.f179102f, this.f179106m, "", "", this.f179105i == 1 ? 8 : 1, this.f179113t ? 1 : 3);
        fs4.d0.f233201a.j(this.f179106m, this.f179100d, this.f179104h * 1000, w6.l(this.f179101e), w6.l(this.f179102f), q2.c(this.f179105i), this.f179109p);
        if (!this.f179116w || this.f179113t) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "updateVideo", null);
            aw0.b3.Q(this.f179100d, this.f179104h);
            aw0.b3.N(this.f179100d);
        } else {
            aw0.b3.H(this.f179100d);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.p2.c():boolean");
    }
}
