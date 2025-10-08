package u30;

import android.net.Uri;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f369263a;

    /* renamed from: b, reason: collision with root package name */
    public final String f369264b;

    /* renamed from: c, reason: collision with root package name */
    public final i8 f369265c;

    /* renamed from: d, reason: collision with root package name */
    public final String f369266d;

    /* renamed from: e, reason: collision with root package name */
    public final String f369267e;

    /* renamed from: f, reason: collision with root package name */
    public final String f369268f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f369269g;

    /* renamed from: h, reason: collision with root package name */
    public final Uri f369270h;

    /* renamed from: i, reason: collision with root package name */
    public final long f369271i;

    /* renamed from: j, reason: collision with root package name */
    public final on4.c f369272j;

    public u(String preBuildFastMd5, String imgPath, i8 msgInfo, String thumbName, String thumbPath, String hdThumgPath, boolean z16, Uri uri, long j16, on4.c cVar) {
        kotlin.jvm.internal.o.g(preBuildFastMd5, "preBuildFastMd5");
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(thumbName, "thumbName");
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        kotlin.jvm.internal.o.g(hdThumgPath, "hdThumgPath");
        this.f369263a = preBuildFastMd5;
        this.f369264b = imgPath;
        this.f369265c = msgInfo;
        this.f369266d = thumbName;
        this.f369267e = thumbPath;
        this.f369268f = hdThumgPath;
        this.f369269g = z16;
        this.f369270h = uri;
        this.f369271i = j16;
        this.f369272j = cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(this.f369263a, uVar.f369263a) && kotlin.jvm.internal.o.b(this.f369264b, uVar.f369264b) && kotlin.jvm.internal.o.b(this.f369265c, uVar.f369265c) && kotlin.jvm.internal.o.b(this.f369266d, uVar.f369266d) && kotlin.jvm.internal.o.b(this.f369267e, uVar.f369267e) && kotlin.jvm.internal.o.b(this.f369268f, uVar.f369268f) && this.f369269g == uVar.f369269g && kotlin.jvm.internal.o.b(this.f369270h, uVar.f369270h) && this.f369271i == uVar.f369271i && kotlin.jvm.internal.o.b(this.f369272j, uVar.f369272j);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.f369263a.hashCode() * 31) + this.f369264b.hashCode()) * 31) + this.f369265c.hashCode()) * 31) + this.f369266d.hashCode()) * 31) + this.f369267e.hashCode()) * 31) + this.f369268f.hashCode()) * 31) + Boolean.hashCode(this.f369269g)) * 31;
        Uri uri = this.f369270h;
        int iHashCode2 = (((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31) + Long.hashCode(this.f369271i)) * 31;
        on4.c cVar = this.f369272j;
        return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
    }

    public String toString() {
        return "SendPreBuildMsgInfo(preBuildFastMd5=" + this.f369263a + ", imgPath=" + this.f369264b + ", msgInfo=" + this.f369265c + ", thumbName=" + this.f369266d + ", thumbPath=" + this.f369267e + ", hdThumgPath=" + this.f369268f + ", sendWithQuote=" + this.f369269g + ", imgUri=" + this.f369270h + ", mediaId=" + this.f369271i + ", livePhotoInfo=" + this.f369272j + ')';
    }
}
