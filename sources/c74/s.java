package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20285e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f20286f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, String str2, int i16) {
        super(0);
        this.f20284d = str;
        this.f20285e = str2;
        this.f20286f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        f0 f0Var;
        f0 f0Var2;
        String str = this.f20284d;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        StringBuilder sb6 = new StringBuilder("setVideoBitrate >> ");
        String str2 = this.f20285e;
        sb6.append(str2);
        sb6.append(", ");
        sb6.append(str);
        sb6.append(", ");
        int i17 = this.f20286f;
        sb6.append(i17);
        sb6.append(", ");
        sb6.append(bVarC);
        m2.j("MicroMsg.SnsVideoDownloadReporter", sb6.toString(), null);
        f0 f0Var3 = f0.f319900a;
        if (i17 == 2) {
            u uVar = u.f20288a;
            i16 = bVarC != null ? bVarC.f152631b : 0;
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = uVar.a(str2);
            if (momentsVideoDownloadSourceStructA != null) {
                momentsVideoDownloadSourceStructA.E = i16;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setFullScreenVideoBitrate >> " + str2 + ", " + i16, null);
                f0Var2 = f0Var3;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setFullScreenVideoBitrate >> " + str2 + " but data is no find", null);
            }
        } else {
            u uVar2 = u.f20288a;
            i16 = bVarC != null ? bVarC.f152631b : 0;
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA2 = uVar2.a(str2);
            if (momentsVideoDownloadSourceStructA2 != null) {
                momentsVideoDownloadSourceStructA2.f56357v = i16;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewVideoBitrate >> " + str2 + ", " + i16, null);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewVideoBitrate >> " + str2 + "  >> is no have struct", null);
            }
        }
        return f0Var3;
    }
}
