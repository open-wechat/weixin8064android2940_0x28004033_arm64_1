package qt2;

import android.os.SystemClock;
import android.widget.TextView;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class b0 implements Runnable {

    /* renamed from: h */
    public static final HashMap f339733h = new HashMap();

    /* renamed from: d */
    public WeakReference f339734d;

    /* renamed from: e */
    public final GalleryItem$VideoMediaItem f339735e;

    /* renamed from: f */
    public final a0 f339736f;

    /* renamed from: g */
    public boolean f339737g;

    public b0(TextView textView, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem, a0 a0Var) {
        this.f339734d = new WeakReference(textView);
        this.f339735e = galleryItem$VideoMediaItem;
        this.f339736f = a0Var;
    }

    public static void a(TextView textView, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem) {
        b0 b0Var;
        if (textView == null || galleryItem$VideoMediaItem == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlbumAdapter", "Error input for duration fetcher", null);
            return;
        }
        HashMap map = f339733h;
        if (map.containsKey(textView) && (b0Var = (b0) map.get(textView)) != null) {
            if (b0Var.f339735e.equals(galleryItem$VideoMediaItem)) {
                return;
            }
            if (textView.equals(b0Var.f339734d.get())) {
                b0Var.f339734d = new WeakReference(null);
                b0Var.f339737g = true;
            }
        }
        int i16 = galleryItem$VideoMediaItem.f130059w;
        if (i16 >= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "Directly attach durationMs %d to tv, path %s", Integer.valueOf(i16), galleryItem$VideoMediaItem);
            c(textView, galleryItem$VideoMediaItem.f130059w);
            map.remove(textView);
        } else {
            textView.setText("");
            b0 b0Var2 = new b0(textView, galleryItem$VideoMediaItem, new z());
            ft2.p0.m().b(b0Var2);
            map.put(textView, b0Var2);
        }
    }

    public static void c(TextView textView, int i16) {
        if (textView == null) {
            return;
        }
        if (i16 < 0) {
            textView.setText("--:--");
            return;
        }
        int iRound = Math.round(i16 / 1000.0f);
        String strValueOf = String.valueOf(iRound % 60);
        if (strValueOf.length() < 2) {
            strValueOf = "0".concat(strValueOf);
        }
        textView.setText((iRound / 60) + ":" + strValueOf);
    }

    public final void b() {
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f339735e;
        if (galleryItem$VideoMediaItem == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            String strN = galleryItem$VideoMediaItem.n();
            JSONObject jSONObject = new JSONObject(SightVideoJNI.getSimpleMp4InfoVFS(strN));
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
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AlbumAdapter", e16, "loadItemFromSimpleMP4Info fail", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "loadItemFromSimpleMP4Info used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        return this.f339735e.equals(((b0) obj).f339735e);
    }

    public int hashCode() {
        return this.f339735e.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.b0.run():void");
    }
}
