package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f20283e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, long j16) {
        super(0);
        this.f20282d = str;
        this.f20283e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        u uVar = u.f20288a;
        String str = this.f20282d;
        MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = uVar.a(str);
        f0 f0Var2 = f0.f319900a;
        if (momentsVideoDownloadSourceStructA != null) {
            long j16 = this.f20283e;
            momentsVideoDownloadSourceStructA.f56338J = j16;
            momentsVideoDownloadSourceStructA.K = -1;
            m2.j("MicroMsg.SnsVideoDownloadReporter", "setSwitchSourceStartTimeStamp >> " + str + ", " + j16, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.SnsVideoDownloadReporter", "setSwitchSourceStartTimeStamp >> " + str + " but data is no find", null);
        }
        return f0Var2;
    }
}
