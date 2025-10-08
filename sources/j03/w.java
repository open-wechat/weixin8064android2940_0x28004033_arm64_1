package j03;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.lite.media.album.LiteAppAlbumView;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class w implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f275371a;

    public w(p pVar) {
        this.f275371a = pVar;
    }

    @Override // i40.x
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        p pVar = this.f275371a;
        pVar.getClass();
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "dealPreviewResult requestCode:%d resultCode:%d, data:%s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
        if (i16 == 56055) {
            new HashMap();
            if (i17 == -2) {
                m2.e("MicroMsg.LiteAppAlbumViewImpl", "dealPreviewResult back", null);
            } else if (i17 == -1) {
                if (intent == null) {
                    ArrayList arrayList = pVar.f275355u.f275323g;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                        if (pVar.l(galleryItem$MediaItem)) {
                            ArrayList arrayList2 = pVar.H;
                            arrayList2.add(galleryItem$MediaItem);
                            m2.j("MicroMsg.LiteAppAlbumViewImpl", "new item, add to cache:%d", Integer.valueOf(arrayList2.size()));
                        }
                    }
                    pVar.n(arrayList);
                } else {
                    ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_multi_pic_item");
                    if (parcelableArrayListExtra == null) {
                        m2.j("MicroMsg.LiteAppAlbumViewImpl", "mediaItems == null", null);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it5 = parcelableArrayListExtra.iterator();
                        while (it5.hasNext()) {
                            arrayList3.add(((GalleryItem$MediaItem) it5.next()).f130043d);
                        }
                        pVar.q(arrayList3);
                    }
                }
                HashMap map = new HashMap();
                map.put("result", "ok");
                LiteAppAlbumView liteAppAlbumView = (LiteAppAlbumView) pVar.F;
                liteAppAlbumView.getClass();
                m2.j("MicroMsg.LiteAppAlbumView", "onAlbumFinish" + map, null);
                MethodChannel methodChannel = liteAppAlbumView.f135496f;
                if (methodChannel != null) {
                    methodChannel.invokeMethod("onAlbumFinish", map);
                }
            } else if (i17 == 0 && intent != null) {
                pVar.q(intent.getStringArrayListExtra("preview_image_list"));
            }
        }
        if (intent == null || !intent.getBooleanExtra("show_photo_edit_tip", false)) {
            return;
        }
        Context context = pVar.f275342e;
        SharedPreferences sharedPreferences = context.getSharedPreferences("photo_edit_pref", 0);
        if (sharedPreferences.getBoolean("has_show_tip", false)) {
            return;
        }
        pVar.f275356v.setVisibility(0);
        pVar.f275356v.setText(context.getString(R.string.ny9));
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(pVar.getContext(), R.anim.f34630bc);
        pVar.f275356v.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new y(pVar));
        sharedPreferences.edit().putBoolean("has_show_tip", true).apply();
    }
}
