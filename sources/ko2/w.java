package ko2;

import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.plugin.finder.view.gc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class w implements gc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f292712a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f292713b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rv1 f292714c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ym2 f292715d;

    public w(String str, e0 e0Var, rv1 rv1Var, ym2 ym2Var) {
        this.f292712a = str;
        this.f292713b = e0Var;
        this.f292714c = rv1Var;
        this.f292715d = ym2Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.gc
    public void a(qd2.k0 item, FinderLiveShoppingCouponView view) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(view, "view");
        if (item.f335598v.getInteger(21) != 2) {
            m2.e("FinderLiveNoticeBigCardWidget", "#refreshView ops, click_button_action=" + item.f335598v.getInteger(21) + ". can not do anything.", null);
            return;
        }
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0 x0Var = (s00.x0) mVarC;
        String str = this.f292712a;
        String strE = np2.c.e(this.f292713b.f111732d);
        LinkedList linkedList = new LinkedList();
        String str2 = item.f335600x;
        if (str2 == null) {
            str2 = "";
        }
        linkedList.add(str2);
        String string = this.f292714c.getString(4);
        String str3 = string == null ? "" : string;
        e0 e0Var = this.f292713b;
        s00.x0.oh(x0Var, 0L, 0L, str, strE, null, linkedList, str3, e0Var.f111732d, false, new v(item, view, e0Var, this.f292715d, this.f292714c), 256, null);
    }
}
