package dj3;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f211940d;

    /* renamed from: e, reason: collision with root package name */
    public int f211941e;

    /* renamed from: f, reason: collision with root package name */
    public p f211942f;

    public d() {
        ArrayList arrayList = new ArrayList();
        this.f211940d = arrayList;
        zi3.j jVar = zi3.j.f445084a;
        arrayList.add(jVar.b(zi3.h.f445070e));
        arrayList.add(jVar.b(zi3.h.f445071f));
        arrayList.add(jVar.b(zi3.h.f445072g));
        arrayList.add(jVar.b(zi3.h.f445073h));
        arrayList.add(jVar.b(zi3.h.f445074i));
        arrayList.add(jVar.b(zi3.h.f445075m));
        arrayList.add(jVar.b(zi3.h.f445076n));
        arrayList.add(jVar.b(zi3.h.f445077o));
        arrayList.add(jVar.b(zi3.h.f445078p));
        arrayList.add(jVar.b(zi3.h.f445079q));
        arrayList.add(jVar.b(zi3.h.f445080r));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f211940d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((ImproveRecordMaasFilterItem) this.f211940d.get(i16)).f146488d.f261952d;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        o.g(holder, "holder");
        if (holder instanceof b) {
            if (this.f211941e == i16) {
                View view = ((b) holder).f211935d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = ((b) holder).f211935d;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Object obj = this.f211940d.get(i16);
            o.f(obj, "get(...)");
            ImproveRecordMaasFilterItem improveRecordMaasFilterItem = (ImproveRecordMaasFilterItem) obj;
            b bVar = (b) holder;
            bVar.f211937f.setText(improveRecordMaasFilterItem.f146490f);
            Drawable background = bVar.f211936e.getBackground();
            o.e(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(improveRecordMaasFilterItem.f146492h);
        } else if (holder instanceof a) {
            if (this.f211941e == 0) {
                View view3 = ((a) holder).f211934d;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view4 = ((a) holder).f211934d;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(4);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        holder.itemView.setOnClickListener(new c(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        hi3.l lVar = hi3.l.f261949e;
        if (i16 == 2) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bky, (ViewGroup) null);
            o.f(viewInflate, "inflate(...)");
            return new b(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.bkz, (ViewGroup) null);
        o.f(viewInflate2, "inflate(...)");
        return new a(viewInflate2);
    }
}
