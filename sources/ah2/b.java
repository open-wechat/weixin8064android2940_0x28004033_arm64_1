package ah2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.HashSet;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f3539a;

    /* renamed from: b, reason: collision with root package name */
    public final RecyclerView f3540b;

    /* renamed from: c, reason: collision with root package name */
    public final WxRecyclerAdapter f3541c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f3542d;

    public b(int i16, RecyclerView belongRecyclerView, WxRecyclerAdapter belongAdapter) {
        o.g(belongRecyclerView, "belongRecyclerView");
        o.g(belongAdapter, "belongAdapter");
        this.f3539a = i16;
        this.f3540b = belongRecyclerView;
        this.f3541c = belongAdapter;
        this.f3542d = new HashSet();
    }
}
