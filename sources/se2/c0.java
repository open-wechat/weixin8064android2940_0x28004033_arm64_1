package se2;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.qr1;
import wq4.tr1;

/* loaded from: classes.dex */
public final class c0 extends c2 {

    /* renamed from: d */
    public final tb2.e f355003d;

    /* renamed from: e */
    public final LinkedList f355004e;

    /* renamed from: f */
    public tr1 f355005f;

    public c0(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f355003d = liveData;
        this.f355004e = new LinkedList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f355004e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.au3, null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new b0(this, viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0413  */
    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(se2.b0 r23, int r24) {
        /*
            Method dump skipped, instructions count: 1185
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: se2.c0.onBindViewHolder(se2.b0, int):void");
    }

    public final void w(LinkedList linkedList, tr1 tr1Var) {
        StringBuilder sb6 = new StringBuilder("updateWinnerList,ori size:");
        LinkedList linkedList2 = this.f355004e;
        sb6.append(linkedList2.size());
        sb6.append(",new size:");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        m2.j("Finder.LiveLotteryWinnerListAdapter", sb6.toString(), null);
        this.f355005f = tr1Var;
        linkedList2.clear();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                linkedList2.add((qr1) it.next());
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        b0 holder = (b0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        m2.j("Finder.LiveLotteryWinnerListAdapter", "onBindViewHolder payload, pos:" + i16 + ",payloads:" + payloads, null);
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
            return;
        }
        Iterator it = payloads.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
