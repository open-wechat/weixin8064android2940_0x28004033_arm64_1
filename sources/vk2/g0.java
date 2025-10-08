package vk2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cu2 f383772e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f383773f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f383774g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(l1 l1Var, cu2 cu2Var, int i16, Object obj) {
        super(2);
        this.f383771d = l1Var;
        this.f383772e = cu2Var;
        this.f383773f = i16;
        this.f383774g = obj;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        l1 l1Var = this.f383771d;
        l1Var.getClass();
        StringBuilder sb6 = new StringBuilder("notifyProductItem ");
        cu2 cu2Var = this.f383772e;
        sb6.append(cu2Var.getString(1));
        sb6.append(", source:");
        sb6.append(this.f383773f);
        sb6.append(", sellingPrice:");
        sb6.append(cu2Var.getInteger(5));
        sb6.append(" dataPos:");
        sb6.append(iIntValue);
        sb6.append("(realPos:");
        sb6.append(iIntValue);
        sb6.append("),size:");
        sb6.append(l1Var.getItemCount());
        m2.j("Finder.LiveShoppingListAdapter", sb6.toString(), null);
        if (iIntValue >= 0 && iIntValue < l1Var.getItemCount()) {
            ah0.v.V(new f0(this.f383771d, iIntValue, this.f383772e, iIntValue, this.f383774g));
        }
        return oh5.f0.f319900a;
    }
}
