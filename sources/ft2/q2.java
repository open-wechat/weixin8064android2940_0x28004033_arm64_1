package ft2;

import android.media.MediaFormat;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class q2 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final String f233500d;

    /* renamed from: e, reason: collision with root package name */
    public final int f233501e;

    /* renamed from: f, reason: collision with root package name */
    public MediaFormat f233502f;

    /* renamed from: g, reason: collision with root package name */
    public MediaFormat f233503g;

    /* renamed from: h, reason: collision with root package name */
    public final GalleryItem$VideoMediaItem f233504h;

    /* renamed from: i, reason: collision with root package name */
    public final p2 f233505i;

    public q2(String str, int i16, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem, p2 p2Var) {
        this.f233500d = str;
        this.f233501e = i16;
        this.f233504h = galleryItem$VideoMediaItem;
        this.f233505i = p2Var;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj instanceof q2) {
            if (this != obj) {
                q2 q2Var = (q2) obj;
                if (this.f233501e == q2Var.f233501e || ((str = this.f233500d) != null && str.equals(q2Var.f233500d))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "video_analysis";
    }

    @Override // java.lang.Runnable
    public void run() {
        String string;
        fo.c cVar = new fo.c();
        try {
            try {
                cVar.k(this.f233500d);
                int iD = cVar.d();
                int integer = 0;
                for (int i16 = 0; i16 < iD; i16++) {
                    MediaFormat mediaFormatE = cVar.e(i16);
                    if (mediaFormatE.containsKey("mime") && (string = mediaFormatE.getString("mime")) != null) {
                        if (string.startsWith("video/")) {
                            if (this.f233502f == null) {
                                this.f233502f = mediaFormatE;
                            }
                        } else if (string.startsWith("audio/") && this.f233503g == null) {
                            this.f233503g = mediaFormatE;
                        }
                        if (this.f233503g != null && this.f233502f != null) {
                            break;
                        }
                    }
                }
                GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f233504h;
                if (galleryItem$VideoMediaItem != null) {
                    MediaFormat mediaFormat = this.f233502f;
                    String string2 = "";
                    if (mediaFormat != null) {
                        galleryItem$VideoMediaItem.f130059w = !mediaFormat.containsKey("durationUs") ? 0 : (int) (this.f233502f.getLong("durationUs") / 1000);
                        galleryItem$VideoMediaItem.f130060x = !this.f233502f.containsKey("height") ? 0 : this.f233502f.getInteger("height");
                        galleryItem$VideoMediaItem.f130061y = !this.f233502f.containsKey("width") ? 0 : this.f233502f.getInteger("width");
                        galleryItem$VideoMediaItem.f130057u = !this.f233502f.containsKey("mime") ? "" : this.f233502f.getString("mime");
                        galleryItem$VideoMediaItem.f130062z = !this.f233502f.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? 0 : this.f233502f.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE);
                        galleryItem$VideoMediaItem.A = !this.f233502f.containsKey("i-frame-interval") ? 0 : this.f233502f.getInteger("i-frame-interval");
                        if (this.f233502f.containsKey("frame-rate")) {
                            integer = this.f233502f.getInteger("frame-rate");
                        }
                        galleryItem$VideoMediaItem.B = integer;
                    }
                    MediaFormat mediaFormat2 = this.f233503g;
                    if (mediaFormat2 != null) {
                        if (mediaFormat2.containsKey("mime")) {
                            string2 = this.f233503g.getString("mime");
                        }
                        galleryItem$VideoMediaItem.f130058v = string2;
                    }
                }
            } catch (Exception e16) {
                e16.getMessage();
            }
            if (this.f233505i == null) {
                return;
            }
            x3.h(new o2(this));
        } finally {
            cVar.g();
        }
    }
}
