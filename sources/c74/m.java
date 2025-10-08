package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20269e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f20270f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i16, String str, Long l16) {
        super(0);
        this.f20268d = i16;
        this.f20269e = str;
        this.f20270f = l16;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3 = f0.f319900a;
        int i16 = this.f20268d;
        Long l16 = this.f20270f;
        String str = this.f20269e;
        if (i16 == 2) {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = u.f20288a.a(str);
            if (momentsVideoDownloadSourceStructA != null) {
                momentsVideoDownloadSourceStructA.D = l16 != null ? l16.longValue() : 0L;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setFullScreenReceiveLength >> " + str + ", " + l16, null);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setFullScreenReceiveLength >> " + str + " but data is no find", null);
            }
        } else {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA2 = u.f20288a.a(str);
            if (momentsVideoDownloadSourceStructA2 != null) {
                momentsVideoDownloadSourceStructA2.f56356u = l16 != null ? l16.longValue() : 0L;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewReceiverLength >> " + str + ", " + l16, null);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewReceiverLength >> " + str + "  >> is no have struct", null);
            }
        }
        return f0Var3;
    }
}
