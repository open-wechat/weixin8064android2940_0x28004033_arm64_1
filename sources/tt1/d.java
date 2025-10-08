package tt1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.q;

/* loaded from: classes10.dex */
public final class d implements dm.m {

    /* renamed from: d */
    public final /* synthetic */ e f366931d;

    /* renamed from: e */
    public final /* synthetic */ String f366932e;

    /* renamed from: f */
    public final /* synthetic */ String f366933f;

    /* renamed from: g */
    public final /* synthetic */ q f366934g;

    public d(e eVar, String str, String str2, q qVar) {
        this.f366931d = eVar;
        this.f366932e = str;
        this.f366933f = str2;
        this.f366934g = qVar;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        m2.j("MicroMsg.EmoticonCustomCreateDownloadLogic", "onFinish: " + str + ", result: " + i16, null);
        q qVar = this.f366934g;
        if (i16 != 0) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Invalid ret: " + i16))));
            return;
        }
        String str2 = this.f366932e;
        String str3 = this.f366933f;
        w6.x(str2, str3);
        Result.Companion companion2 = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(str3));
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        m2.j("MicroMsg.EmoticonCustomCreateDownloadLogic", "onProgress: " + j16 + " / " + j17, null);
        a aVar = this.f366931d.f366935a;
        if (aVar != null) {
            ((g3) ((vt1.h) aVar).f386032a).i(Float.valueOf(j16 / j17));
        }
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        m2.j("MicroMsg.EmoticonCustomCreateDownloadLogic", "onDataAvailable: " + j16 + " / " + j17, null);
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
        m2.j("MicroMsg.EmoticonCustomCreateDownloadLogic", "onM3U8Ready", null);
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        m2.j("MicroMsg.EmoticonCustomCreateDownloadLogic", "onMoovReady", null);
    }
}
