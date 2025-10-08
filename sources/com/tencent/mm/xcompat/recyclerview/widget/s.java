package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes14.dex */
public class s extends k1 {

    /* renamed from: a */
    public final /* synthetic */ v f201252a;

    public s(v vVar) {
        this.f201252a = vVar;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k1
    public void b(RecyclerView recyclerView, int i16, int i17) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        v vVar = this.f201252a;
        int iComputeVerticalScrollRange = vVar.f201300s.computeVerticalScrollRange();
        int i18 = vVar.f201299r;
        int i19 = iComputeVerticalScrollRange - i18;
        int i26 = vVar.f201282a;
        vVar.f201301t = i19 > 0 && i18 >= i26;
        int iComputeHorizontalScrollRange = vVar.f201300s.computeHorizontalScrollRange();
        int i27 = vVar.f201298q;
        boolean z16 = iComputeHorizontalScrollRange - i27 > 0 && i27 >= i26;
        vVar.f201302u = z16;
        boolean z17 = vVar.f201301t;
        if (!z17 && !z16) {
            if (vVar.f201303v != 0) {
                vVar.c(0);
                return;
            }
            return;
        }
        if (z17) {
            float f16 = i18;
            vVar.f201293l = (int) ((f16 * (iComputeVerticalScrollOffset + (f16 / 2.0f))) / iComputeVerticalScrollRange);
            vVar.f201292k = Math.min(i18, (i18 * i18) / iComputeVerticalScrollRange);
        }
        if (vVar.f201302u) {
            float f17 = iComputeHorizontalScrollOffset;
            float f18 = i27;
            vVar.f201296o = (int) ((f18 * (f17 + (f18 / 2.0f))) / iComputeHorizontalScrollRange);
            vVar.f201295n = Math.min(i27, (i27 * i27) / iComputeHorizontalScrollRange);
        }
        int i28 = vVar.f201303v;
        if (i28 == 0 || i28 == 1) {
            vVar.c(1);
        }
    }
}
