package uk2;

import android.content.res.Resources;
import android.view.View;
import sf2.j5;
import wk2.b4;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vk2.l1 f373822e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(h1 h1Var, vk2.l1 l1Var) {
        super(3);
        this.f373821d = h1Var;
        this.f373822e = l1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        b4 holder = (b4) obj;
        View itemView = (View) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        h1 h1Var = this.f373821d;
        boolean z16 = false;
        if (h1.b(h1Var)[0] == 0 || h1.b(h1Var)[1] == 0) {
            itemView.getLocationOnScreen(h1.b(h1Var));
        }
        int i16 = h1.b(h1Var)[0];
        int i17 = h1.b(h1Var)[1];
        vk2.l1 l1Var = this.f373822e;
        l1Var.getClass();
        j5 j5VarM = l1Var.M(iIntValue);
        if (j5VarM instanceof qd2.m0) {
            cu2 cu2Var = ((qd2.m0) j5VarM).f335606v;
            if (cu2Var != null && cu2Var.getInteger(43) == 10) {
                z16 = true;
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListAdapter", "show popup menu,pos:" + iIntValue + ",desc:" + ((Object) holder.C().getText()) + ",anchorPosX:" + i16 + ",anchorPosY:" + i17, null);
                l1Var.K().a();
                l1Var.K().h(itemView, new vk2.e1(l1Var), new vk2.f1(l1Var, j5VarM), i16, i17);
            }
        }
        return oh5.f0.f319900a;
    }
}
