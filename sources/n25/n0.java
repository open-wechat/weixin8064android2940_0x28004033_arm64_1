package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingChatRoomView;
import gf5.e30;
import gf5.fz;
import gf5.jx;
import wq4.b96;

/* loaded from: classes7.dex */
public final class n0 implements yw0.n {

    /* renamed from: a */
    public hl.r0 f308492a;

    /* renamed from: b */
    public lz4.a f308493b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.r0 r0Var = this.f308492a;
        View view = r0Var != null ? r0Var.f262895a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8z, (ViewGroup) null);
        this.f308492a = new hl.r0(viewInflate);
        c(null, this.f308493b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        lz4.a aVar = (lz4.a) pVar;
        lz4.a aVar2 = this.f308493b;
        this.f308493b = aVar;
        c(aVar2, aVar);
    }

    public final void c(lz4.a aVar, lz4.a aVar2) {
        jn4.k kVarK;
        jn4.i iVarK;
        hl.r0 r0Var = this.f308492a;
        if (aVar2 == null || r0Var == null || (kVarK = aVar2.k()) == null || (iVarK = kVarK.k()) == null) {
            return;
        }
        View view = r0Var.f262895a;
        Context context = view.getContext();
        jn4.j jVarK = iVarK.k();
        jx jxVarU = x74.d.u(jVarK != null ? jVarK.k() : null);
        jn4.j jVarK2 = iVarK.k();
        fz fzVarV = x74.d.v(jVarK2 != null ? jVarK2.m() : null);
        if (r0Var.f262896b == null) {
            r0Var.f262896b = (TingChatRoomView) view.findViewById(R.id.skp);
        }
        r0Var.f262896b.setContainerBackgroundColor(context.getResources().getColor(R.color.BW_100));
        if (r0Var.f262896b == null) {
            r0Var.f262896b = (TingChatRoomView) view.findViewById(R.id.skp);
        }
        TingChatRoomView tingChatRoomView = r0Var.f262896b;
        b96 b96Var = new b96();
        b96Var.f395379d = iVarK.getString(iVarK.f437858d + 2);
        b96Var.f395380e = context.getString(R.string.mjc);
        if (jxVarU != null) {
            e30 e30VarB = jxVarU.b();
            b96Var.f395381f = e30VarB != null ? e30VarB.b() : null;
            e30 e30VarB2 = jxVarU.b();
            b96Var.f395383h = e30VarB2 != null ? e30VarB2.getNickname() : null;
        }
        if (fzVarV != null) {
            b96Var.f395386n.add(fzVarV.f());
        }
        tingChatRoomView.c(b96Var);
        view.setOnClickListener(new m0(jxVarU));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308493b;
    }
}
