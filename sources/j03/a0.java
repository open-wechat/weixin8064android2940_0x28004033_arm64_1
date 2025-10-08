package j03;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import ft2.h1;
import ft2.p0;
import ft2.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import rd5.t0;

/* loaded from: classes10.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public WeakReference f275289d;

    /* renamed from: e */
    public WeakReference f275290e;

    /* renamed from: f */
    public WeakReference f275291f;

    /* renamed from: g */
    public LinkedList f275292g;

    /* renamed from: h */
    public boolean f275293h = false;

    /* renamed from: i */
    public boolean f275294i = false;

    public a0(r rVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        GalleryItem$MediaItem galleryItem$MediaItem;
        int iIndexOf;
        RecyclerView recyclerView;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Object[] objArr = new Object[1];
        LinkedList linkedList = this.f275292g;
        objArr[0] = Integer.valueOf(linkedList == null ? -1 : linkedList.size());
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "[NotifyMediaItemsChanged], size %d", objArr);
        LinkedList linkedList2 = this.f275292g;
        if (linkedList2 == null) {
            m2.e("MicroMsg.LiteAppAlbumViewImpl", "[filterEditMediaItem] mMediaItems is null!", null);
        } else {
            ((q0) ((h1) n0.c(h1.class))).getClass();
            HashSet hashSetH = p0.h();
            kotlin.jvm.internal.o.f(hashSetH, "getEditedMediaItemSet(...)");
            if (hashSetH.isEmpty()) {
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "editedMediaSet is invalid.", null);
            } else {
                System.currentTimeMillis();
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "[filterEditMediaItem] size:%s", Integer.valueOf(linkedList2.size()));
                Iterator it = hashSetH.iterator();
                while (it.hasNext() && -1 != (iIndexOf = linkedList2.indexOf((galleryItem$MediaItem = (GalleryItem$MediaItem) it.next())))) {
                    GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) linkedList2.get(iIndexOf);
                    if (galleryItem$MediaItem2 != null && "edit".equals(galleryItem$MediaItem.f130051o) && !"edit".equals(galleryItem$MediaItem2.f130051o)) {
                        linkedList2.set(iIndexOf, galleryItem$MediaItem);
                    }
                }
                System.currentTimeMillis();
            }
        }
        WeakReference weakReference = this.f275289d;
        if (weakReference == null) {
            m2.s("MicroMsg.LiteAppAlbumViewImpl", "null == adapterRef", null);
            return;
        }
        n nVar = (n) weakReference.get();
        if (nVar == null) {
            m2.s("MicroMsg.LiteAppAlbumViewImpl", "null == adapter", null);
            return;
        }
        WeakReference weakReference2 = this.f275290e;
        if (weakReference2 == null || (recyclerView = (RecyclerView) weakReference2.get()) == null) {
            return;
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "isSwitchAlbum: %s needClearSelected\uff1a%b.", Boolean.valueOf(this.f275293h), Boolean.valueOf(this.f275294i));
        if (this.f275293h) {
            this.f275293h = false;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumViewImpl$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            if (this.f275294i) {
                LinkedList linkedList3 = this.f275292g;
                nVar.f275322f.clear();
                nVar.f275323g.clear();
                nVar.f275322f.addAll(linkedList3);
                nVar.notifyDataSetChanged();
                ArrayList arrayList2 = nVar.f275323g;
                WeakReference weakReference3 = this.f275291f;
                if (weakReference3 != null && weakReference3.get() != null) {
                    ((p) this.f275291f.get()).n(arrayList2);
                }
            } else {
                LinkedList linkedList4 = this.f275292g;
                ArrayList arrayList3 = nVar.f275322f;
                arrayList3.clear();
                arrayList3.addAll(linkedList4);
                nVar.notifyDataSetChanged();
                ((q0) ((h1) n0.c(h1.class))).getClass();
                p0.l().addAll(nVar.f275323g);
            }
        } else {
            LinkedList linkedList5 = this.f275292g;
            int itemCount = (nVar.getItemCount() - nVar.w()) - nVar.f275328o.size();
            int size = linkedList5.size();
            if (itemCount < size) {
                nVar.f275322f.addAll(linkedList5.subList(itemCount, size));
                nVar.notifyItemRangeInserted(nVar.w() + itemCount, nVar.getItemCount());
            }
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "[NotifyMediaItemsChanged] adapter set data, cost %s ms", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        if (((p) this.f275291f.get()).f275349o) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "needOnAlbumChangeNotify!", null);
            ((p) this.f275291f.get()).f275349o = false;
            p pVar = (p) this.f275291f.get();
            pVar.getClass();
            ((t0) t0.f344539d).h(new r(pVar), "liteappphotoalbum_onalbumchanged");
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "[NotifyMediaItemsChanged] finish", null);
    }

    public String toString() {
        return super.toString() + "|NotifyMediaItemsChanged";
    }
}
