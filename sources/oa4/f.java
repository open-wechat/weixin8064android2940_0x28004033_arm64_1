package oa4;

import android.content.SharedPreferences;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import rd5.t0;
import wq4.jm3;

/* loaded from: classes9.dex */
public final class f implements g1 {

    /* renamed from: d */
    public final TinkerSyncResponse f317553d;

    /* renamed from: e */
    public final long f317554e;

    /* renamed from: f */
    public final HashMap f317555f;

    /* renamed from: g */
    public final HashMap f317556g;

    /* renamed from: h */
    public final HashMap f317557h;

    /* renamed from: i */
    public final String f317558i;

    /* renamed from: m */
    public volatile boolean f317559m;

    /* renamed from: n */
    public boolean f317560n;

    public f(TinkerSyncResponse response, long j16, HashMap patchDownLoadProgress, HashMap isDelatMakeFinish, HashMap patchId2FileNameProgress) {
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(patchDownLoadProgress, "patchDownLoadProgress");
        kotlin.jvm.internal.o.g(isDelatMakeFinish, "isDelatMakeFinish");
        kotlin.jvm.internal.o.g(patchId2FileNameProgress, "patchId2FileNameProgress");
        this.f317553d = response;
        this.f317554e = j16;
        this.f317555f = patchDownLoadProgress;
        this.f317556g = isDelatMakeFinish;
        this.f317557h = patchId2FileNameProgress;
        this.f317558i = "MicroMsg.Updater.DownloadCallbackListener";
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        m2.j(this.f317558i, "onTaskFailed cdnUrl:" + this.f317553d.f133942h + " downloadId:" + this.f317554e + " id:" + j16 + " errCode:" + i16 + " hasChangeUrl:" + z16, null);
        if (this.f317554e == j16) {
            ql3.f.INSTANCE.idkeyStat(1429L, 13L, 1L, false);
            r0.i().s(this);
            ((t0) t0.f344539d).B(new a(this));
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) throws Throwable {
        Integer num;
        m2.j(this.f317558i, "onTaskFinished cdnUrl:" + this.f317553d.f133942h + " downloadId:" + this.f317554e + " id:" + j16 + " hasChangeUrl:" + z16 + " savedFilePath:" + str, null);
        if (this.f317554e == j16) {
            TinkerSyncResponse tinkerSyncResponse = this.f317553d;
            if (tinkerSyncResponse != null && (num = tinkerSyncResponse.f133940f) != null && num.intValue() == 4 && str != null) {
                jm3 jm3VarK = ly2.e.k();
                if (jm3VarK == null) {
                    jm3VarK = new jm3();
                }
                if (!x8.K0(this.f317553d.f133942h) && !x8.K0(jm3VarK.f402533e) && this.f317553d.f133942h.equals(jm3VarK.f402533e)) {
                    m2.j(this.f317558i, "HdiffApk onDownloadFinish, funck is equals, response.cdnUrl: " + this.f317553d.f133942h + ", status.cdnUrl = " + jm3VarK.f402533e, null);
                }
                jm3VarK.f402535g = "3";
                jm3VarK.f402537i = System.currentTimeMillis();
                ly2.e.s(jm3VarK);
            }
            r0.i().s(this);
            ((t0) t0.f344539d).B(b.f317545d);
            if (str != null) {
                x xVar = x.f317587a;
                TinkerSyncResponse response = this.f317553d;
                kotlin.jvm.internal.o.g(response, "response");
                m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "onDownloadFinish savePath:".concat(str), null);
                Integer num2 = response.f133940f;
                if (num2 != null && num2.intValue() == 3) {
                    ql3.f.INSTANCE.idkeyStat(1429L, 8L, 1L, false);
                    ((t0) t0.f344539d).h(new m(response, str), "Updater");
                    return;
                }
                Integer num3 = response.f133940f;
                if (num3 != null && num3.intValue() == 4) {
                    r6 r6Var = new r6(z7.a(str));
                    f fVar = x.f317591e;
                    if (fVar == null) {
                        kotlin.jvm.internal.o.o("downloadCallbackListener");
                        throw null;
                    }
                    if (fVar == null) {
                        kotlin.jvm.internal.o.o("downloadCallbackListener");
                        throw null;
                    }
                    fVar.f317560n = true;
                    xVar.e(r6Var, j16, response);
                    return;
                }
                Integer num4 = response.f133940f;
                if (num4 != null && num4.intValue() == 2) {
                    ql3.f.INSTANCE.idkeyStat(1429L, 9L, 1L, false);
                    ky2.i iVar = new ky2.i(vj0.a.f383343c, response.f133949r);
                    SharedPreferences sharedPreferencesB = iVar.b();
                    String strA = iVar.a(5);
                    if (sharedPreferencesB.contains(strA)) {
                        iVar.c(5, System.currentTimeMillis() - sharedPreferencesB.getLong(strA, 0L));
                        sharedPreferencesB.edit().remove(strA).commit();
                    }
                    if (!w6.k(str)) {
                        m2.e("MicroMsg.Updater.ManualUpdaterProcessor", "HOT PATCH !fileExists ", null);
                        return;
                    }
                    DataInputStream dataInputStream = new DataInputStream(new FileInputStream(new File(str)));
                    try {
                        long j17 = dataInputStream.readLong();
                        ai5.b.a(dataInputStream, null);
                        if (!(j17 == 96093072812398L)) {
                            xVar.a(str, response);
                            return;
                        }
                        ((la4.o) ((ma4.e) n0.c(ma4.e.class))).fa();
                        String strI = ly2.e.i(a3.f181960a);
                        r7 r7Var = q7.f199827a;
                        r6 r6VarI0 = vj0.b.i0("TPCFile");
                        z7 z7VarA = z7.a(str);
                        String str2 = z7VarA.f199965f;
                        if (str2 != null) {
                            String strK = e8.k(str2, false, false);
                            if (!z7VarA.f199965f.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        String strSubstring = z7VarA.f199965f;
                        int iLastIndexOf = strSubstring.lastIndexOf("/");
                        if (iLastIndexOf >= 0) {
                            strSubstring = strSubstring.substring(iLastIndexOf + 1);
                        }
                        r6 r6Var2 = new r6(r6VarI0, strSubstring);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        kotlin.jvm.internal.o.d(strI);
                        String strO = r6Var2.o();
                        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                        ((t0) t0.f344539d).p(new v(strI, str, strO, new n(response, jCurrentTimeMillis, r6Var2)));
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            ai5.b.a(dataInputStream, th6);
                            throw th7;
                        }
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
        m2.j(this.f317558i, "onTaskMd5Checking cdnUrl:" + this.f317553d.f133942h + " downloadId:" + this.f317554e + " id:" + j16, null);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String url, long j17, long j18) {
        kotlin.jvm.internal.o.g(url, "url");
        m2.j(this.f317558i, "onTaskProgressChanged cdnUrl:" + this.f317553d.f133942h + " downloadId:" + this.f317554e + " id:" + j16 + " revcLeng:" + j17 + " totalLen:" + j18, null);
        if (this.f317554e == j16) {
            ((t0) t0.f344539d).B(new c(j17, j18));
        }
        if (this.f317553d.e() == 4) {
            this.f317555f.put(Long.valueOf(j16), Long.valueOf(j17));
            String str = (String) this.f317557h.get(Long.valueOf(j16));
            try {
                kotlin.jvm.internal.o.d(str);
                r6 r6Var = new r6(z7.a(str));
                String str2 = this.f317558i;
                StringBuilder sb6 = new StringBuilder("onTaskProgressChanged = filePath = ");
                sb6.append(str);
                sb6.append("\uff0c is file exist = ");
                sb6.append(r6Var.m());
                sb6.append("\uff0c \u957f\u5ea6 ");
                sb6.append(r6Var.z());
                sb6.append(", recvLen = ");
                long j19 = 1024;
                sb6.append((j17 / j19) / j19);
                sb6.append("MB");
                m2.j(str2, sb6.toString(), null);
                long j26 = 2;
                if (j18 > fy2.a.f234069a * j26) {
                    fy2.a.f234069a = j18 / j26;
                }
                if (this.f317559m || j17 <= fy2.a.f234069a || !r6Var.m()) {
                    return;
                }
                this.f317559m = true;
                this.f317556g.put(str, Boolean.FALSE);
                fy2.a.a(r6Var.o(), new d(this, str, r6Var, j16));
            } catch (Exception e16) {
                m2.j(this.f317558i, "onTaskProgressChanged = filePath = " + str + "\uff0c is file exist = " + e16, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        m2.j(this.f317558i, "onTaskResumed cdnUrl:" + this.f317553d.f133942h + " downloadId:" + this.f317554e + " id:" + j16, null);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        m2.j(this.f317558i, "onTaskPaused cdnUrl:" + this.f317553d.f133942h + " downloadId:" + this.f317554e + " id:" + j16, null);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        String str2 = this.f317558i;
        StringBuilder sb6 = new StringBuilder("onTaskStarted cdnUrl:");
        sb6.append(this.f317553d.f133942h);
        sb6.append(" downloadId:");
        sb6.append(this.f317554e);
        sb6.append(" id:");
        sb6.append(j16);
        sb6.append(" savedFilePath:");
        sb6.append(str == null ? "" : str);
        m2.j(str2, sb6.toString(), null);
        if (this.f317554e == j16) {
            ql3.f.INSTANCE.idkeyStat(1429L, 12L, 1L, false);
            ((t0) t0.f344539d).B(e.f317552d);
        }
        m2.j(this.f317558i, "HdiffApk, onTaskStarted taskId: savedFilePath = " + str, null);
        if (this.f317553d.e() != 4 || str == null) {
            return;
        }
        this.f317557h.put(Long.valueOf(j16), str);
        this.f317555f.put(Long.valueOf(j16), Long.valueOf(Long.parseLong("0")));
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        StringBuilder sb6 = new StringBuilder("onTaskRemoved cdnUrl:");
        TinkerSyncResponse tinkerSyncResponse = this.f317553d;
        sb6.append(tinkerSyncResponse.f133942h);
        sb6.append(" downloadId:");
        long j17 = this.f317554e;
        sb6.append(j17);
        sb6.append(" id:");
        sb6.append(j16);
        m2.j(this.f317558i, sb6.toString(), null);
        if (j17 == j16) {
            r0.i().s(this);
            Integer packageType = tinkerSyncResponse.f133940f;
            kotlin.jvm.internal.o.f(packageType, "packageType");
            fy2.f.i(10, packageType.intValue(), 102);
        }
    }
}
