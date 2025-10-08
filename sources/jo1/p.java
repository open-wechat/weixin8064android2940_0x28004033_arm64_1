package jo1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.DatabaseUtils;
import vl1.n0;
import vl1.x;

/* loaded from: classes10.dex */
public class p implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f281597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f281598b;

    public p(q qVar, s sVar) {
        this.f281598b = qVar;
        this.f281597a = sVar;
    }

    @Override // vl1.n0
    public void a(boolean z16, long j16, int i16, int i17) {
        io1.v.a(null);
        this.f281597a.getClass();
        xl1.i iVarL = x.f384279a.l();
        iVarL.getClass();
        try {
            DatabaseUtils.longForQuery(iVarL.f424677d.r(), "SELECT sum(diskSpace) FROM (SELECT DISTINCT diskSpace, path FROM WxFileIndex3)", null);
        } catch (RuntimeException e16) {
            m2.n("MicroMsg.WxFileIndexStorage", e16, "Cannot get media summery.", new Object[0]);
        }
    }

    @Override // vl1.n0
    public void onProgress(long j16, long j17) {
        u uVar = this.f281598b.f281599f;
        boolean z16 = u.f281605i;
        uVar.getClass();
    }
}
