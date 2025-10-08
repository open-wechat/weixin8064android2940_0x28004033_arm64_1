package hi2;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public class z1 implements s65.m1 {

    /* renamed from: d */
    public final RefreshLoadMoreLayout f261919d;

    /* renamed from: e */
    public final boolean f261920e;

    /* renamed from: f */
    public final di5.a f261921f;

    /* renamed from: g */
    public final di5.a f261922g;

    public z1(RefreshLoadMoreLayout layout, boolean z16, di5.a aVar, di5.a aVar2) {
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f261919d = layout;
        this.f261920e = z16;
        this.f261921f = aVar;
        this.f261922g = aVar2;
    }

    @Override // s65.m1
    public void onChanged() {
        this.f261919d.onChanged();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        di5.a aVar = this.f261921f;
        this.f261919d.onItemRangeChanged(i16 + (aVar != null ? ((Number) aVar.invoke()).intValue() : 0), i17, obj);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        di5.a aVar = this.f261921f;
        this.f261919d.onItemRangeInserted(i16 + (aVar != null ? ((Number) aVar.invoke()).intValue() : 0), i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        di5.a aVar = this.f261921f;
        this.f261919d.onItemRangeMoved(i16 + (aVar != null ? ((Number) aVar.invoke()).intValue() : 0), i17 + (aVar != null ? ((Number) aVar.invoke()).intValue() : 0), i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        di5.a aVar = this.f261921f;
        this.f261919d.onItemRangeRemoved(i16 + (aVar != null ? ((Number) aVar.invoke()).intValue() : 0), i17);
        di5.a aVar2 = this.f261922g;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }
}
