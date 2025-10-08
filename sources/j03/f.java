package j03;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.lite.media.album.LiteAppAlbumView;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ft2.h1;
import ft2.p0;
import ft2.q0;
import gl.d4;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import tw4.e1;
import xb0.h4;
import yb0.m3;

/* loaded from: classes10.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f275303d;

    public f(n nVar) {
        this.f275303d = nVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag(R.id.f41829hj1);
        int iIntValue = tag instanceof Integer ? ((Integer) tag).intValue() : -1;
        Object tag2 = view.getTag(R.id.hju);
        int iIntValue2 = tag2 instanceof Integer ? ((Integer) tag2).intValue() : -1;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(iIntValue);
        objArr[1] = Integer.valueOf(iIntValue2);
        n nVar = this.f275303d;
        objArr[2] = Boolean.valueOf(nVar.f275335v != null);
        m2.j("LiteAppAlbumAdapter", "onClick! postion:%d type:%d mlisten:%b", objArr);
        if (iIntValue != -1 && iIntValue2 != -1 && nVar.f275335v != null) {
            nVar.notifyItemChanged(iIntValue);
            p pVar = ((p$$c) nVar.f275335v).f275363a;
            pVar.getClass();
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "onItemClick position:%d type:%d", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            Activity activity = pVar.f275343f;
            if (iIntValue2 == 1) {
                GalleryItem$MediaItem galleryItem$MediaItemX = pVar.f275355u.x(iIntValue);
                if (galleryItem$MediaItemX == null || x8.K0(galleryItem$MediaItemX.f130043d)) {
                    Object[] objArr2 = new Object[1];
                    objArr2[0] = Boolean.valueOf(galleryItem$MediaItemX == null);
                    m2.s("MicroMsg.LiteAppAlbumViewImpl", "item is null %s, item original path is null", objArr2);
                } else {
                    n nVar2 = pVar.f275355u;
                    if (!nVar2.f275329p || (!((i16 = pVar.B) == 2 || i16 == 3) || nVar2.y() <= 0 || ((GalleryItem$MediaItem) pVar.f275355u.f275323g.get(0)).getType() == galleryItem$MediaItemX.getType() || !(((GalleryItem$MediaItem) pVar.f275355u.f275323g.get(0)).getType() == 2 || galleryItem$MediaItemX.getType() == 2))) {
                        m2.j("MicroMsg.LiteAppAlbumViewImpl", "onMediaClick, item %s type:%d.", galleryItem$MediaItemX, Integer.valueOf(galleryItem$MediaItemX.getType()));
                        if ("enable".equals(pVar.f275359y) && galleryItem$MediaItemX.getType() != 2) {
                            m2.j("MicroMsg.LiteAppAlbumViewImpl", "jumpAlbumPreviewUI", null);
                            ((q0) ((h1) n0.c(h1.class))).getClass();
                            p0.j().f233543f = 44;
                            Intent intent = new Intent();
                            intent.setClassName(pVar.getContext(), "com.tencent.mm.plugin.gallery.ui.ImagePreviewUI");
                            n nVar3 = pVar.f275355u;
                            int type = galleryItem$MediaItemX.getType();
                            nVar3.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = nVar3.f275322f.iterator();
                            while (it.hasNext()) {
                                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                                if (type == 2) {
                                    if (galleryItem$MediaItem.getType() == type) {
                                        arrayList2.add(galleryItem$MediaItem);
                                    }
                                } else if (galleryItem$MediaItem.o()) {
                                    arrayList2.add(galleryItem$MediaItem);
                                }
                            }
                            intent.putExtra("preview_all", true);
                            ((q0) ((h1) n0.c(h1.class))).getClass();
                            p0.o(arrayList2);
                            intent.putExtra("preview_position", arrayList2.indexOf(galleryItem$MediaItemX));
                            n nVar4 = pVar.f275355u;
                            nVar4.getClass();
                            ArrayList<String> arrayList3 = new ArrayList<>();
                            Iterator it5 = nVar4.f275323g.iterator();
                            while (it5.hasNext()) {
                                arrayList3.add(((GalleryItem$MediaItem) it5.next()).f130043d);
                            }
                            intent.putStringArrayListExtra("preview_image_list", arrayList3);
                            intent.putParcelableArrayListExtra("preview_media_item_list", pVar.f275355u.f275323g);
                            intent.putExtra("max_select_count", (galleryItem$MediaItemX.getType() == 2 && pVar.f275355u.f275330q) ? 1 : pVar.f275357w);
                            intent.putExtra("send_raw_img", false);
                            if (activity instanceof i40.z) {
                                ((i40.z) activity).U2(new w(pVar));
                            }
                            oq4.l.n(activity, "gallery", ".ui.ImagePreviewUI", intent, 56055);
                        }
                        HashMap map = new HashMap();
                        map.put("type", p.f(galleryItem$MediaItemX.getType()));
                        if (galleryItem$MediaItemX.getType() == 2) {
                            m3 m3Var = (m3) n0.c(m3.class);
                            String str2 = galleryItem$MediaItemX.f130043d;
                            ((h4) m3Var).getClass();
                            WebViewJSSDKVideoItem webViewJSSDKVideoItemB = com.tencent.mm.plugin.webview.model.h4.b(str2);
                            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKVideoItemB);
                            str = webViewJSSDKVideoItemB.f172704e;
                            m2.j("MicroMsg.LiteAppAlbumViewImpl", "get webView localId video:%s", str);
                        } else {
                            str = ((h4) ((m3) n0.c(m3.class))).da(galleryItem$MediaItemX.f130043d).f172704e;
                            m2.j("MicroMsg.LiteAppAlbumViewImpl", "get webView localId image:%s", str);
                        }
                        map.put("info", pVar.h(galleryItem$MediaItemX));
                        map.put(d4.COL_LOCALID, str);
                        HashMap map2 = new HashMap();
                        map2.put("targetItem", map);
                        LiteAppAlbumView liteAppAlbumView = (LiteAppAlbumView) pVar.F;
                        liteAppAlbumView.getClass();
                        m2.j("MicroMsg.LiteAppAlbumView", "onClickedItem" + map2, null);
                        MethodChannel methodChannel = liteAppAlbumView.f135496f;
                        if (methodChannel != null) {
                            methodChannel.invokeMethod("onItemTapped", map2);
                        }
                    } else {
                        e1.S(pVar.getContext(), is4.a.r(pVar.getContext(), R.string.fiq));
                    }
                }
            } else if (iIntValue2 == 2) {
                int i17 = pVar.B;
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "requestShowSystemSelectMediaUI: $queryType, $activity", null);
                String[] strArr = i17 != 1 ? i17 != 2 ? (String[]) new ArrayList(Arrays.asList("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO")).toArray(new String[0]) : (String[]) new ArrayList(Arrays.asList("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_VIDEO")).toArray(new String[0]) : (String[]) new ArrayList(Arrays.asList("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_IMAGES")).toArray(new String[0]);
                ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
                pp4.u.l(activity, strArr, 145);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
