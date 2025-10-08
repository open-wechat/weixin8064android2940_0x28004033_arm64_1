package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f20265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i16, String str, boolean z16) {
        super(0);
        this.f20263d = i16;
        this.f20264e = str;
        this.f20265f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        int i16 = this.f20263d;
        f0 f0Var2 = f0.f319900a;
        if (i16 == 1) {
            u uVar = u.f20288a;
            String str = this.f20264e;
            MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = uVar.a(str);
            if (momentsVideoDownloadSourceStructA != null) {
                boolean z16 = this.f20265f;
                momentsVideoDownloadSourceStructA.f56351p = z16 ? 1 : 0;
                m2.j("MicroMsg.SnsVideoDownloadReporter", "setPreviewIsFromPreLoad >> " + str + ", " + z16, null);
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.SnsVideoDownloadReporter", "setPreviewIsFromPreLoad >> " + str + "  >> is no have struct", null);
            }
        }
        return f0Var2;
    }
}
