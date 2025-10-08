package qe2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import md2.k4;
import wq4.ur1;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f336321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f336322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(j1 j1Var, a2 a2Var, Context context) {
        super(3);
        this.f336321d = a2Var;
        this.f336322e = context;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        ur1 item = (ur1) obj;
        View itemView = (View) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        a2 a2Var = this.f336321d;
        int[] iArr = a2Var.f336086v;
        int i16 = iArr[0];
        int[] iArr2 = a2Var.f336086v;
        if (i16 == 0 || iArr[1] == 0) {
            k4 k4Var = k4.f304092a;
            k4Var.M2("FinderLiveLotteryPanelWidget", "onItemLongClickCallback before change x:" + iArr2[0] + ", original y:" + iArr2[1]);
            itemView.getLocationOnScreen(iArr2);
            k4Var.M2("FinderLiveLotteryPanelWidget", "onItemLongClickCallback after change x:" + iArr2[0] + ", original y:" + iArr2[1]);
        }
        a2Var.getPopupMenu().a();
        o55.r popupMenu = a2Var.getPopupMenu();
        Context context = this.f336322e;
        popupMenu.h(itemView, new v1(context), new x1(a2Var, item, context, iIntValue), iArr2[0], iArr2[1]);
        return oh5.f0.f319900a;
    }
}
