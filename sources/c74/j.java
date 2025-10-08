package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20262e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i16, String str) {
        super(0);
        this.f20261d = i16;
        this.f20262e = str;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3 = f0.f319900a;
        int i16 = this.f20261d;
        String str = this.f20262e;
        if (i16 == 2) {
            u uVar = u.f20288a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = uVar.a(str);
            if (momentsVideoDownloadSourceStructA != null) {
                long j16 = momentsVideoDownloadSourceStructA.H;
                momentsVideoDownloadSourceStructA.C = 1;
                momentsVideoDownloadSourceStructA.I = jCurrentTimeMillis >= j16 ? (int) (jCurrentTimeMillis - j16) : 0;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setFullScreenIsDownLoadComplete >> " + str + ", " + jCurrentTimeMillis + ", " + j16, null);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setFullScreenIsDownLoadComplete >> " + str + " but data is no find", null);
            }
        } else {
            u uVar2 = u.f20288a;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA2 = uVar2.a(str);
            if (momentsVideoDownloadSourceStructA2 != null) {
                long j17 = momentsVideoDownloadSourceStructA2.F;
                momentsVideoDownloadSourceStructA2.G = jCurrentTimeMillis2 >= j17 ? (int) (jCurrentTimeMillis2 - j17) : 0;
                momentsVideoDownloadSourceStructA2.f56355t = 1;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewDownLoadFinish >> " + str + ", " + jCurrentTimeMillis2 + ", " + j17 + ", " + Thread.currentThread().getName(), null);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewDownLoadFinish >> " + str + "  >> is no have struct", null);
            }
        }
        return f0Var3;
    }
}
