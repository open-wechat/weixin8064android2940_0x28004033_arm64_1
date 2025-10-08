package ub4;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import wq4.vp;

/* loaded from: classes7.dex */
public final class x extends c2 {

    /* renamed from: d */
    public final Context f371990d;

    /* renamed from: e */
    public final ArrayList f371991e;

    /* renamed from: f */
    public final u f371992f;

    public x(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f371990d = context;
        this.f371991e = new ArrayList();
        this.f371992f = new u(this);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f371991e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        View itemView = viewHolder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        ArrayList arrayList = this.f371991e;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        vp vpVar = (vp) obj;
        if (!vpVar.f412715g) {
            com.tencent.mm.protobuf.g gVar = vpVar.f412712d;
            if (!TextUtils.isEmpty(gVar == null ? "" : gVar.h(rv.f32703b))) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(itemView, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                itemView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(itemView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                MMEditText mMEditText = (MMEditText) itemView.findViewById(R.id.b62);
                mMEditText.setOnFocusChangeListener(new v(this, i16, mMEditText));
                com.tencent.mm.protobuf.g gVar2 = ((vp) arrayList.get(i16)).f412712d;
                mMEditText.setText(gVar2 != null ? gVar2.h(rv.f32703b) : "");
                return;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(itemView, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        itemView.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(itemView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f371990d).inflate(R.layout.a5_, parent, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new w((ViewGroup) viewInflate);
    }
}
