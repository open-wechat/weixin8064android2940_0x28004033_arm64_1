package t64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;

/* loaded from: classes10.dex */
public final class a implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ b f361759d;

    /* renamed from: e */
    public final /* synthetic */ String f361760e;

    /* renamed from: f */
    public final /* synthetic */ jj0.b f361761f;

    public a(b bVar, String str, jj0.b bVar2) {
        this.f361759d = bVar;
        this.f361760e = str;
        this.f361761f = bVar2;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f361759d.getClass();
        StringBuilder sb6 = new StringBuilder("mediaId ");
        sb6.append(mediaId);
        sb6.append(" startRet ");
        sb6.append(i16);
        sb6.append(" sceneResult ");
        sb6.append(gVar);
        sb6.append(" onlyCheckExist ");
        sb6.append(z16);
        sb6.append(" retCode ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : "");
        sb6.append(", fileExist:");
        String str = this.f361760e;
        sb6.append(w6.k(str));
        m2.j("MicroMsg.CdnImageDownloder", sb6.toString(), null);
        jj0.b bVar = this.f361761f;
        if (gVar == null) {
            if (i16 == 0) {
                return 0;
            }
            bVar.a();
            return 0;
        }
        if (gVar.field_retCode != 0) {
            bVar.a();
            return 0;
        }
        bVar.b(new rj0.b(str, "", new rj0.a(str)));
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
