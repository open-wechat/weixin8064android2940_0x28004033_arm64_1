package com.tencent.mm.ui.chatting.presenter;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f189937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f189938e;

    public j1(k1 k1Var, LinkedList linkedList) {
        this.f189938e = k1Var;
        this.f189937d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        k1 k1Var = this.f189938e;
        ArrayList arrayList = k1Var.f189950f.f190016e;
        LinkedList linkedList = this.f189937d;
        arrayList.addAll(0, linkedList);
        u1 u1Var = k1Var.f189950f;
        u1Var.f190027s = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[loadData] %s", Integer.valueOf(u1Var.f190016e.size()));
        ox4.d dVar = k1Var.f189950f.f190015d;
        if (dVar != null) {
            boolean z16 = k1Var.f189948d;
            int size = linkedList.size();
            MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) dVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryUI", "[onDataLoaded] isFirst:%s addCount:%s mIntentPos:%s", Boolean.valueOf(z16), Integer.valueOf(size), Integer.valueOf(mediaHistoryGalleryUI.f188767q));
            if (z16) {
                mediaHistoryGalleryUI.N6(false, null);
                mediaHistoryGalleryUI.f188760g.getAdapter().notifyDataSetChanged();
                int i16 = mediaHistoryGalleryUI.f188767q;
                if (i16 > 0) {
                    if (i16 % 4 == 0) {
                        mediaHistoryGalleryUI.f188767q = i16 + 1;
                    }
                    int itemCount = mediaHistoryGalleryUI.f188760g.getAdapter().getItemCount();
                    RecyclerView recyclerView = mediaHistoryGalleryUI.f188760g;
                    int iMin = Math.min(itemCount - 1, mediaHistoryGalleryUI.f188767q);
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(iMin));
                    Collections.reverse(arrayList2);
                    ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "onDataLoaded", "(ZI)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(recyclerView, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "onDataLoaded", "(ZI)V", "Undefined", "scrollToPosition", "(I)V");
                } else {
                    int itemCount2 = mediaHistoryGalleryUI.f188760g.getAdapter().getItemCount();
                    RecyclerView recyclerView2 = mediaHistoryGalleryUI.f188760g;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(itemCount2 - 1));
                    Collections.reverse(arrayList3);
                    ie0.a.d(recyclerView2, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "onDataLoaded", "(ZI)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView2.Z0(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(recyclerView2, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "onDataLoaded", "(ZI)V", "Undefined", "scrollToPosition", "(I)V");
                }
                if (size <= 0) {
                    mediaHistoryGalleryUI.f188764n.setVisibility(0);
                    mediaHistoryGalleryUI.f188760g.setVisibility(8);
                    mediaHistoryGalleryUI.f188764n.setTextColor(is4.a.d(mediaHistoryGalleryUI, R.color.aaw));
                    mediaHistoryGalleryUI.f188764n.setText(mediaHistoryGalleryUI.getString(R.string.b5e));
                } else {
                    mediaHistoryGalleryUI.f188764n.setVisibility(8);
                    mediaHistoryGalleryUI.f188760g.setVisibility(0);
                }
            } else if (mediaHistoryGalleryUI.f188760g.D0()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaHistoryGalleryUI", "[onDataLoaded] isComputingLayout ", null);
            } else if (size > 0) {
                mediaHistoryGalleryUI.f188760g.getAdapter().notifyItemRangeInserted(0, size);
                mediaHistoryGalleryUI.f188760g.getAdapter().notifyItemRangeChanged(size, mediaHistoryGalleryUI.f188775y + size);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryUI", "onDataLoading notifyItemRangeChanged:%s", Integer.valueOf(mediaHistoryGalleryUI.f188775y + size));
            } else {
                mediaHistoryGalleryUI.f188760g.getAdapter().notifyItemChanged(0);
            }
        }
        k1Var.f189950f.f190020i.f186748o = false;
    }
}
