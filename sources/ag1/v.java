package ag1;

import android.util.Pair;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f3105f;

    public v(x xVar, String str, String str2) {
        this.f3105f = xVar;
        this.f3103d = str;
        this.f3104e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f3105f.f3114i) {
            x xVar = this.f3105f;
            if (xVar.f3106a) {
                m2.e("MicroMsg.BackupRecoverMerger", "startMergeImpl cancel, msgDataId[%s], transferMsgList[%d], totalMsgList[%d], transferSessions[%d], totalSession[%d]", this.f3103d, Long.valueOf(xVar.f3113h), Long.valueOf(this.f3105f.f3112g), Integer.valueOf(this.f3105f.f3110e.size()), Integer.valueOf(this.f3105f.f3111f));
                if (!this.f3105f.f3107b) {
                    this.f3105f.f3107b = true;
                    ig1.e.a(this.f3105f.f3124s, true);
                    x xVar2 = this.f3105f;
                    x.a(xVar2, xVar2.f3131z, xVar2.A);
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    String str = zf1.l.n(this.f3103d) + this.f3103d;
                    PString pString = new PString();
                    PBool pBool = new PBool();
                    Pair pair = new Pair(new PLong(-1L), new PLong(-1L));
                    this.f3105f.f3123r = x.b(r5, str, r5.f3124s, pair, this.f3104e, pString, pBool);
                    hh1.q.f261632a.d(pString.value);
                    m2.j("MicroMsg.BackupRecoverMerger", "recoverMsgLists, sessionName = " + pString + ", mMsgListMsgCount = " + this.f3105f.f3123r, null);
                    try {
                        x xVar3 = this.f3105f;
                        long j16 = xVar3.f3123r;
                        xVar3.f3117l += j16 > 0 ? j16 : 0L;
                        int size = xVar3.f3110e.size();
                        x xVar4 = this.f3105f;
                        xVar4.f3110e.add((String) xVar4.f3109d.get(this.f3103d));
                        this.f3105f.f3113h++;
                        this.f3105f.f3115j.e().f444539a = 26;
                        boolean z16 = x8.f182599a;
                        zf1.g gVarE = this.f3105f.f3115j.e();
                        long j17 = this.f3105f.f3113h;
                        x xVar5 = this.f3105f;
                        gVarE.f444542d = (int) (j17 > xVar5.f3112g ? 100L : (xVar5.f3113h * 100) / this.f3105f.f3112g);
                        this.f3105f.i(26);
                        if (this.f3105f.f3110e.size() > size) {
                            x xVar6 = this.f3105f;
                            xVar6.f3121p.f52675g = xVar6.f3110e.size();
                            x xVar7 = this.f3105f;
                            xVar7.f3120o.A("MMKV_BACKUP_ERROR_CACHE", xVar7.f3121p.m());
                        }
                    } catch (Exception unused) {
                    }
                    m2.j("MicroMsg.BackupRecoverMerger", "transferMsgList = " + this.f3105f.f3113h + ", totalMsgList = " + this.f3105f.f3112g, null);
                    m2.j("MicroMsg.BackupRecoverMerger", "startMergeImpl msgDataId[%s] merge finish, transferMsgList[%d], transferSessions[%d], msgListMsgCount:%d, receiveMsgCount:%d, costTime:%d", this.f3103d, Long.valueOf(this.f3105f.f3113h), Integer.valueOf(this.f3105f.f3110e.size()), Long.valueOf(this.f3105f.f3123r), Long.valueOf(this.f3105f.f3117l), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } finally {
                    try {
                        x xVar8 = this.f3105f;
                        long j18 = xVar8.f3123r;
                        xVar8.f3117l += j18 > 0 ? j18 : 0L;
                        int size2 = xVar8.f3110e.size();
                        x xVar9 = this.f3105f;
                        xVar9.f3110e.add((String) xVar9.f3109d.get(this.f3103d));
                        this.f3105f.f3113h++;
                        this.f3105f.f3115j.e().f444539a = 26;
                        boolean z17 = x8.f182599a;
                        zf1.g gVarE2 = this.f3105f.f3115j.e();
                        long j19 = this.f3105f.f3113h;
                        x xVar10 = this.f3105f;
                        gVarE2.f444542d = (int) (j19 > xVar10.f3112g ? 100L : (xVar10.f3113h * 100) / this.f3105f.f3112g);
                        this.f3105f.i(26);
                        if (this.f3105f.f3110e.size() > size2) {
                            x xVar11 = this.f3105f;
                            xVar11.f3121p.f52675g = xVar11.f3110e.size();
                            x xVar12 = this.f3105f;
                            xVar12.f3120o.A("MMKV_BACKUP_ERROR_CACHE", xVar12.f3121p.m());
                        }
                    } catch (Exception unused2) {
                    }
                    m2.j("MicroMsg.BackupRecoverMerger", "transferMsgList = " + this.f3105f.f3113h + ", totalMsgList = " + this.f3105f.f3112g, null);
                    m2.j("MicroMsg.BackupRecoverMerger", "startMergeImpl msgDataId[%s] merge finish, transferMsgList[%d], transferSessions[%d], msgListMsgCount:%d, receiveMsgCount:%d, costTime:%d", this.f3103d, Long.valueOf(this.f3105f.f3113h), Integer.valueOf(this.f3105f.f3110e.size()), Long.valueOf(this.f3105f.f3123r), Long.valueOf(this.f3105f.f3117l), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupRecoverMerger", e16, "startMergeImpl msgDataId[%s] error", this.f3103d);
                if (vs4.c.a()) {
                    throw e16;
                }
            }
        }
    }
}
