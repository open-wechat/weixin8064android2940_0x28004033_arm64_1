package k92;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class d implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f287810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f287811e;

    public d(String str, kotlinx.coroutines.q qVar) {
        this.f287810d = str;
        this.f287811e = qVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        f fVar2 = f.f287813a;
        StringBuilder sb6 = new StringBuilder("cdncallback, mediaId:");
        sb6.append(mediaId);
        sb6.append(", startRet:");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : null);
        m2.j("Finder.FinderInteractiveGiftLoader", sb6.toString(), null);
        if (gVar == null) {
            return 0;
        }
        int i17 = gVar.field_retCode;
        kotlinx.coroutines.q qVar = this.f287811e;
        if (i17 == 0) {
            StringBuilder sb7 = new StringBuilder("success, fileExist:");
            String str = this.f287810d;
            sb7.append(w6.k(str));
            m2.j("Finder.FinderInteractiveGiftLoader", sb7.toString(), null);
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new b(str)));
        } else {
            m2.j("Finder.FinderInteractiveGiftLoader", "failed, " + gVar.field_retCode, null);
            Result.Companion companion2 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new a(gVar.field_retCode)));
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
