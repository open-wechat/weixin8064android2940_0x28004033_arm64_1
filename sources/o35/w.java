package o35;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.List;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes2.dex */
public final class w extends b {

    /* renamed from: b */
    public final /* synthetic */ h0 f316441b;

    /* renamed from: c */
    public final /* synthetic */ q3 f316442c;

    /* renamed from: d */
    public final /* synthetic */ List f316443d;

    /* renamed from: e */
    public final /* synthetic */ c0 f316444e;

    /* renamed from: f */
    public final /* synthetic */ b0 f316445f;

    /* renamed from: g */
    public final /* synthetic */ RecyclerView f316446g;

    public w(h0 h0Var, q3 q3Var, List list, c0 c0Var, b0 b0Var, RecyclerView recyclerView) {
        this.f316441b = h0Var;
        this.f316442c = q3Var;
        this.f316443d = list;
        this.f316444e = c0Var;
        this.f316445f = b0Var;
        this.f316446g = recyclerView;
    }

    @Override // o35.b
    public void a(c2 adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        v vVar = new v(this.f316443d, this, this.f316444e, this.f316445f, adapter, this.f316446g);
        this.f316441b.f292782d = vVar;
        this.f316442c.postAtFrontOfQueue(vVar);
    }
}
