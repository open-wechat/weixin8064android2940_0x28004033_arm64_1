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

/* loaded from: classes13.dex */
public final class h extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final String f22865d = "MicroMsg.EditFrameListAdapter";

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f22866e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f22867f = -1;

    /* renamed from: g, reason: collision with root package name */
    public g f22868g;

    public h() {
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f22866e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return ((c1) this.f22866e.get(i16)).f22835i;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (((c1) this.f22866e.get(i16)).e()) {
            return 1;
        }
        return super.getItemViewType(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c viewHolder = (c) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Object obj = this.f22866e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        viewHolder.h((c1) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            return new d(this, new View(parent.getContext()));
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45582d43, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new f(this, viewInflate, parent.getHeight());
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(h3 h3Var) {
        c holder = (c) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        holder.i();
    }

    public final void v(int i16) {
        int i17;
        if (i16 != this.f22867f) {
            LinkedList linkedList = this.f22866e;
            Iterator it = linkedList.iterator();
            int i18 = 0;
            while (true) {
                i17 = -1;
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                } else {
                    if (((c1) it.next()).f22835i == this.f22867f) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            if (i18 >= 0) {
                notifyItemChanged(i18, Boolean.FALSE);
            }
            Iterator it5 = linkedList.iterator();
            int i19 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((c1) it5.next()).f22835i == i16) {
                    i17 = i19;
                    break;
                }
                i19++;
            }
            if (i17 >= 0) {
                notifyItemChanged(i17, Boolean.TRUE);
            }
            this.f22867f = i16;
        }
    }

    public final void w(List tracks) {
        kotlin.jvm.internal.o.g(tracks, "tracks");
        LinkedList linkedList = this.f22866e;
        linkedList.clear();
        linkedList.addAll(tracks);
        Iterator it = linkedList.iterator();
        while (it.hasNext() && !((c1) it.next()).e()) {
        }
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (listIterator.hasPrevious()) {
            if (((c1) listIterator.previous()).e()) {
                listIterator.nextIndex();
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        c viewHolder = (c) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        Object objX = ph5.n0.X(payloads);
        Boolean bool = objX instanceof Boolean ? (Boolean) objX : null;
        LinkedList linkedList = this.f22866e;
        if (bool == null) {
            Object obj = linkedList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            viewHolder.h((c1) obj);
        } else {
            Object obj2 = linkedList.get(i16);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            viewHolder.j((c1) obj2, bool.booleanValue());
        }
    }
}
