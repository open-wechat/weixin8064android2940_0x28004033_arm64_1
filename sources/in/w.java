package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.List;

/* loaded from: classes3.dex */
public final class w implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.k0 f271197a;

    /* renamed from: b, reason: collision with root package name */
    public final s f271198b = new s();

    /* renamed from: c, reason: collision with root package name */
    public a05.d f271199c;

    @Override // yw0.n
    public View a(Context context) {
        WxRecyclerView wxRecyclerViewA;
        WxRecyclerView wxRecyclerViewA2;
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f271197a == null) {
            Context context2 = null;
            hl.k0 k0Var = new hl.k0(LayoutInflater.from(context).inflate(R.layout.dp7, (ViewGroup) null));
            this.f271197a = k0Var;
            WxRecyclerView wxRecyclerViewA3 = k0Var.a();
            s sVar = this.f271198b;
            if (wxRecyclerViewA3 != null) {
                wxRecyclerViewA3.setClipToOutline(true);
                wxRecyclerViewA3.setOutlineProvider(new v(context));
                hl.k0 k0Var2 = this.f271197a;
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager((k0Var2 == null || (wxRecyclerViewA2 = k0Var2.a()) == null) ? null : wxRecyclerViewA2.getContext());
                linearLayoutManager.Q(1);
                wxRecyclerViewA3.setLayoutManager(linearLayoutManager);
                hl.k0 k0Var3 = this.f271197a;
                if (k0Var3 != null && (wxRecyclerViewA = k0Var3.a()) != null) {
                    context2 = wxRecyclerViewA.getContext();
                }
                wxRecyclerViewA3.N(new u(context2));
                wxRecyclerViewA3.setAdapter(sVar);
            }
            a05.d dVar = this.f271199c;
            if (dVar != null) {
                sVar.f271191d = dVar.f105d;
                sVar.notifyDataSetChanged();
            }
        }
        hl.k0 k0Var4 = this.f271197a;
        kotlin.jvm.internal.o.d(k0Var4);
        View view = k0Var4.f262751a;
        kotlin.jvm.internal.o.f(view, "getInflateRootView(...)");
        return view;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        a05.d dVar = (a05.d) pVar;
        this.f271199c = dVar;
        if (dVar == null) {
            return;
        }
        List list = dVar.f105d;
        s sVar = this.f271198b;
        sVar.f271191d = list;
        sVar.notifyDataSetChanged();
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271199c;
    }
}
