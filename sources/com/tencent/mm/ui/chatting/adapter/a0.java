package com.tencent.mm.ui.chatting.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.n3;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import nt0.n8;
import rd5.t0;

/* loaded from: classes7.dex */
public class a0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f186740d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f186741e;

    /* renamed from: f, reason: collision with root package name */
    public final List f186742f;

    /* renamed from: g, reason: collision with root package name */
    public wu0.g f186743g;

    /* renamed from: h, reason: collision with root package name */
    public wu0.g f186744h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f186745i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f186746m;

    /* renamed from: n, reason: collision with root package name */
    public final long f186747n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f186748o;

    /* renamed from: p, reason: collision with root package name */
    public u f186749p;

    /* renamed from: q, reason: collision with root package name */
    public final SimpleDateFormat f186750q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f186751r;

    public a0(Context context, List list, int i16, String str) {
        this.f186742f = null;
        this.f186743g = null;
        this.f186744h = null;
        this.f186745i = true;
        this.f186746m = false;
        this.f186750q = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        this.f186751r = false;
        this.f186742f = list;
        this.f186745i = n8.b().F();
        this.f186740d = context;
        w(context, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f186742f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return v(i16).f186812c;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f186741e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        if (list == null || list.size() <= 0 || !(h3Var instanceof z)) {
            super.onBindViewHolder(h3Var, i16, list);
            return;
        }
        if (((Integer) list.get(0)).intValue() == 0) {
            z zVar = (z) h3Var;
            zVar.f186823h.setChecked(false);
            zVar.f186823h.setVisibility(0);
            View view = zVar.f186824i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        z zVar2 = (z) h3Var;
        zVar2.f186823h.setChecked(false);
        zVar2.f186823h.setVisibility(8);
        View view2 = zVar2.f186824i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return i16 == Integer.MAX_VALUE ? new t(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bdj, viewGroup, false)) : new z(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bxb, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 h3Var) {
        i8 i8Var;
        super.onViewAttachedToWindow(h3Var);
        int adapterPosition = h3Var.getAdapterPosition();
        w wVarV = v(adapterPosition);
        if (wVarV == null || (i8Var = wVarV.f186811b) == null) {
            m2.j("MicroMsg.MediaHistoryGalleryAdapter", "onViewAttachedToWindow item or msgInfo is null", null);
            return;
        }
        if (wVarV.f186810a == null) {
            m2.j("MicroMsg.MediaHistoryGalleryAdapter", "onViewAttachedToWindow imagePath is null", null);
        } else if (wVarV.f186814e || wVarV.f186815f || i8Var.C2()) {
            m2.j("MicroMsg.MediaHistoryGalleryAdapter", "onViewAttachedToWindow no need to gen hd thumb", null);
        } else {
            ((t0) t0.f344539d).i(new s(this, wVarV, adapterPosition), "MediaHistory-viewAttach");
        }
    }

    public w v(int i16) {
        return (w) this.f186742f.get(i16);
    }

    public final void w(Context context, int i16) {
        wu0.f fVar = new wu0.f();
        fVar.f417288i = 1;
        fVar.f417301v = true;
        fVar.f417290k = is4.a.B(context) / i16;
        fVar.f417289j = is4.a.B(context) / i16;
        fVar.f417296q = R.color.a0y;
        this.f186743g = fVar.a();
        int iB = is4.a.B(context) / i16;
        wu0.f fVar2 = new wu0.f();
        fVar2.f417288i = 1;
        fVar2.f417301v = true;
        fVar2.f417290k = is4.a.B(context) / i16;
        fVar2.f417289j = is4.a.B(context) / i16;
        fVar2.f417298s = false;
        this.f186744h = fVar2.a();
    }

    public a0(Context context, List list, int i16, String str, long j16) {
        this.f186742f = null;
        this.f186743g = null;
        this.f186744h = null;
        this.f186745i = true;
        this.f186746m = false;
        this.f186750q = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        this.f186751r = false;
        this.f186742f = list;
        this.f186747n = j16;
        this.f186745i = n8.b().F();
        this.f186746m = true;
        this.f186740d = context;
        w(context, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        String str;
        boolean z16 = this.f186745i;
        if (!z16) {
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "[onBindViewHolder] isSDCardAvailable:%s", Boolean.valueOf(z16));
            return;
        }
        w wVarV = v(i16);
        int itemViewType = h3Var.getItemViewType();
        Context context = this.f186740d;
        if (itemViewType == Integer.MAX_VALUE) {
            if (i16 != getItemCount() - 1) {
                if (com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(v(i16 + 1).f186813d)) == com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(wVarV.f186813d))) {
                    t tVar = (t) h3Var;
                    TextView textView = tVar.f186807d;
                    textView.setVisibility(0);
                    textView.setText(com.tencent.mm.ui.gridviewheaders.a.e().d(new Date(wVarV.f186813d), context));
                    boolean z17 = this.f186748o;
                    ProgressBar progressBar = tVar.f186808e;
                    if (z17) {
                        progressBar.setVisibility(0);
                        return;
                    } else {
                        progressBar.setVisibility(8);
                        return;
                    }
                }
            }
            ((t) h3Var).f186807d.setVisibility(8);
            return;
        }
        z zVar = (z) h3Var;
        Integer numValueOf = Integer.valueOf(i16);
        ImageView imageView = zVar.f186819d;
        imageView.setTag(numValueOf);
        zVar.f186824i.setTag(Integer.valueOf(i16));
        if (wVarV.f186815f) {
            String strB = au.a.b(wVarV.f186810a);
            vu0.a aVarB = vu0.a.b();
            String str2 = wVarV.f186810a;
            wu0.f fVar = new wu0.f();
            fVar.f417285f = strB;
            fVar.f417281b = true;
            aVarB.h(str2, imageView, fVar.a());
        } else {
            vu0.a.b().h(wVarV.f186810a, imageView, this.f186743g);
        }
        boolean z18 = wVarV.f186814e;
        TextView textView2 = zVar.f186821f;
        if (!z18 && !wVarV.f186815f) {
            textView2.setVisibility(8);
            View view = zVar.f186820e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = zVar.f186820e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(0);
            String str3 = wVarV.f186816g.f186809a;
            boolean z19 = x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            textView2.setText(str3);
        }
        boolean z26 = this.f186751r;
        CheckBox checkBox = zVar.f186823h;
        if (z26) {
            View view3 = zVar.f186824i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            checkBox.setVisibility(0);
            if (n3.f189191a.d(wVarV.f186811b)) {
                checkBox.setChecked(true);
            } else {
                checkBox.setChecked(false);
                checkBox.setText("");
            }
        } else {
            View view4 = zVar.f186824i;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            checkBox.setVisibility(8);
        }
        String str4 = (i16 - 1) + ", " + this.f186750q.format(new Date(wVarV.f186813d));
        if (wVarV.f186814e) {
            str = context.getResources().getString(R.string.f46395ul) + str4;
        } else {
            str = context.getResources().getString(R.string.f46382u8) + str4;
        }
        imageView.setContentDescription(str);
        imageView.setVisibility(0);
        View view5 = zVar.f186825m;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
