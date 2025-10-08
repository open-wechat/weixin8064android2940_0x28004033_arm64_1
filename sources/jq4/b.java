package jq4;

import android.app.ProgressDialog;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.pluginsdk.ui.pin.PinnedHeaderRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import ft2.o1;
import ft2.p0;
import ft2.y1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public WeakReference f282298d;

    /* renamed from: e */
    public WeakReference f282299e;

    /* renamed from: f */
    public WeakReference f282300f;

    /* renamed from: g */
    public LinkedList f282301g;

    /* renamed from: h */
    public boolean f282302h;

    @Override // java.lang.Runnable
    public void run() {
        GalleryItem$MediaItem galleryItem$MediaItem;
        int iIndexOf;
        PinnedHeaderRecyclerView pinnedHeaderRecyclerView;
        LinkedList linkedList = this.f282301g;
        if (linkedList != null && linkedList != null) {
            linkedList.size();
        }
        LinkedList linkedList2 = this.f282301g;
        if (linkedList2 == null) {
            m2.e("FS.AlbumFileUIC", "[filterEditMediaItem] mMediaItems is null!", null);
        } else {
            HashSet hashSetH = p0.h();
            if (hashSetH == null || hashSetH.isEmpty()) {
                m2.j("FS.AlbumFileUIC", "editedMediaSet is invalid.", null);
            } else {
                System.currentTimeMillis();
                m2.j("FS.AlbumFileUIC", "[filterEditMediaItem] size:%s", Integer.valueOf(linkedList2.size()));
                Iterator it = hashSetH.iterator();
                while (it.hasNext() && -1 != (iIndexOf = linkedList2.indexOf((galleryItem$MediaItem = (GalleryItem$MediaItem) it.next())))) {
                    Object obj = linkedList2.get(iIndexOf);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) obj;
                    if (kotlin.jvm.internal.o.b(galleryItem$MediaItem.f130051o, "edit") && !kotlin.jvm.internal.o.b(galleryItem$MediaItem2.f130051o, "edit")) {
                        linkedList2.set(iIndexOf, galleryItem$MediaItem);
                    }
                }
                System.currentTimeMillis();
            }
        }
        WeakReference weakReference = this.f282298d;
        if (weakReference == null) {
            m2.s("FS.AlbumFileUIC", "null == adapterRef", null);
            return;
        }
        iq4.q qVar = weakReference != null ? (iq4.q) weakReference.get() : null;
        if (qVar == null) {
            m2.s("FS.AlbumFileUIC", "null == adapter", null);
            return;
        }
        WeakReference weakReference2 = this.f282300f;
        if (weakReference2 == null || weakReference2 == null || (pinnedHeaderRecyclerView = (PinnedHeaderRecyclerView) weakReference2.get()) == null || this.f282299e == null) {
            return;
        }
        LinkedList linkedList3 = this.f282301g;
        if (linkedList3 != null) {
            y1 y1Var = y1.f233558d;
            y1 y1Var2 = y1.f233558d;
            y1Var2.d(linkedList3);
            if (this.f282302h) {
                this.f282302h = false;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(pinnedHeaderRecyclerView, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/AlbumFileUIC$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                pinnedHeaderRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(pinnedHeaderRecyclerView, "com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/AlbumFileUIC$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                qVar.f272050g.clear();
                qVar.f272050g.addAll(qVar.w(linkedList3));
                qVar.notifyDataSetChanged();
                y1Var2.b(o1.f233469d, 0, linkedList3.size() <= 32 ? linkedList3.size() : 32, qVar.y());
            } else {
                ArrayList arrayListV = qVar.v(qVar.f272050g);
                qVar.f272050g = arrayListV;
                int size = arrayListV.size();
                int size2 = linkedList3.size();
                if (size < size2) {
                    ArrayList arrayList2 = new ArrayList();
                    for (GalleryItem$MediaItem galleryItem$MediaItem3 : linkedList3.subList(size, size2)) {
                        if (galleryItem$MediaItem3 != null) {
                            arrayList2.add(galleryItem$MediaItem3);
                        }
                    }
                    qVar.f272050g.addAll(arrayList2);
                    qVar.f272050g = qVar.w(qVar.f272050g);
                    qVar.notifyDataSetChanged();
                }
            }
        }
        WeakReference weakReference3 = this.f282299e;
        ProgressDialog progressDialog = weakReference3 != null ? (ProgressDialog) weakReference3.get() : null;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        progressDialog.dismiss();
        m2.j("FS.AlbumFileUIC", "[NotifyMediaItemsChanged] cost:%s", Long.valueOf(System.currentTimeMillis() - h.C));
    }

    public String toString() {
        return super.toString() + "|NotifyMediaItemsChanged";
    }
}
