package h82;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import kotlin.Result;
import kotlin.jvm.internal.c0;

/* loaded from: classes4.dex */
public final class h implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f259829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f259830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f259831f;

    public h(String str, c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f259829d = str;
        this.f259830e = c0Var;
        this.f259831f = qVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        StringBuilder sb6 = new StringBuilder("#downloadCdnRes cdncallback, mediaId:");
        sb6.append(mediaId);
        sb6.append(", startRet:");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : null);
        m2.j("FinderGesturesFilesManager", sb6.toString(), null);
        if (gVar == null) {
            return 0;
        }
        int i17 = gVar.field_retCode;
        kotlinx.coroutines.q qVar = this.f259831f;
        c0 c0Var = this.f259830e;
        if (i17 == 0) {
            m2.j("FinderGesturesFilesManager", "#downloadCdnRes success, fileExist:" + w6.k(this.f259829d), null);
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            }
        } else {
            m2.j("FinderGesturesFilesManager", "#downloadCdnRes failed, " + gVar.field_retCode, null);
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                Result.Companion companion2 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
