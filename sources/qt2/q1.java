package qt2;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.SystemClock;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public WeakReference f339971d;

    /* renamed from: e */
    public WeakReference f339972e;

    /* renamed from: f */
    public WeakReference f339973f;

    /* renamed from: g */
    public WeakReference f339974g;

    /* renamed from: h */
    public LinkedList f339975h;

    /* renamed from: i */
    public String f339976i;

    /* renamed from: m */
    public WeakReference f339977m;

    /* renamed from: n */
    public boolean f339978n = false;

    public q1(p0 p0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        GalleryItem$MediaItem galleryItem$MediaItem;
        int iIndexOf;
        RecyclerView recyclerView;
        TextView textView;
        ImageFolderMgrView imageFolderMgrView;
        SystemClock.uptimeMillis();
        LinkedList linkedList = this.f339975h;
        if (linkedList != null) {
            linkedList.size();
        }
        LinkedList linkedList2 = this.f339975h;
        int i16 = AlbumPreviewUI.f130122b2;
        if (linkedList2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlbumPreviewUI", "[filterEditMediaItem] mMediaItems is null!", null);
        } else {
            HashSet hashSetH = ft2.p0.h();
            if (hashSetH == null || hashSetH.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "editedMediaSet is invalid.", null);
            } else {
                System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "[filterEditMediaItem] size:%s", Integer.valueOf(linkedList2.size()));
                Iterator it = hashSetH.iterator();
                while (it.hasNext() && -1 != (iIndexOf = linkedList2.indexOf((galleryItem$MediaItem = (GalleryItem$MediaItem) it.next())))) {
                    GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) linkedList2.get(iIndexOf);
                    if (galleryItem$MediaItem2 != null && galleryItem$MediaItem.f130051o.equals("edit") && !galleryItem$MediaItem2.f130051o.equals("edit")) {
                        linkedList2.set(iIndexOf, galleryItem$MediaItem);
                    }
                }
                System.currentTimeMillis();
            }
        }
        WeakReference weakReference = this.f339971d;
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlbumPreviewUI", "null == adapterRef", null);
            return;
        }
        a aVar = (a) weakReference.get();
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlbumPreviewUI", "null == adapter", null);
            return;
        }
        WeakReference weakReference2 = this.f339974g;
        if (weakReference2 == null || (recyclerView = (RecyclerView) weakReference2.get()) == null) {
            return;
        }
        ft2.y1 y1Var = ft2.y1.f233558d;
        y1Var.d(this.f339975h);
        boolean z16 = this.f339978n;
        ArrayList arrayList = aVar.f339700f;
        if (z16) {
            this.f339978n = false;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            LinkedList linkedList3 = this.f339975h;
            arrayList.clear();
            arrayList.addAll(linkedList3);
            aVar.notifyDataSetChanged();
            y1Var.b(ft2.o1.f233469d, 0, this.f339975h.size() <= 32 ? this.f339975h.size() : 32, aVar.C());
        } else {
            LinkedList linkedList4 = this.f339975h;
            int itemCount = (aVar.getItemCount() - aVar.x()) - aVar.f339710s.size();
            int size = linkedList4.size();
            if (itemCount < size) {
                arrayList.addAll(linkedList4.subList(itemCount, size));
                aVar.notifyItemRangeInserted(aVar.x() + itemCount, aVar.getItemCount());
            }
        }
        SystemClock.uptimeMillis();
        WeakReference weakReference3 = this.f339972e;
        if (weakReference3 == null) {
            return;
        }
        ProgressDialog progressDialog = (ProgressDialog) weakReference3.get();
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        rt2.p0 p0Var = (rt2.p0) zVar.a((AppCompatActivity) context).a(rt2.p0.class);
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "[NotifyMediaItemsChanged] cost:%s", Long.valueOf(System.currentTimeMillis() - AlbumPreviewUI.f130121a2));
            if (p0Var != null && p0Var.f349515m > 0) {
                p0Var.f349512g.A += System.currentTimeMillis() - p0Var.f349515m;
                p0Var.f349515m = 0L;
            }
        }
        WeakReference weakReference4 = this.f339977m;
        if (weakReference4 != null && (imageFolderMgrView = (ImageFolderMgrView) weakReference4.get()) != null) {
            imageFolderMgrView.setFavItemCount(this.f339975h.size());
        }
        if (this.f339973f == null || x8.K0(this.f339976i) || (textView = (TextView) this.f339973f.get()) == null) {
            return;
        }
        String strY = aVar.y(((GridLayoutManager) recyclerView.getLayoutManager()).w());
        if (x8.K0(strY) || !strY.equals("album_business_bubble_media_by_coordinate")) {
            return;
        }
        textView.setVisibility(0);
        textView.setText(this.f339976i.concat("\u9644\u8fd1\u7684\u7167\u7247\u548c\u89c6\u9891"));
        textView.postDelayed(new p1(this, textView), 2000L);
    }

    public String toString() {
        return super.toString() + "|NotifyMediaItemsChanged";
    }
}
