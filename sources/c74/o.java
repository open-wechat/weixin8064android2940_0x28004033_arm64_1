package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f20277f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i16, String str, int i17) {
        super(0);
        this.f20275d = i16;
        this.f20276e = str;
        this.f20277f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3 = f0.f319900a;
        int i16 = this.f20275d;
        int i17 = this.f20277f;
        String str = this.f20276e;
        if (i16 == 2) {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = u.f20288a.a(str);
            if (momentsVideoDownloadSourceStructA != null) {
                momentsVideoDownloadSourceStructA.B = i17;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setFullScreenRespVideoFormat >> " + str + ", " + str, null);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setFullScreenRespVideoFormat >> " + str + " but data is no find", null);
            }
        } else {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA2 = u.f20288a.a(str);
            if (momentsVideoDownloadSourceStructA2 != null) {
                momentsVideoDownloadSourceStructA2.f56354s = i17;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewRespVideoFormat >> " + str + ", " + i17, null);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewRespVideoFormat >> " + str + "  >> is no have struct", null);
            }
        }
        return f0Var3;
    }
}
