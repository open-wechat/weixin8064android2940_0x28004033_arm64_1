package y62;

import com.tencent.mm.view.RecyclerHorizontalViewPager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class np extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f431358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.h f431359f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np(er erVar, String str, qb2.h hVar) {
        super(0);
        this.f431357d = erVar;
        this.f431358e = str;
        this.f431359f = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        er erVar = this.f431357d;
        kotlinx.coroutines.q2 q2Var = erVar.B;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = erVar.f430558n;
        if (recyclerHorizontalViewPager != null) {
            recyclerHorizontalViewPager.setFrozeTouch(true);
        }
        String str = er.V;
        qb2.h hVar = this.f431359f;
        String str2 = this.f431358e;
        er.f430553q1 = new mp(erVar, hVar, str2);
        WxRecyclerAdapter wxRecyclerAdapter = erVar.f430559o;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemChanged(erVar.f430564t, str2);
        }
        return oh5.f0.f319900a;
    }
}
