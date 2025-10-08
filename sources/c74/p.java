package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20279e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(int i16, String str) {
        super(0);
        this.f20278d = i16;
        this.f20279e = str;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3 = f0.f319900a;
        int i16 = this.f20278d;
        String str = this.f20279e;
        if (i16 == 2) {
            u uVar = u.f20288a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = uVar.a(str);
            if (momentsVideoDownloadSourceStructA != null) {
                momentsVideoDownloadSourceStructA.H = jCurrentTimeMillis;
                momentsVideoDownloadSourceStructA.C = 0;
                momentsVideoDownloadSourceStructA.f56361z = 0;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setFullScreenStartToDownLoad >> " + str + ", " + jCurrentTimeMillis, null);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setFullScreenStartToDownLoad >> " + str + " but data is no find", null);
            }
        } else {
            u uVar2 = u.f20288a;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA2 = uVar2.a(str);
            if (momentsVideoDownloadSourceStructA2 != null) {
                momentsVideoDownloadSourceStructA2.F = jCurrentTimeMillis2;
                momentsVideoDownloadSourceStructA2.f56355t = 0;
                momentsVideoDownloadSourceStructA2.f56352q = 0;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewStartDownLoadTimeStamp >> " + str + ' ' + momentsVideoDownloadSourceStructA2.F + ' ' + Thread.currentThread(), null);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewStartDownLoadTimeStamp >> " + str + "  >> is no have struct", null);
            }
        }
        return f0Var3;
    }
}
