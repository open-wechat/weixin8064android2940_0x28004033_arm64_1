package tb4;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class x extends ki3.a {

    /* renamed from: f */
    public final RecyclerView f363344f;

    /* renamed from: g */
    public final ArrayList f363345g;

    /* renamed from: h */
    public q f363346h;

    /* renamed from: i */
    public long f363347i;

    /* renamed from: m */
    public di5.p f363348m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(RecyclerView recycler, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(recycler, "recycler");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363344f = recycler;
        ArrayList arrayList = new ArrayList();
        this.f363345g = arrayList;
        recycler.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recycler.getContext());
        linearLayoutManager.Q(0);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recycler.setLayoutManager(linearLayoutManager);
        recycler.setItemAnimator(new androidx.recyclerview.widget.z());
        recycler.N(new v(this));
        q qVar = new q(this);
        this.f363346h = qVar;
        qVar.f376499d = arrayList;
        qVar.notifyDataSetChanged();
        q qVar2 = this.f363346h;
        if (qVar2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        new androidx.recyclerview.widget.f1(new t(this, qVar2)).h(recycler);
        androidx.recyclerview.widget.c2 c2Var = this.f363346h;
        if (c2Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        recycler.setAdapter(c2Var);
        q qVar3 = this.f363346h;
        if (qVar3 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        qVar3.f376500e = new w(this);
        recycler.setVisibility(0);
    }

    public final void A(int i16) {
        ArrayList arrayList = this.f363345g;
        boolean z16 = false;
        if (i16 >= 0 && i16 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) arrayList.get(i16);
            this.f363347i = galleryItem$MediaItem.f130047h;
            Bundle bundle = new Bundle();
            bundle.putParcelable("PARAM_VLOG_MULTI_IMAGE_SELECT_VALUE", galleryItem$MediaItem);
            this.f289929d.l(ui3.y.T1, bundle);
        }
    }

    public final void B(ArrayList list) {
        kotlin.jvm.internal.o.g(list, "list");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditFooterRecyclerPlugin", "updateList = " + list.size(), null);
        ArrayList arrayList = this.f363345g;
        arrayList.clear();
        arrayList.addAll(list);
        q qVar = this.f363346h;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        qVar.f376499d = arrayList;
        qVar.notifyDataSetChanged();
        q qVar2 = this.f363346h;
        if (qVar2 != null) {
            qVar2.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // ki3.r2
    public void onDetach() {
        q qVar = this.f363346h;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        int size = qVar.f376499d.size();
        qVar.f376499d.clear();
        qVar.notifyItemRangeRemoved(0, size);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f363344f.setVisibility(i16);
    }

    public final int z() {
        int i16 = 0;
        for (Object obj : this.f363345g) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((GalleryItem$MediaItem) obj).f130047h == this.f363347i) {
                return i16;
            }
            i16 = i17;
        }
        return 0;
    }
}
