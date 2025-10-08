package ah2;

import ah0.v;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.jvm.internal.o;
import wq4.a32;
import wq4.o22;

/* loaded from: classes2.dex */
public final class e extends b {

    /* renamed from: e, reason: collision with root package name */
    public final long f3545e;

    /* renamed from: f, reason: collision with root package name */
    public final o22 f3546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16, o22 streamCard, int i16, RecyclerView belongRecyclerView, WxRecyclerAdapter belongAdapter) {
        super(i16, belongRecyclerView, belongAdapter);
        o.g(streamCard, "streamCard");
        o.g(belongRecyclerView, "belongRecyclerView");
        o.g(belongAdapter, "belongAdapter");
        this.f3545e = j16;
        this.f3546f = streamCard;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("id=");
        sb6.append(v.t(this.f3545e));
        sb6.append(", type=");
        a32 a32Var = (a32) this.f3546f.getCustom(15);
        sb6.append(a32Var != null ? Integer.valueOf(a32Var.getInteger(0)) : null);
        sb6.append(", itemPosition=");
        sb6.append(this.f3539a);
        sb6.append(", belongRecyclerView=");
        sb6.append(this.f3540b);
        sb6.append(", belongAdapter=");
        sb6.append(this.f3541c);
        return sb6.toString();
    }
}
