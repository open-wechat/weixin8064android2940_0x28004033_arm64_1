package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.k72;

/* loaded from: classes9.dex */
public final class n6 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final f8 f142515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t6 f142516f;

    public n6(t6 t6Var, f8 f8Var) {
        this.f142516f = t6Var;
        this.f142515e = f8Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45341c53;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        k72 k72Var;
        View viewN;
        l6 item = (l6) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (list != null) {
            if (list.contains(1)) {
                View viewN2 = holder.n(R.id.f43057mi3);
                if (viewN2 != null) {
                    int i18 = item.f142463g ? 0 : 4;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i18));
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackDataConvert;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackDataConvert;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN3 = holder.n(R.id.lby);
                if (viewN3 != null) {
                    viewN3.setScaleX(item.f142463g ? 1.0f - item.f142464h : 1.0f);
                }
            }
            if (!list.contains(2) || (viewN = holder.n(R.id.lby)) == null) {
                return;
            }
            viewN.setScaleX(item.f142463g ? 1.0f - item.f142464h : 1.0f);
            return;
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.o7z);
        if (textView != null && (k72Var = item.f142461e) != null) {
            int integer = k72Var.getInteger(1);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(db3.d0.c(integer));
            sb6.append('s');
            textView.setText(sb6.toString());
        }
        View viewFindViewById = holder.itemView.findViewById(R.id.f43057mi3);
        if (viewFindViewById != null) {
            if (item.f142463g) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackDataConvert;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackDataConvert;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackDataConvert;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackDataConvert;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        holder.itemView.setOnClickListener(new m6(this, i16));
        View viewN4 = holder.n(R.id.lby);
        t6 t6Var = this.f142516f;
        viewN4.setPivotX(t6Var.f142649i);
        if (item.f142463g) {
            viewN4.setScaleX(1.0f - item.f142464h);
        } else {
            viewN4.setScaleX(1.0f);
        }
        ImageView imageView = (ImageView) holder.n(R.id.cl7);
        imageView.setImageDrawable(null);
        if (i16 >= t6Var.f142647g.size()) {
            return;
        }
        Object obj = t6Var.f142647g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        x64.f fVar = (x64.f) obj;
        boolean z17 = item.f142462f;
        da3.i1 i1Var = da3.i1.f209471a;
        if (z17) {
            String path = fVar.f342884t;
            kotlin.jvm.internal.o.f(path, "path");
            if (path.length() > 0) {
                String str = fVar.f342884t;
                String thumbFilePath = i1Var.b("thumb_" + fVar.f342884t.hashCode());
                y10.j0 j0Var = (y10.j0) bv4.n0.c(y10.j0.class);
                kotlin.jvm.internal.o.d(str);
                long jHashCode = str.hashCode();
                ((at2.i) j0Var).getClass();
                kotlin.jvm.internal.o.g(thumbFilePath, "thumbFilePath");
                qt2.g6.a(imageView, 2, thumbFilePath, str, jHashCode, i16, 0L);
                return;
            }
        }
        String thumbUrl = fVar.f342872h;
        kotlin.jvm.internal.o.f(thumbUrl, "thumbUrl");
        if (!(thumbUrl.length() > 0)) {
            imageView.setImageDrawable(null);
            return;
        }
        wu0.f fVar2 = new wu0.f();
        fVar2.f417285f = i1Var.b("thumb_" + fVar.f342883s);
        fVar2.f417281b = true;
        fVar2.f417280a = true;
        vu0.a.b().h(fVar.f342872h + fVar.f342873i, imageView, fVar2.a());
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
