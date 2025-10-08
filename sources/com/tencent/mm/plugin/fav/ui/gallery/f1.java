package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import vz1.d2;
import vz1.g3;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class f1 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f95356d;

    /* renamed from: e, reason: collision with root package name */
    public final List f95357e;

    /* renamed from: f, reason: collision with root package name */
    public wu0.g f95358f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f95359g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f95360h;

    /* renamed from: i, reason: collision with root package name */
    public u0 f95361i;

    /* renamed from: m, reason: collision with root package name */
    public t0 f95362m;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f95364o;

    /* renamed from: p, reason: collision with root package name */
    public final fa f95365p;

    /* renamed from: s, reason: collision with root package name */
    public x0 f95368s;

    /* renamed from: n, reason: collision with root package name */
    public vl0 f95363n = new vl0();

    /* renamed from: q, reason: collision with root package name */
    public final g3 f95366q = new p0(this);

    /* renamed from: r, reason: collision with root package name */
    public boolean f95367r = false;

    public f1(Context context, List list, int i16, h1 h1Var, fa faVar, Runnable runnable) {
        this.f95357e = null;
        this.f95358f = null;
        this.f95359g = true;
        this.f95357e = list;
        this.f95359g = rg0.j1.u().l();
        this.f95356d = context;
        this.f95365p = faVar;
        this.f95364o = runnable;
        wu0.f fVar = new wu0.f();
        fVar.f417288i = 1;
        fVar.f417301v = true;
        fVar.f417290k = is4.a.B(context) / i16;
        fVar.f417289j = is4.a.B(context) / i16;
        fVar.f417296q = R.color.a0y;
        this.f95358f = fVar.a();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f95357e.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 == getItemCount() - 1) {
            return 52445;
        }
        return v(i16).f95460c;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        if (list == null || list.size() <= 0 || !(h3Var instanceof e1)) {
            super.onBindViewHolder(h3Var, i16, list);
            return;
        }
        if (((Integer) list.get(0)).intValue() == 0) {
            e1 e1Var = (e1) h3Var;
            e1Var.f95352i.setChecked(false);
            e1Var.f95352i.setVisibility(0);
            View view = e1Var.f95353m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        e1 e1Var2 = (e1) h3Var;
        e1Var2.f95352i.setChecked(false);
        e1Var2.f95352i.setVisibility(8);
        View view2 = e1Var2.f95353m;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return i16 == Integer.MAX_VALUE ? new r0(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ab6, viewGroup, false)) : i16 == 52445 ? new s0(LayoutInflater.from(a3.f181960a).inflate(R.layout.f44853ab4, (ViewGroup) null)) : new e1(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ab7, viewGroup, false));
    }

    public w0 v(int i16) {
        if (i16 < 0) {
            return null;
        }
        List list = this.f95357e;
        if (i16 > list.size() - 1) {
            return null;
        }
        return (w0) list.get(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Throwable {
        String strA;
        boolean z16;
        boolean z17 = this.f95359g;
        if (!z17) {
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "[onBindViewHolder] isSDCardAvailable:%s", Boolean.valueOf(z17));
            return;
        }
        w0 w0VarV = v(i16);
        if (h3Var.getItemViewType() == Integer.MAX_VALUE) {
            r0 r0Var = (r0) h3Var;
            int itemCount = getItemCount() - 1;
            TextView textView = r0Var.f95438d;
            if (i16 != itemCount) {
                if (com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(v(i16 + 1).f95461d)) == com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(w0VarV.f95461d))) {
                    textView.setVisibility(0);
                    r0Var.f95438d.setText(com.tencent.mm.ui.gridviewheaders.a.e().c(new Date(w0VarV.f95461d), this.f95356d));
                    boolean z18 = this.f95360h;
                    ProgressBar progressBar = r0Var.f95439e;
                    if (z18) {
                        progressBar.setVisibility(0);
                        return;
                    } else {
                        progressBar.setVisibility(8);
                        return;
                    }
                }
            }
            textView.setVisibility(8);
            return;
        }
        if (h3Var.getItemViewType() == 52445) {
            if (getItemCount() > 1) {
                View view = h3Var.itemView;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = h3Var.itemView;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            m2.j("MicroMsg.MediaHistoryGalleryAdapter", "[onBindViewHolder] show view type ending view", null);
            return;
        }
        e1 e1Var = (e1) h3Var;
        e1Var.f95347d.setTag(R.id.dug, Integer.valueOf(i16));
        e1Var.f95353m.setTag(Integer.valueOf(i16));
        boolean z19 = w0VarV.f95463f;
        ImageView imageView = e1Var.f95347d;
        boolean z26 = w0VarV.f95462e;
        j0 j0Var = w0VarV.f95459b;
        if (z19) {
            if (w6.k(j0Var.a())) {
                vu0.a aVarB = vu0.a.b();
                String str = w0VarV.f95458a;
                wu0.f fVar = new wu0.f();
                fVar.f417301v = true;
                fVar.f417296q = R.color.a0y;
                aVarB.h(str, imageView, fVar.a());
            } else {
                fa faVar = this.f95365p;
                ImageView imageView2 = e1Var.f95347d;
                zk0 zk0Var = j0Var.f95396b;
                d2 d2Var = j0Var.f95395a;
                wu0.g gVar = this.f95358f;
                faVar.e(imageView2, zk0Var, d2Var, R.color.a0y, gVar.f417314i, gVar.f417315j);
            }
        } else {
            if (j0Var == null) {
                m2.e("MicroMsg.MediaHistoryGalleryAdapter", "[getImagePath] msg is null !", null);
                strA = "";
            } else {
                strA = j0Var.a();
            }
            w0VarV.f95458a = strA;
            if (w6.k(strA)) {
                vu0.a.b().h(w0VarV.f95458a, imageView, this.f95358f);
            } else if (z26) {
                fa faVar2 = this.f95365p;
                ImageView imageView3 = e1Var.f95347d;
                zk0 zk0Var2 = j0Var.f95396b;
                d2 d2Var2 = j0Var.f95395a;
                wu0.g gVar2 = this.f95358f;
                faVar2.e(imageView3, zk0Var2, d2Var2, R.color.a0y, gVar2.f417314i, gVar2.f417315j);
            } else {
                ImageView imageView4 = e1Var.f95347d;
                zk0 zk0Var3 = j0Var.f95396b;
                d2 d2Var3 = j0Var.f95395a;
                wu0.g gVar3 = this.f95358f;
                fa.d(imageView4, R.color.a0y, zk0Var3, d2Var3, false, gVar3.f417314i, gVar3.f417315j);
            }
        }
        TextView textView2 = e1Var.f95349f;
        if (z26) {
            View view3 = e1Var.f95348e;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(0);
            String str2 = w0VarV.f95464g.f95455a;
            boolean z27 = x8.f182599a;
            textView2.setText(str2 != null ? str2 : "");
        } else {
            textView2.setVisibility(8);
            View view4 = e1Var.f95348e;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        imageView.getViewTreeObserver().addOnGlobalLayoutListener(new q0(this, e1Var));
        boolean z28 = this.f95367r;
        ImageView imageView5 = e1Var.f95350g;
        CheckBox checkBox = e1Var.f95352i;
        if (z28) {
            View view5 = e1Var.f95353m;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            checkBox.setVisibility(0);
            n0 n0Var = l0.f95401a;
            if (j0Var == null) {
                n0Var.getClass();
            } else {
                Iterator it = n0Var.f95407a.iterator();
                while (it.hasNext()) {
                    if (((j0) it.next()).f95396b.T.equals(j0Var.f95396b.T)) {
                        z16 = true;
                        break;
                    }
                }
            }
            z16 = false;
            if (z16) {
                imageView5.setVisibility(0);
                checkBox.setChecked(true);
                return;
            } else {
                imageView5.setVisibility(8);
                checkBox.setChecked(false);
                return;
            }
        }
        imageView5.setVisibility(8);
        View view6 = e1Var.f95353m;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        checkBox.setVisibility(8);
    }
}
