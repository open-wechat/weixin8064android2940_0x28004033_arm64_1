package ah2;

import ah0.v;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class f extends b {

    /* renamed from: e, reason: collision with root package name */
    public final long f3547e;

    /* renamed from: f, reason: collision with root package name */
    public final g f3548f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16, g gVar, int i16, RecyclerView belongRecyclerView, WxRecyclerAdapter belongAdapter) {
        super(i16, belongRecyclerView, belongAdapter);
        o.g(belongRecyclerView, "belongRecyclerView");
        o.g(belongAdapter, "belongAdapter");
        this.f3547e = j16;
        this.f3548f = gVar;
    }

    public String toString() {
        return "id=" + v.t(this.f3547e) + ", lastBuffer=" + this.f3548f + ", itemPosition=" + this.f3539a + ", belongRecyclerView=" + this.f3540b + ", belongAdapter=" + this.f3541c;
    }
}
