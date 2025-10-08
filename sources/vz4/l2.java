package vz4;

import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.gt;

/* loaded from: classes7.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i8 f387701d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387702e;

    /* renamed from: f */
    public final /* synthetic */ o2 f387703f;

    /* renamed from: g */
    public final /* synthetic */ yw0.p f387704g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(i8 i8Var, nx4.c cVar, o2 o2Var, yw0.p pVar) {
        super(1);
        this.f387701d = i8Var;
        this.f387702e = cVar;
        this.f387703f = o2Var;
        this.f387704g = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j2 it = (j2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MvvmView mvvmView = it.f387685c;
        nx4.c cVar = this.f387702e;
        if (mvvmView != null) {
            mvvmView.setTag(new gt(this.f387701d, cVar.B(), it, cVar.v()));
        }
        MvvmView mvvmView2 = it.f387685c;
        if (mvvmView2 != null) {
            mvvmView2.setOnLongClickListener(this.f387703f.q(cVar));
        }
        MvvmView mvvmView3 = it.f387685c;
        if (mvvmView3 != null) {
            mvvmView3.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        }
        MvvmView mvvmView4 = it.f387685c;
        if (mvvmView4 != null) {
            mvvmView4.setViewModel(this.f387704g);
        }
        return oh5.f0.f319900a;
    }
}
