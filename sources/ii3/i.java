package ii3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;

/* loaded from: classes10.dex */
public final class i implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ j f270363d;

    /* renamed from: e */
    public final /* synthetic */ String f270364e;

    /* renamed from: f */
    public final /* synthetic */ String f270365f;

    public i(j jVar, String str, String str2) {
        this.f270363d = jVar;
        this.f270364e = str;
        this.f270365f = str2;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        j jVar = this.f270363d;
        String str = jVar.f270369f;
        if (fVar != null) {
            fVar.toString();
        }
        if (gVar != null) {
            gVar.toString();
        }
        if (gVar != null) {
            if (gVar.field_retCode == 0) {
                String str2 = jVar.f270369f;
                StringBuilder sb6 = new StringBuilder("download success ");
                sb6.append(mediaId);
                sb6.append(' ');
                String str3 = this.f270364e;
                sb6.append(str3);
                m2.j(str2, sb6.toString(), null);
                w6.x(this.f270365f, str3);
                jVar.a(true, str3);
            } else {
                m2.s(jVar.f270369f, "download fail sceneResult " + gVar.field_retCode, null);
                jVar.a(false, null);
            }
        } else if (i16 != 0) {
            m2.s(jVar.f270369f, "download fail startRet " + i16, null);
            jVar.a(false, null);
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
