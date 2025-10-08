package jf2;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import s65.q1;
import s65.q3;

/* loaded from: classes2.dex */
public final class o implements q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f279640d;

    public o(p pVar) {
        this.f279640d = pVar;
    }

    @Override // s65.m1
    public void onChanged() {
        this.f279640d.f279644d.onChanged();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        p pVar = this.f279640d;
        pVar.f279644d.onItemRangeChanged(i16 + pVar.f279642b.c().X(), i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        p pVar = this.f279640d;
        pVar.f279644d.onItemRangeInserted(i16 + pVar.f279642b.c().X(), i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        p pVar = this.f279640d;
        pVar.f279644d.onItemRangeMoved(i16 + pVar.f279642b.c().X(), i17 + pVar.f279642b.c().X(), i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        p pVar = this.f279640d;
        pVar.f279644d.onItemRangeRemoved(i16 + pVar.f279642b.c().X(), i17);
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f279640d.f279644d;
        refreshLoadMoreLayout.getClass();
        refreshLoadMoreLayout.O(reason);
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f279640d.f279644d.onPreFinishLoadMoreSmooth(reason);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f279640d.f279644d.onPreFinishRefresh(reason);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        p pVar = this.f279640d;
        pVar.f279644d.onItemRangeChanged(i16 + pVar.f279642b.c().X(), i17, obj);
    }
}
