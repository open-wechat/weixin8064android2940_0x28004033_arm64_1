package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, int i16) {
        super(0);
        this.f20280d = str;
        this.f20281e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        u uVar = u.f20288a;
        String str = this.f20280d;
        MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = uVar.a(str);
        f0 f0Var2 = f0.f319900a;
        if (momentsVideoDownloadSourceStructA != null) {
            int i16 = this.f20281e;
            momentsVideoDownloadSourceStructA.K = i16;
            m2.j("MicroMsg.SnsVideoDownloadReporter", "setSwitchSourceDurationMS >> " + str + ", " + i16, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.SnsVideoDownloadReporter", "setSwitchSourceDurationMS >> " + str + " but data is no find", null);
        }
        return f0Var2;
    }
}
