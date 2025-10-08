package vk2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o1 extends c75.s0 {

    /* renamed from: n, reason: collision with root package name */
    public final View f383855n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f383856o;

    /* renamed from: p, reason: collision with root package name */
    public final View f383857p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f383858q;

    /* renamed from: r, reason: collision with root package name */
    public final RecyclerView f383859r;

    /* renamed from: s, reason: collision with root package name */
    public final LinearLayoutManager f383860s;

    /* renamed from: t, reason: collision with root package name */
    public final r1 f383861t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f383855n = itemView;
        this.f383856o = (TextView) itemView.findViewById(R.id.tlu);
        this.f383857p = itemView.findViewById(R.id.tls);
        this.f383858q = (TextView) itemView.findViewById(R.id.u1p);
        androidx.recyclerview.widget.v1 v1Var = new androidx.recyclerview.widget.v1();
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.tlp);
        recyclerView.setNestedScrollingEnabled(false);
        v1Var.b(recyclerView);
        this.f383859r = recyclerView;
        this.f383860s = new LinearLayoutManager(itemView.getContext(), 0, false);
        this.f383861t = new r1();
    }
}
