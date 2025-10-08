package xa3;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import d80.f2;
import e80.x0;
import e80.y0;
import java.util.LinkedList;
import nt0.kc;

/* loaded from: classes10.dex */
public final class p implements o {

    /* renamed from: j */
    public static long f421937j;

    /* renamed from: a */
    public final String f421938a;

    /* renamed from: b */
    public final String f421939b;

    /* renamed from: c */
    public long f421940c;

    /* renamed from: d */
    public int f421941d;

    /* renamed from: e */
    public int f421942e;

    /* renamed from: f */
    public boolean f421943f;

    /* renamed from: g */
    public final boolean f421944g;

    /* renamed from: h */
    public long f421945h;

    /* renamed from: i */
    public final FinderObject f421946i;

    public p(String mediaId, String videoPath, long j16, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        this.f421938a = mediaId;
        this.f421939b = videoPath;
        this.f421940c = j16;
        this.f421941d = i16;
        this.f421942e = i17;
        this.f421944g = true;
        FinderObject finderObject = new FinderObject();
        this.f421946i = finderObject;
        long jA = kc.a();
        long j17 = f421937j;
        if (j17 == jA) {
            f421937j = j17 + 1;
        } else {
            f421937j = jA;
        }
        String str = "local_" + f421937j;
        FinderMedia finderMedia = new FinderMedia();
        finderMedia.setUrl(videoPath);
        finderObject.setObjectNonceId(str);
        FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
        finderObjectDesc.getMedia().add(finderMedia);
        finderObject.setObjectDesc(finderObjectDesc);
    }

    @Override // xa3.o
    public void a(long j16) {
        this.f421945h = j16;
    }

    @Override // xa3.o
    public boolean b() {
        return this.f421944g;
    }

    @Override // xa3.o
    public void c(long j16) {
        this.f421940c = j16;
    }

    @Override // xa3.o
    public long d() {
        return this.f421945h;
    }

    @Override // xa3.o
    public r64.a e() {
        r64.a aVar = new r64.a(this.f421938a, this.f421939b, "", this.f421941d, this.f421942e);
        aVar.f342865a = 2;
        aVar.f342866b = "xV2";
        aVar.f342869e = true;
        x0 x0VarDa = ((f2) ((y0) n0.c(y0.class))).da(this.f421939b, true);
        aVar.f342871g = x0VarDa != null ? x0VarDa.f219713d : 0L;
        aVar.f342875k = x0VarDa != null ? x0VarDa.f219715f : 0;
        return aVar;
    }

    @Override // xa3.o
    public FinderObject f() {
        LinkedList<FinderMedia> media;
        LinkedList<FinderMedia> media2;
        LinkedList<FinderMedia> media3;
        FinderMedia finderMedia = null;
        if (this.f421943f) {
            return null;
        }
        FinderObject finderObject = this.f421946i;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        FinderMedia finderMedia2 = (objectDesc == null || (media3 = objectDesc.getMedia()) == null) ? null : media3.get(0);
        if (finderMedia2 != null) {
            finderMedia2.setWidth(this.f421941d);
        }
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        FinderMedia finderMedia3 = (objectDesc2 == null || (media2 = objectDesc2.getMedia()) == null) ? null : media2.get(0);
        if (finderMedia3 != null) {
            finderMedia3.setHeight(this.f421942e);
        }
        FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
        if (objectDesc3 != null && (media = objectDesc3.getMedia()) != null) {
            finderMedia = media.get(0);
        }
        if (finderMedia != null) {
            finderMedia.setVideoDuration(fi5.d.b(this.f421940c / 1000.0f));
        }
        return finderObject;
    }

    @Override // xa3.o
    public long getDurationMs() {
        return this.f421940c;
    }

    public /* synthetic */ p(String str, String str2, long j16, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, str2, j16, (i18 & 8) != 0 ? 0 : i16, (i18 & 16) != 0 ? 0 : i17);
    }
}
