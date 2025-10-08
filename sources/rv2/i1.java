package rv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import qt2.g6;

/* loaded from: classes6.dex */
public class i1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f349835d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f349836e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f349837f;

    /* renamed from: g, reason: collision with root package name */
    public int f349838g;

    /* renamed from: h, reason: collision with root package name */
    public int f349839h;

    /* renamed from: i, reason: collision with root package name */
    public b1 f349840i;

    /* renamed from: m, reason: collision with root package name */
    public final View.OnClickListener f349841m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ GameLocalGalleryView f349842n;

    public i1(GameLocalGalleryView gameLocalGalleryView, Context context) {
        this.f349842n = gameLocalGalleryView;
        ArrayList arrayList = new ArrayList();
        this.f349835d = arrayList;
        this.f349836e = new ArrayList();
        this.f349841m = new h1(this);
        this.f349837f = context;
        arrayList.add(new GalleryItem$ImageMediaItem());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLocalMediaView", "RecycleViewAdapter", null);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f349835d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLocalMediaView", "getItemCount, count : %d", Integer.valueOf(arrayList.size()));
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        j1 j1Var = (j1) h3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLocalMediaView", "onBindViewHolder", null);
        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) this.f349835d.get(i16);
        if (galleryItem$MediaItem == null) {
            return;
        }
        j1Var.f349850d.setVisibility(0);
        int type = galleryItem$MediaItem.getType();
        RelativeLayout relativeLayout = j1Var.f349852f;
        if (type == 2) {
            relativeLayout.setVisibility(0);
            ((x10.g0) ((y10.t0) bv4.n0.c(y10.t0.class))).getClass();
            qt2.b0.a(j1Var.f349853g, (GalleryItem$VideoMediaItem) galleryItem$MediaItem);
        } else {
            relativeLayout.setVisibility(8);
        }
        boolean zEqualsIgnoreCase = galleryItem$MediaItem.f130051o.equalsIgnoreCase("edit");
        ImageView imageView = j1Var.f349857n;
        if (zEqualsIgnoreCase) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        String strN = galleryItem$MediaItem.n();
        String str = galleryItem$MediaItem.f130043d;
        if (x8.K0(strN) && x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLocalMediaView", "null or nil filepath: " + i16, null);
            return;
        }
        int type2 = galleryItem$MediaItem.getType();
        CheckBox checkBox = j1Var.f349854h;
        if (type2 == 1) {
            View view = j1Var.f349855i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/game/media/GameLocalGalleryView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/game/media/GameLocalGalleryView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            checkBox.setVisibility(0);
            j1Var.f349855i.setTag(R.id.jdi, Integer.valueOf(i16));
        } else {
            View view2 = j1Var.f349855i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/game/media/GameLocalGalleryView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/game/media/GameLocalGalleryView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            checkBox.setVisibility(8);
        }
        y10.u0 u0Var = (y10.u0) bv4.n0.c(y10.u0.class);
        ImageView imageView2 = j1Var.f349851e;
        int type3 = galleryItem$MediaItem.getType();
        long j16 = galleryItem$MediaItem.f130047h;
        c1 c1Var = new c1(this, j1Var.f349850d);
        long j17 = galleryItem$MediaItem.f130048i;
        ((x10.i0) u0Var).getClass();
        g6.b(imageView2, type3, strN, str, j16, -1, c1Var, j17);
        boolean zContains = this.f349836e.contains(galleryItem$MediaItem);
        ImageView imageView3 = j1Var.f349856m;
        if (zContains) {
            checkBox.setChecked(true);
            imageView3.setVisibility(0);
            imageView3.setBackgroundResource(R.color.t_);
        } else {
            checkBox.setChecked(false);
            imageView3.setVisibility(0);
            imageView3.setBackgroundResource(R.color.f36095uj);
        }
        j1Var.itemView.setOnClickListener(new d1(this, galleryItem$MediaItem));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLocalMediaView", "onCreateViewHolder", null);
        j1 j1Var = new j1(this.f349842n, LayoutInflater.from(this.f349837f).inflate(R.layout.bgx, viewGroup, false));
        j1Var.f349855i.setOnClickListener(this.f349841m);
        return j1Var;
    }

    public ArrayList v() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f349836e.iterator();
        while (it.hasNext()) {
            arrayList.add(((GalleryItem$MediaItem) it.next()).f130043d);
        }
        return arrayList;
    }
}
