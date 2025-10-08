package ah2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.jvm.internal.o;
import wq4.z81;

/* loaded from: classes2.dex */
public final class c extends b {

    /* renamed from: e, reason: collision with root package name */
    public final z81 f3543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(z81 cardInfo, int i16, RecyclerView belongRecyclerView, WxRecyclerAdapter belongAdapter) {
        super(i16, belongRecyclerView, belongAdapter);
        o.g(cardInfo, "cardInfo");
        o.g(belongRecyclerView, "belongRecyclerView");
        o.g(belongAdapter, "belongAdapter");
        this.f3543e = cardInfo;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("card id: ");
        z81 z81Var = this.f3543e;
        sb6.append(z81Var.f415822d);
        sb6.append(" card type: ");
        sb6.append(z81Var.f415823e);
        sb6.append(" belongRecyclerView: ");
        sb6.append(this.f3540b);
        sb6.append(" belongAdapter: ");
        sb6.append(this.f3541c);
        return sb6.toString();
    }
}
