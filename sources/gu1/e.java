package gu1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.p0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import dq.g;
import dq.u0;
import gq.r0;
import gq.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import ph5.n0;

/* loaded from: classes10.dex */
public final class e extends y {

    /* renamed from: g, reason: collision with root package name */
    public p0 f256105g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f256106h;

    public e() {
        super(null, 1, null);
        this.f256105g = p0.NORMAL;
        this.f256106h = new LinkedList();
    }

    public final void C() {
        ArrayList arrayList = this.f255292e;
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        int i17 = 0;
        for (Object obj : arrayList) {
            int i18 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            u0 u0Var = (u0) obj;
            boolean z16 = true;
            if ((u0Var instanceof g) && this.f256106h.contains(((g) u0Var).f215331b.getMd5())) {
                notifyItemRemoved(i16 - i17);
                i17++;
                z16 = false;
            }
            if (z16) {
                arrayList2.add(obj);
            }
            i16 = i18;
        }
        A(arrayList2);
    }

    public final void F(List list) {
        o.g(list, "list");
        LinkedList linkedList = this.f256106h;
        linkedList.clear();
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((EmojiInfo) it.next()).getMd5());
        }
        linkedList.addAll(arrayList);
        vc5.g.c("MicroMsg.EmojiCustomAdapter", "updateSelected: ".concat(n0.e0(linkedList, "\n", null, null, 0, null, null, 62, null)));
    }

    @Override // gq.y, androidx.recyclerview.widget.c2
    /* renamed from: y */
    public r0 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i16 == 3) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.a6d, parent, false);
            o.f(viewInflate, "inflate(...)");
            return new a(this, viewInflate, this.f255293f);
        }
        if (i16 == 8) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.f44831a72, parent, false);
            o.f(viewInflate2, "inflate(...)");
            return new gq.g(viewInflate2, this.f255293f);
        }
        if (i16 == 11) {
            Context context = parent.getContext();
            o.f(context, "getContext(...)");
            return new d(context);
        }
        if (i16 != 100) {
            View viewInflate3 = layoutInflaterFrom.inflate(R.layout.a6f, parent, false);
            o.f(viewInflate3, "inflate(...)");
            return new c(this, viewInflate3, this.f255293f);
        }
        View viewInflate4 = layoutInflaterFrom.inflate(R.layout.a6h, parent, false);
        o.f(viewInflate4, "inflate(...)");
        return new b(viewInflate4, this.f255293f);
    }
}
