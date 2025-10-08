package ec2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class b extends c2 {

    /* renamed from: d */
    public final LinkedList f220404d;

    /* renamed from: e */
    public final gc2.a f220405e;

    public b(LinkedList dataList, gc2.a service) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(service, "service");
        this.f220404d = dataList;
        this.f220405e = service;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        int i17;
        a holder = (a) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        LinkedList linkedList = this.f220404d;
        int size = linkedList.size();
        if (size != 0) {
            i17 = i16 % size;
            if (i17 >= size) {
                i17 = size - 1;
            }
        } else {
            i17 = i16;
        }
        Object obj = linkedList.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.f220403d.b((hc2.b) obj);
        m2.j("MultiStreamAdapter", "onBindViewHolder ori: " + i16 + " position: " + (i16 % linkedList.size()), null);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.avo, parent, false);
        m2.j("MultiStreamAdapter", "onCreateViewHolder", null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout");
        FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout = (FinderLiveMultiStreamViewLayout) viewInflate;
        gc2.a service = this.f220405e;
        kotlin.jvm.internal.o.g(service, "service");
        finderLiveMultiStreamViewLayout.f105867h = service;
        return new a(finderLiveMultiStreamViewLayout);
    }

    public final hc2.b v(int i16) {
        LinkedList linkedList = this.f220404d;
        int size = linkedList.size();
        if (size != 0 && (i16 = i16 % size) >= size) {
            i16 = size - 1;
        }
        return (hc2.b) linkedList.get(i16);
    }
}
