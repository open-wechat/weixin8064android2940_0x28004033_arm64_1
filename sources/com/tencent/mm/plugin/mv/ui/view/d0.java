package com.tencent.mm.plugin.mv.ui.view;

import android.app.ProgressDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f142993d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f142994e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f142995f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f142996g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f142997h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f142998i;

    public d0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f142998i = musicMVCardChooseView;
    }

    @Override // java.lang.Runnable
    public void run() {
        GalleryItem$MediaItem galleryItem$MediaItem;
        int iIndexOf;
        RecyclerView recyclerView;
        String str;
        LinkedList linkedList = this.f142996g;
        if (linkedList != null) {
            linkedList.size();
        }
        int i16 = MusicMVCardChooseView.f142803u1;
        LinkedList linkedList2 = this.f142996g;
        if (linkedList2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMVCardChooseView", "[filterEditMediaItem] mMediaItems is null!", null);
        } else {
            ((ft2.q0) ((ft2.h1) bv4.n0.c(ft2.h1.class))).getClass();
            HashSet hashSetH = ft2.p0.h();
            kotlin.jvm.internal.o.f(hashSetH, "getEditedMediaItemSet(...)");
            if (hashSetH.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "editedMediaSet is invalid.", null);
            } else {
                System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "[filterEditMediaItem] size:%s", Integer.valueOf(linkedList2.size()));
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
        WeakReference weakReference = this.f142993d;
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mv.MusicMVCardChooseView", "null == adapterRef", null);
            return;
        }
        cb3.t tVar = (cb3.t) weakReference.get();
        if (tVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mv.MusicMVCardChooseView", "null == adapter", null);
            return;
        }
        WeakReference weakReference2 = this.f142995f;
        if (weakReference2 == null || (recyclerView = (RecyclerView) weakReference2.get()) == null || this.f142994e == null) {
            return;
        }
        LinkedList linkedList3 = this.f142996g;
        if (linkedList3 != null) {
            ((ft2.z1) ((ft2.p1) bv4.n0.c(ft2.p1.class))).getClass();
            ft2.y1 y1Var = ft2.y1.f233558d;
            y1Var.d(linkedList3);
            boolean z16 = this.f142997h;
            ArrayList arrayList = tVar.f21785e;
            if (z16) {
                this.f142997h = false;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                str = "MicroMsg.Mv.MusicMVCardChooseView";
                ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$NotifyMediaItemsChanged", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                arrayList.clear();
                arrayList.addAll(linkedList3);
                tVar.notifyDataSetChanged();
                ft2.p1 p1Var = (ft2.p1) bv4.n0.c(ft2.p1.class);
                ft2.o1 o1Var = ft2.o1.f233469d;
                int size = linkedList3.size() <= 32 ? linkedList3.size() : 32;
                int iW = tVar.w();
                ((ft2.z1) p1Var).getClass();
                y1Var.b(o1Var, 0, size, iW);
            } else {
                str = "MicroMsg.Mv.MusicMVCardChooseView";
                int itemCount = tVar.getItemCount();
                LinkedList linkedList4 = tVar.f21789i;
                int size2 = itemCount - linkedList4.size();
                int size3 = linkedList3.size();
                if (size2 < size3) {
                    arrayList.addAll(linkedList3.subList(size2, size3));
                    tVar.notifyItemRangeInserted(linkedList4.size() + size2, tVar.getItemCount());
                }
            }
        } else {
            str = "MicroMsg.Mv.MusicMVCardChooseView";
        }
        WeakReference weakReference3 = this.f142994e;
        ProgressDialog progressDialog = weakReference3 != null ? (ProgressDialog) weakReference3.get() : null;
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i17 = MusicMVCardChooseView.f142803u1;
            com.tencent.mm.sdk.platformtools.m2.j(str, "[NotifyMediaItemsChanged] cost:%s", Long.valueOf(jCurrentTimeMillis - 0));
        }
        ((c1) this.f142998i.f142826t1).invoke();
    }

    public String toString() {
        return super.toString() + "|NotifyMediaItemsChanged";
    }
}
