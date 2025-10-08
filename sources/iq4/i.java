package iq4;

import android.os.SystemClock;
import android.widget.TextView;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class i implements Runnable {

    /* renamed from: h, reason: collision with root package name */
    public static final f f272034h = new f(null);

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f272035i = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f272036d;

    /* renamed from: e, reason: collision with root package name */
    public final GalleryItem$VideoMediaItem f272037e;

    /* renamed from: f, reason: collision with root package name */
    public final g f272038f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f272039g;

    public i(TextView textView, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem, g gVar, kotlin.jvm.internal.i iVar) {
        this.f272036d = new WeakReference(textView);
        this.f272037e = galleryItem$VideoMediaItem;
        this.f272038f = gVar;
    }

    public final void a() {
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f272037e;
        if (galleryItem$VideoMediaItem == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            String strN = galleryItem$VideoMediaItem.n();
            kotlin.jvm.internal.o.f(strN, "getThumbPath(...)");
            String simpleMp4InfoVFS = SightVideoJNI.getSimpleMp4InfoVFS(strN);
            kotlin.jvm.internal.o.f(simpleMp4InfoVFS, "getSimpleMp4InfoVFS(...)");
            JSONObject jSONObject = new JSONObject(simpleMp4InfoVFS);
            galleryItem$VideoMediaItem.f130059w = jSONObject.getInt("videoDuration");
            galleryItem$VideoMediaItem.f130060x = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            galleryItem$VideoMediaItem.f130061y = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
            galleryItem$VideoMediaItem.f130062z = jSONObject.getInt("videoBitrate");
            galleryItem$VideoMediaItem.B = jSONObject.getInt("videoFPS");
            galleryItem$VideoMediaItem.C = SightVideoJNI.getMp4RotateVFS(strN);
            galleryItem$VideoMediaItem.A = 0;
            galleryItem$VideoMediaItem.f130057u = st2.n.a(jSONObject.getString("videoType"));
            galleryItem$VideoMediaItem.f130058v = st2.n.a(jSONObject.getString("audioType"));
        } catch (Exception e16) {
            m2.n("MicroMsg.AlbumAdapter", e16, "loadItemFromSimpleMP4Info fail", new Object[0]);
        }
        m2.j("MicroMsg.AlbumAdapter", "loadItemFromSimpleMP4Info used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f272037e, ((i) obj).f272037e);
    }

    public int hashCode() {
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f272037e;
        if (galleryItem$VideoMediaItem != null) {
            return galleryItem$VideoMediaItem.hashCode();
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c8, code lost:
    
        r9 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ca, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r9, "hit devices but it is too big, fileSize: %s, maxSize: %s, filePath: %s", java.lang.Long.valueOf(r17), java.lang.Integer.valueOf(r6), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iq4.i.run():void");
    }
}
