package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20273f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f20274g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(int i16, String str, String str2, String str3) {
        super(0);
        this.f20271d = i16;
        this.f20272e = str;
        this.f20273f = str2;
        this.f20274g = str3;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3 = f0.f319900a;
        int i16 = this.f20271d;
        String str = this.f20274g;
        String str2 = this.f20273f;
        String str3 = this.f20272e;
        if (i16 == 2) {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = u.f20288a.a(str3);
            if (momentsVideoDownloadSourceStructA != null) {
                momentsVideoDownloadSourceStructA.f56360y = momentsVideoDownloadSourceStructA.b("FullScreen_ReqFlag", str2, true);
                momentsVideoDownloadSourceStructA.A = momentsVideoDownloadSourceStructA.b("FullScreen_RespFlag", str, true);
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setFullScreenReqFlagAndRepFlag >> " + str3 + ", " + str2 + ", " + str, null);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setFullScreenReqFlagAndRepFlag >> " + str3 + ", " + str + ", " + str + " but data is no find", null);
            }
        } else {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA2 = u.f20288a.a(str3);
            if (momentsVideoDownloadSourceStructA2 != null) {
                String str4 = momentsVideoDownloadSourceStructA2.f56350o;
                momentsVideoDownloadSourceStructA2.f56350o = momentsVideoDownloadSourceStructA2.b("Preview_ReqFlag", str2, true);
                momentsVideoDownloadSourceStructA2.f56353r = momentsVideoDownloadSourceStructA2.b("Preview_RespFlag", str, true);
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewReqAndRespFlag >> " + str3 + ", " + str2 + ", " + str + ", " + str4, null);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewReqAndRespFlag >> " + str3 + "  >> is no have struct", null);
            }
        }
        return f0Var3;
    }
}
