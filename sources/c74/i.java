package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20260f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i16, String str, String str2) {
        super(0);
        this.f20258d = i16;
        this.f20259e = str;
        this.f20260f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3 = f0.f319900a;
        int i16 = this.f20258d;
        String str = this.f20260f;
        String str2 = this.f20259e;
        if (i16 == 2) {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = u.f20288a.a(str2);
            if (momentsVideoDownloadSourceStructA != null) {
                momentsVideoDownloadSourceStructA.f56359x = momentsVideoDownloadSourceStructA.b("FullScreen_FileKey", str != null ? str : "", true);
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setFullScreenFileKey >> " + str2 + ", " + str, null);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setFullScreenFileKey >> " + str2 + " but data is no find", null);
            }
        } else {
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA2 = u.f20288a.a(str2);
            if (momentsVideoDownloadSourceStructA2 != null) {
                momentsVideoDownloadSourceStructA2.f56349n = momentsVideoDownloadSourceStructA2.b("Preview_FileKey", str != null ? str : "", true);
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewFileKey >> " + str2 + ", " + str, null);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewFileKey >> " + str2 + "  >> is no have struct", null);
            }
        }
        return f0Var3;
    }
}
