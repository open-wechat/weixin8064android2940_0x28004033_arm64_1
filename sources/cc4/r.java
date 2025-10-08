package cc4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class r extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f22891d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f22892e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f22893f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f22894g = -1;

    /* renamed from: h, reason: collision with root package name */
    public di5.p f22895h;

    /* renamed from: i, reason: collision with root package name */
    public s0 f22896i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f22897m;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f22891d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (((a) this.f22891d.get(i16)).e()) {
            return 1;
        }
        return super.getItemViewType(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        n viewHolder = (n) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Object obj = this.f22891d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        viewHolder.h((a) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            return new o(this, new View(parent.getContext()));
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45583d44, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new q(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(h3 h3Var) {
        n holder = (n) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        holder.i();
    }

    public final a v(int i16) {
        Object obj = this.f22891d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (a) obj;
    }

    public final void w(int i16) {
        if (i16 != this.f22894g) {
            LinkedList linkedList = this.f22891d;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                if (((a) it.next()).f22835i == this.f22894g) {
                    break;
                }
            }
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                if (((a) it5.next()).f22835i == i16) {
                    break;
                }
            }
            this.f22894g = i16;
            notifyDataSetChanged();
        }
    }

    public final void x(List tracks) {
        int iNextIndex;
        kotlin.jvm.internal.o.g(tracks, "tracks");
        LinkedList linkedList = this.f22891d;
        linkedList.clear();
        linkedList.addAll(tracks);
        Iterator it = linkedList.iterator();
        int i16 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (((a) it.next()).e()) {
                break;
            } else {
                i16++;
            }
        }
        this.f22892e = i16 + 1;
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            } else if (((a) listIterator.previous()).e()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        this.f22893f = iNextIndex - 1;
    }
}
