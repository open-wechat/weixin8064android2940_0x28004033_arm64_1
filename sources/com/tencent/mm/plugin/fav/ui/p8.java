package com.tencent.mm.plugin.fav.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class p8 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f95653d;

    /* renamed from: e, reason: collision with root package name */
    public final List f95654e;

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f95655f;

    /* renamed from: g, reason: collision with root package name */
    public w7 f95656g;

    /* renamed from: h, reason: collision with root package name */
    public v7 f95657h;

    /* renamed from: i, reason: collision with root package name */
    public u7 f95658i;

    public p8(ArrayList types, List tags) {
        kotlin.jvm.internal.o.g(types, "types");
        kotlin.jvm.internal.o.g(tags, "tags");
        this.f95653d = types;
        this.f95654e = tags;
        this.f95655f = kotlinx.coroutines.y0.i(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), kotlinx.coroutines.r3.a(null, 1, null));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f95653d.size() + this.f95654e.size() + 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 == 0) {
            return 18;
        }
        ArrayList arrayList = this.f95653d;
        if (i16 <= 0 || i16 > arrayList.size()) {
            return i16 == arrayList.size() + 1 ? 19 : 21;
        }
        return 20;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        t7 holder = (t7) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        String str = "[onBindViewHolder] position = " + i16 + ", item type = " + getItemViewType(i16);
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopMenu", str, null);
        int itemViewType = getItemViewType(i16);
        ArrayList arrayList = this.f95653d;
        switch (itemViewType) {
            case 18:
                s7 s7Var = (s7) holder;
                s7Var.f95756d.setImageResource(R.raw.fav_icons_outlined_sort);
                s7Var.f95757e.setText(is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.c9q));
                View view = s7Var.f95758f;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$FavTopViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$FavTopViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                d8 d8Var = new d8(this);
                View view2 = s7Var.f95758f;
                view2.setOnClickListener(d8Var);
                view2.post(new e8(this, s7Var));
                break;
            case 19:
                s7 s7Var2 = (s7) holder;
                s7Var2.f95756d.setImageResource(R.raw.fav_list_tag);
                s7Var2.f95757e.setText(is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.c9p));
                View view3 = s7Var2.f95758f;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$FavTopViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$FavTopViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                break;
            case 20:
                r7 r7Var = (r7) holder;
                Object obj = arrayList.get(i16 - 1);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                String str2 = (String) obj;
                r7Var.f95714d.setText(str2);
                r7Var.itemView.setOnClickListener(new f8(this, str2));
                break;
            case 21:
                r7 r7Var2 = (r7) holder;
                int size = (i16 - arrayList.size()) - 2;
                a02.a aVar = (a02.a) this.f95654e.get(size);
                r7Var2.f95714d.setText(aVar.field_name);
                r7Var2.itemView.setOnClickListener(new g8(this, aVar));
                r7Var2.itemView.setOnLongClickListener(new h8(this, aVar, i16, size));
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        switch (i16) {
            case 18:
            case 19:
                View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44858ac3, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                return new s7(viewInflate);
            case 20:
            case 21:
                View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.abq, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
                return new r7(viewInflate2);
            default:
                androidx.recyclerview.widget.h3 h3VarCreateViewHolder = super.createViewHolder(parent, i16);
                kotlin.jvm.internal.o.f(h3VarCreateViewHolder, "createViewHolder(...)");
                return (t7) h3VarCreateViewHolder;
        }
    }

    public final boolean v(String tagName) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        Iterator it = this.f95654e.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(tagName, ((a02.a) it.next()).field_name)) {
                return true;
            }
        }
        return false;
    }
}
