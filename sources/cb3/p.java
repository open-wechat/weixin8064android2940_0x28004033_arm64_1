package cb3;

import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class p implements Runnable {

    /* renamed from: i */
    public static final m f21774i = new m(null);

    /* renamed from: m */
    public static final HashMap f21775m = new HashMap();

    /* renamed from: d */
    public WeakReference f21776d;

    /* renamed from: e */
    public WeakReference f21777e;

    /* renamed from: f */
    public final GalleryItem$VideoMediaItem f21778f;

    /* renamed from: g */
    public final n f21779g;

    /* renamed from: h */
    public boolean f21780h;

    public p(TextView textView, View view, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem, n nVar, kotlin.jvm.internal.i iVar) {
        this.f21776d = new WeakReference(textView);
        this.f21777e = new WeakReference(view);
        this.f21778f = galleryItem$VideoMediaItem;
        this.f21779g = nVar;
    }

    public final void a() {
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f21778f;
        if (galleryItem$VideoMediaItem == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            String strN = galleryItem$VideoMediaItem.n();
            kotlin.jvm.internal.o.f(strN, "getThumbPath(...)");
            String simpleMp4InfoVFS = ((ISightJNIService) n0.c(ISightJNIService.class)).getSimpleMp4InfoVFS(strN);
            kotlin.jvm.internal.o.f(simpleMp4InfoVFS, "getSimpleMp4InfoVFS(...)");
            JSONObject jSONObject = new JSONObject(simpleMp4InfoVFS);
            galleryItem$VideoMediaItem.f130059w = jSONObject.getInt("videoDuration");
            galleryItem$VideoMediaItem.f130060x = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            galleryItem$VideoMediaItem.f130061y = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
            galleryItem$VideoMediaItem.f130062z = jSONObject.getInt("videoBitrate");
            galleryItem$VideoMediaItem.B = jSONObject.getInt("videoFPS");
            galleryItem$VideoMediaItem.C = ((ISightJNIService) n0.c(ISightJNIService.class)).getMp4RotateVFS(strN);
            galleryItem$VideoMediaItem.A = 0;
            galleryItem$VideoMediaItem.f130057u = st2.n.a(jSONObject.getString("videoType"));
            galleryItem$VideoMediaItem.f130058v = st2.n.a(jSONObject.getString("audioType"));
        } catch (Exception e16) {
            m2.n("Music.MusicMvAlbumAdapter", e16, "loadItemFromSimpleMP4Info fail", new Object[0]);
        }
        m2.j("Music.MusicMvAlbumAdapter", "loadItemFromSimpleMP4Info used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f21778f, ((p) obj).f21778f);
    }

    public int hashCode() {
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f21778f;
        if (galleryItem$VideoMediaItem != null) {
            return galleryItem$VideoMediaItem.hashCode();
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x00c8, code lost:
    
        r9 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ca, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r9, "hit devices but it is too big, fileSize: %s, maxSize: %s, filePath: %s", java.lang.Long.valueOf(r17), java.lang.Integer.valueOf(r6), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x00f4, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:187:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb3.p.run():void");
    }
}
