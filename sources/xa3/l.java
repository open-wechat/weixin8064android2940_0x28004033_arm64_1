package xa3;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import da3.i1;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import ph5.n0;

/* loaded from: classes9.dex */
public final class l implements o {

    /* renamed from: a, reason: collision with root package name */
    public final FinderObject f421928a;

    /* renamed from: b, reason: collision with root package name */
    public long f421929b;

    /* renamed from: c, reason: collision with root package name */
    public long f421930c;

    public l(FinderObject finderObj) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f421928a = finderObj;
        FinderObjectDesc objectDesc = finderObj.getObjectDesc();
        this.f421929b = ((objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null) ? 0 : finderMedia.getVideoDuration()) * 1000;
    }

    @Override // xa3.o
    public void a(long j16) {
        this.f421930c = j16;
    }

    @Override // xa3.o
    public boolean b() {
        return false;
    }

    @Override // xa3.o
    public void c(long j16) {
        this.f421929b = j16;
    }

    @Override // xa3.o
    public long d() {
        return this.f421930c;
    }

    @Override // xa3.o
    public r64.a e() throws NoSuchAlgorithmException {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObject finderObject = this.f421928a;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null) {
            return null;
        }
        String str = "video_" + finderObject.getId();
        i1 i1Var = i1.f209471a;
        String strC = i1Var.c(str);
        oa0.q qVar = (oa0.q) bv4.n0.c(oa0.q.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int width = (int) finderMedia.getWidth();
        int height = (int) finderMedia.getHeight();
        ((na0.q) qVar).getClass();
        Bundle bundleA = q64.c.f333499a.a(context, width, height);
        bundleA.getInt("width", 0);
        bundleA.getInt("height", 0);
        String url = finderMedia.getUrl();
        r64.a aVar = new r64.a(str, strC, url == null ? "" : url, (int) finderMedia.getWidth(), (int) finderMedia.getHeight());
        aVar.f342865a = 2;
        aVar.f342866b = "xV2";
        String url_token = finderMedia.getUrl_token();
        aVar.f342867c = url_token != null ? url_token : "";
        aVar.f342868d = finderMedia.getDecodeKey();
        aVar.f342871g = finderMedia.getVideoDuration() * 1000;
        aVar.f342872h = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
        StringBuilder sb6 = new StringBuilder("thumb_");
        sb6.append(finderObject.getId());
        aVar.f342874j = i1Var.b(sb6.toString());
        return aVar;
    }

    @Override // xa3.o
    public FinderObject f() {
        return this.f421928a;
    }

    @Override // xa3.o
    public long getDurationMs() {
        return this.f421929b;
    }
}
