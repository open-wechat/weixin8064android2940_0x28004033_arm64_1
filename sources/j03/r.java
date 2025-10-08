package j03;

import android.os.Looper;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import xb0.h4;
import yb0.m3;

/* loaded from: classes10.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f275366d;

    public r(p pVar) {
        this.f275366d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        String str;
        String str2;
        String str3;
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "onAlbumChanged", null);
        ArrayList arrayList = new ArrayList();
        p pVar = this.f275366d;
        Iterator it = pVar.G.iterator();
        while (it.hasNext()) {
            GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) it.next();
            String strE = com.tencent.mm.plugin.lite.w.e(galleryItem$AlbumItem.f130033i, false);
            HashMap map = new HashMap();
            Iterator it5 = it;
            String str4 = galleryItem$AlbumItem.f130031g;
            String str5 = galleryItem$AlbumItem.f130028d;
            if (str4 != null) {
                str5 = str5 + "|" + galleryItem$AlbumItem.f130031g;
            }
            map.put(d4.COL_ID, Base64.encodeToString(str5.getBytes(), 0));
            map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, galleryItem$AlbumItem.f130029e);
            if (strE != null) {
                str3 = ((h4) ((m3) n0.c(m3.class))).da(strE).f172704e;
            } else {
                m2.s("MicroMsg.LiteAppAlbumViewImpl", "thumbPath is null", null);
                str3 = "";
            }
            map.put(AssetExtension.SCENE_THUMBNAIL, str3);
            map.put("photoCount", Integer.valueOf(galleryItem$AlbumItem.f130030f));
            arrayList.add(map);
            it = it5;
        }
        HashMap map2 = new HashMap();
        String strE2 = com.tencent.mm.plugin.lite.w.e(pVar.E.f130033i, false);
        GalleryItem$AlbumItem galleryItem$AlbumItem2 = pVar.E;
        if (galleryItem$AlbumItem2.f130031g != null) {
            str = pVar.E.f130028d + "|" + pVar.E.f130031g;
        } else {
            str = galleryItem$AlbumItem2.f130028d;
        }
        map2.put(d4.COL_ID, Base64.encodeToString(str.getBytes(), 0));
        map2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, pVar.E.f130029e);
        if (strE2 != null) {
            str2 = ((h4) ((m3) n0.c(m3.class))).da(strE2).f172704e;
        } else {
            m2.s("MicroMsg.LiteAppAlbumViewImpl", "thumbPath is null", null);
            str2 = "";
        }
        map2.put(AssetExtension.SCENE_THUMBNAIL, str2);
        map2.put("photoCount", Integer.valueOf(pVar.E.f130030f));
        HashMap map3 = new HashMap();
        map3.put("albums", arrayList);
        map3.put("currentalbum", map2);
        new q3(Looper.getMainLooper()).post(new q(this, map3));
    }
}
