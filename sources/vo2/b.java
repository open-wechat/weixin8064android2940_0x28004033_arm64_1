package vo2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import di5.l;
import dm.f;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;
import rj.k;
import zd2.x0;

/* loaded from: classes3.dex */
public final class b implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f385271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f385272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f385273f;

    public b(d dVar, a aVar, l lVar) {
        this.f385271d = dVar;
        this.f385272e = aVar;
        this.f385273f = lVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        o.g(mediaId, "mediaId");
        o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, f fVar, g gVar, boolean z16) throws Throwable {
        l lVar = this.f385273f;
        a aVar = this.f385272e;
        o.g(mediaId, "mediaId");
        m2.j("Finder.LiveDecorationSlice", "mediaId " + mediaId + " startRet " + i16 + " sceneResult " + gVar + " onlyCheckExist " + z16, null);
        if (gVar == null) {
            m2.j("Finder.LiveDecorationSlice", "skip fetch pag callback, sceneResult == null", null);
            return 0;
        }
        if (gVar.field_retCode != 0) {
            m2.s("Finder.LiveDecorationSlice", "skip fetch pag callback, fetch pag fail:" + gVar.field_retCode, null);
            return 0;
        }
        try {
            long j16 = ((x0) this.f385271d.business(x0.class)).f444317q.getLong(0);
            String strB = k.b(new r6(aVar.f214943x1), (int) w6.l(aVar.f214943x1));
            m2.j("Finder.LiveDecorationSlice", "loadDecorationRes finish. localMd5:" + strB + " taskMd5:" + aVar.J1 + " curLiveId:" + j16 + " taskLiveId:" + aVar.I1, null);
            if (j16 == aVar.I1 && x8.D0(strB, aVar.J1)) {
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            } else if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        } catch (Exception e16) {
            m2.e("Finder.LiveDecorationSlice", "loadDecorationRes err:" + e16.getMessage(), null);
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        o.g(mediaId, "mediaId");
        o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
