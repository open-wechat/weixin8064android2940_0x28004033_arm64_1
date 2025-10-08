package y14;

import com.tencent.mm.sdk.platformtools.m2;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f428740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jj0.b f428741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f428742f;

    public c(e eVar, jj0.b bVar, String str) {
        this.f428740d = eVar;
        this.f428741e = bVar;
        this.f428742f = str;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        o.g(mediaId, "mediaId");
        o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, g gVar, boolean z16) {
        o.g(mediaId, "mediaId");
        m2.j("MicroMsg.Loader.StoryDownloader", "mediaId " + mediaId + " startRet " + i16 + " sceneResult " + gVar + " onlyCheckExist " + z16, null);
        if (gVar == null || this.f428740d == null) {
            return 0;
        }
        String str = this.f428742f;
        this.f428741e.b(new rj0.b(str, "", new rj0.a(str)));
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        o.g(mediaId, "mediaId");
        o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
