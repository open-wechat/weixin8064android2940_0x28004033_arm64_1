package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public class u implements q1 {

    /* renamed from: d, reason: collision with root package name */
    public final RefreshLoadMoreLayout f352642d;

    public u(RefreshLoadMoreLayout rlLayout) {
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f352642d = rlLayout;
    }

    public void a() {
    }

    @Override // s65.m1
    public void onChanged() {
        this.f352642d.onChanged();
        a();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        this.f352642d.onItemRangeChanged(i16 + 0, i17);
        a();
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        this.f352642d.onItemRangeInserted(i16 + 0, i17);
        a();
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        this.f352642d.onItemRangeMoved(i16 + 0, i17 + 0, i18);
        a();
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        this.f352642d.onItemRangeRemoved(i16 + 0, i17);
        a();
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352642d;
        refreshLoadMoreLayout.getClass();
        refreshLoadMoreLayout.O(reason);
        a();
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f352642d.onPreFinishLoadMoreSmooth(reason);
        a();
    }

    @Override // s65.p1
    public void onPreFinishRefresh(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f352642d.onPreFinishRefresh(reason);
        a();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        this.f352642d.onItemRangeChanged(i16 + 0, i17, obj);
        a();
    }
}
