package uw4;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import tb4.q;
import tb4.w;
import tb4.x;
import ui3.y;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f376495d;

    /* renamed from: e */
    public final /* synthetic */ d f376496e;

    public a(d dVar, e eVar) {
        this.f376496e = dVar;
        this.f376495d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/adapter/RecyclerViewAdapterBase$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f376496e;
        if (dVar.f376500e != null) {
            e eVar = this.f376495d;
            int adapterPosition = ((e) ((RecyclerView) eVar.itemView.getParent()).l0(eVar.itemView)).getAdapterPosition();
            if (adapterPosition < 0) {
                m2.e("MicroMsg.RecyclerViewAdapterBase", "[onBindViewHolder#setOnClickListener] pos=%s", Integer.valueOf(adapterPosition));
                ie0.a.h(this, "com/tencent/mm/ui/base/adapter/RecyclerViewAdapterBase$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            c cVar = dVar.f376500e;
            Object objV = dVar.v(adapterPosition);
            w wVar = (w) cVar;
            wVar.getClass();
            GalleryItem$MediaItem item = (GalleryItem$MediaItem) objV;
            o.g(view, "view");
            o.g(item, "item");
            long j16 = item.f130047h;
            x xVar = wVar.f363339a;
            xVar.f363347i = j16;
            q qVar = xVar.f363346h;
            if (qVar == null) {
                o.o("adapter");
                throw null;
            }
            qVar.notifyDataSetChanged();
            Bundle bundle = new Bundle();
            bundle.putParcelable("PARAM_VLOG_MULTI_IMAGE_SELECT_VALUE", item);
            xVar.f289929d.l(y.T1, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/adapter/RecyclerViewAdapterBase$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
