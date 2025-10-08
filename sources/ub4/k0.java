package ub4;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.vp;

/* loaded from: classes7.dex */
public final class k0 extends c2 {

    /* renamed from: d */
    public final int f371942d;

    /* renamed from: e */
    public final Context f371943e;

    /* renamed from: f */
    public final ArrayList f371944f;

    /* renamed from: g */
    public int f371945g;

    /* renamed from: h */
    public final /* synthetic */ g1 f371946h;

    public k0(g1 g1Var, int i16, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f371946h = g1Var;
        this.f371942d = i16;
        this.f371943e = context;
        this.f371944f = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f371944f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        View itemView = viewHolder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        ArrayList arrayList = this.f371944f;
        com.tencent.mm.protobuf.g gVar = ((vp) arrayList.get(i16)).f412712d;
        if (TextUtils.isEmpty(gVar == null ? "" : gVar.h(rv.f32703b)) || ((vp) arrayList.get(i16)).f412715g) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(itemView, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            itemView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(itemView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(itemView, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            itemView.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(itemView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.f371945g == i16) {
                v(itemView, (vp) arrayList.get(i16));
            } else {
                w(itemView);
            }
            TextView textView = (TextView) itemView.findViewById(R.id.b62);
            com.tencent.mm.protobuf.g gVar2 = ((vp) arrayList.get(i16)).f412712d;
            textView.setText(gVar2 == null ? "" : gVar2.h(rv.f32703b));
        }
        viewHolder.itemView.setOnClickListener(new i0(this, i16, this.f371946h));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f371943e).inflate(R.layout.a5r, parent, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new j0((ViewGroup) viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(android.view.View r11, wq4.vp r12) {
        /*
            r10 = this;
            if (r11 != 0) goto L3
            return
        L3:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            r1 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.add(r1)
            java.util.Collections.reverse(r0)
            java.lang.Object[] r3 = r0.toArray()
            java.lang.String r4 = "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter"
            java.lang.String r5 = "selectView"
            java.lang.String r6 = "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/CCTransResult;)V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setAlpha"
            java.lang.String r9 = "(F)V"
            r2 = r11
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r11.setAlpha(r0)
            java.lang.String r3 = "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter"
            java.lang.String r4 = "selectView"
            java.lang.String r5 = "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/CCTransResult;)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setAlpha"
            java.lang.String r8 = "(F)V"
            r2 = r11
            ie0.a.f(r2, r3, r4, r5, r6, r7, r8)
            r0 = 2131299332(0x7f090c04, float:1.8216662E38)
            android.view.View r11 = r11.findViewById(r0)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            if (r12 == 0) goto L5d
            boolean r12 = r12.f412715g
            r0 = 1
            if (r12 != r0) goto L5d
            goto L5e
        L5d:
            r0 = r1
        L5e:
            if (r0 == 0) goto L65
            r12 = 4
            r11.setVisibility(r12)
            goto L77
        L65:
            android.content.Context r12 = r11.getContext()
            r0 = 2131690948(0x7f0f05c4, float:1.9010954E38)
            r2 = -1
            android.graphics.drawable.Drawable r12 = com.tencent.mm.ui.gk.e(r12, r0, r2)
            r11.setImageDrawable(r12)
            r11.setVisibility(r1)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ub4.k0.v(android.view.View, wq4.vp):void");
    }

    public final void w(View view) {
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.5f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter", "unSelectView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter", "unSelectView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ((ImageView) view.findViewById(R.id.b64)).setVisibility(4);
    }
}
