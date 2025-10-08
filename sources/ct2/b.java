package ct2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LivePhotoUseStateEvent;
import com.tencent.mm.plugin.gallery.livephoto.ui.GalleryLivePhotoTagLayout;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.o3;
import dl.aj;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import qt2.k2;
import rg0.j1;

/* loaded from: classes10.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryLivePhotoTagLayout f205877d;

    public b(GalleryLivePhotoTagLayout galleryLivePhotoTagLayout) {
        this.f205877d = galleryLivePhotoTagLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/livephoto/ui/GalleryLivePhotoTagLayout$initBuildScene$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GalleryLivePhotoTagLayout galleryLivePhotoTagLayout = this.f205877d;
        if (galleryLivePhotoTagLayout.f130023g == null || galleryLivePhotoTagLayout.f130024h == 0) {
            m2.e("MicroMsg.GalleryLivePhotoTagLayout", "onClick : " + galleryLivePhotoTagLayout.hashCode() + ", itemData is invalid", null);
        }
        if (galleryLivePhotoTagLayout.f130020d == 0) {
            m2.e("MicroMsg.GalleryLivePhotoTagLayout", "onClick disabled in SCENE_ALBUM_UI: " + galleryLivePhotoTagLayout.hashCode(), null);
        } else {
            StringBuilder sb6 = new StringBuilder("onClick : ");
            sb6.append(galleryLivePhotoTagLayout.hashCode());
            sb6.append(", mediaId: ");
            sb6.append(galleryLivePhotoTagLayout.f130024h);
            sb6.append(" state: ");
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = galleryLivePhotoTagLayout.f130023g;
            o.d(galleryItem$LivePhotoMediaItem);
            sb6.append(galleryItem$LivePhotoMediaItem.f130039w);
            sb6.append(" currentShowState: ");
            sb6.append(galleryLivePhotoTagLayout.f130025i);
            m2.j("MicroMsg.GalleryLivePhotoTagLayout", sb6.toString(), null);
            int i16 = galleryLivePhotoTagLayout.f130025i;
            bt2.a aVar = bt2.a.f17767a;
            String str3 = "";
            if (i16 == 1) {
                GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem2 = galleryLivePhotoTagLayout.f130023g;
                o.d(galleryItem$LivePhotoMediaItem2);
                galleryItem$LivePhotoMediaItem2.f130039w = 2;
                galleryLivePhotoTagLayout.b(2);
                g gVar = galleryLivePhotoTagLayout.f130026m;
                if (gVar != null) {
                    ((k2) gVar).a(false);
                }
                LivePhotoUseStateEvent livePhotoUseStateEvent = new LivePhotoUseStateEvent();
                aj ajVar = livePhotoUseStateEvent.f51823g;
                ajVar.f212321b = false;
                ajVar.f212320a = galleryLivePhotoTagLayout.f130024h;
                ajVar.f212322c = galleryLivePhotoTagLayout.f130020d;
                GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem3 = galleryLivePhotoTagLayout.f130023g;
                if (galleryItem$LivePhotoMediaItem3 != null && (str2 = galleryItem$LivePhotoMediaItem3.f130043d) != null) {
                    str3 = str2;
                }
                ajVar.f212323d = str3;
                livePhotoUseStateEvent.e();
                aVar.a(galleryLivePhotoTagLayout.f130020d == 0 ? 1 : 2, 0);
            } else if (i16 == 2) {
                GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem4 = galleryLivePhotoTagLayout.f130023g;
                o.d(galleryItem$LivePhotoMediaItem4);
                galleryItem$LivePhotoMediaItem4.f130039w = 1;
                galleryLivePhotoTagLayout.b(1);
                g gVar2 = galleryLivePhotoTagLayout.f130026m;
                if (gVar2 != null) {
                    ((k2) gVar2).a(true);
                }
                LivePhotoUseStateEvent livePhotoUseStateEvent2 = new LivePhotoUseStateEvent();
                aj ajVar2 = livePhotoUseStateEvent2.f51823g;
                ajVar2.f212321b = true;
                ajVar2.f212320a = galleryLivePhotoTagLayout.f130024h;
                ajVar2.f212322c = galleryLivePhotoTagLayout.f130020d;
                GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem5 = galleryLivePhotoTagLayout.f130023g;
                if (galleryItem$LivePhotoMediaItem5 != null && (str = galleryItem$LivePhotoMediaItem5.f130043d) != null) {
                    str3 = str;
                }
                ajVar2.f212323d = str3;
                livePhotoUseStateEvent2.e();
                aVar.a(galleryLivePhotoTagLayout.f130020d == 0 ? 1 : 2, 1);
                g gVar3 = galleryLivePhotoTagLayout.f130026m;
                if (gVar3 != null) {
                    ((zy0.b) ((k2) gVar3).f339890b).c();
                }
            } else {
                m2.e("MicroMsg.GalleryLivePhotoTagLayout", galleryLivePhotoTagLayout.hashCode() + " error state", null);
            }
        }
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem6 = galleryLivePhotoTagLayout.f130023g;
        if (galleryItem$LivePhotoMediaItem6 != null && galleryItem$LivePhotoMediaItem6.f130038v == 6 && galleryItem$LivePhotoMediaItem6.f130039w == 1 && galleryItem$LivePhotoMediaItem6.D == 1) {
            o.e(galleryItem$LivePhotoMediaItem6, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.model.GalleryItem.LivePhotoMediaItem");
            if (galleryItem$LivePhotoMediaItem6.E == 0) {
                e eVar = e.f205880a;
                Context context = galleryLivePhotoTagLayout.getContext();
                o.f(context, "getContext(...)");
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_LIVE_PHOTO_MANUAL_ENABLE_SHOW_INT;
                boolean z16 = r2VarD.r(y2Var, 0) == 1;
                m2.j("MicroMsg.GalleryLivePhotoTeaDialogHelper", "checkShowTeachDialogWhenSelect >> " + z16, null);
                if (!z16) {
                    j1.u().d().x(y2Var, 1);
                    o3 o3Var = new o3(context, 2, 0);
                    o3Var.F = new d(o3Var);
                    o3Var.v(1);
                    o3Var.w(is4.a.r(context, R.string.f46425vi));
                    o3Var.i(R.layout.e9n);
                    o3Var.A();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/livephoto/ui/GalleryLivePhotoTagLayout$initBuildScene$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
