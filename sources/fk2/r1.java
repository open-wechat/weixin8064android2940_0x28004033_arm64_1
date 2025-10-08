package fk2;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public class r1 extends h42.n {

    /* renamed from: r, reason: collision with root package name */
    public final boolean f230583r;

    public r1(h42.c cVar) {
        super(cVar);
        new Rect();
        this.f230583r = ((Number) a20.f118939a.L().p()).intValue() == 1;
    }

    @Override // h42.n
    public h42.a c(RecyclerView recyclerView, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        h42.a aVarH = h(i16);
        kotlin.jvm.internal.o.e(aVarH, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.event.base.TwoFeedFlowScrollEvent");
        h42.x xVar = (h42.x) aVarH;
        oh5.l lVarJ = j(recyclerView, this.f230583r);
        int iIntValue = ((Number) lVarJ.f319907d).intValue();
        int iIntValue2 = ((Number) lVarJ.f319908e).intValue();
        xVar.f258988g = iIntValue;
        xVar.f258989h = iIntValue2;
        xVar.f258991j = j42.a1.m(recyclerView, iIntValue, iIntValue2);
        int i18 = this.f258940d;
        int i19 = xVar.f258988g;
        if (i18 != i19 || this.f258941e != xVar.f258989h) {
            if (i18 == Integer.MAX_VALUE || (i17 = this.f258941e) == Integer.MAX_VALUE) {
                i17 = xVar.f258989h;
            } else {
                if (i19 < i18) {
                    i18 = i19;
                }
                int i26 = xVar.f258989h;
                if (i26 > i17) {
                    i17 = i26;
                }
                i19 = i18;
            }
            xVar.f258990i = j42.a1.m(recyclerView, i19, i17);
        }
        this.f258940d = xVar.f258988g;
        this.f258941e = xVar.f258989h;
        return xVar;
    }

    @Override // 
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public h42.x h(int i16) {
        return new h42.x(i16);
    }

    public oh5.l j(RecyclerView recyclerView, boolean z16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        return j42.a1.r(recyclerView, z16);
    }
}
