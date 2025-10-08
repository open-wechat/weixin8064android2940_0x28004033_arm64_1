package vk2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.vs4;
import wq4.ws4;
import yc2.q3;
import yc2.u3;

/* loaded from: classes3.dex */
public final class p1 extends c75.q0 {

    /* renamed from: h */
    public final List f383868h = new ArrayList();

    @Override // c75.q0
    /* renamed from: A */
    public void w(o1 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        ws4 pairingInfo = (ws4) ((ArrayList) this.f383868h).get(i16);
        kotlin.jvm.internal.o.g(pairingInfo, "pairingInfo");
        holder.f383856o.setText(pairingInfo.getString(1));
        holder.f383858q.setText(holder.f383855n.getContext().getString(R.string.nlx, Integer.valueOf(pairingInfo.getList(4).size())));
        holder.f383857p.setOnClickListener(new n1(holder, pairingInfo));
        LinkedList list = pairingInfo.getList(4);
        kotlin.jvm.internal.o.f(list, "getImg_list(...)");
        vs4 vs4Var = (vs4) ph5.n0.X(list);
        RecyclerView recyclerView = holder.f383859r;
        if (vs4Var != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = (int) ((vs4Var.getInteger(1) / vs4Var.getInteger(2)) * oj.o(1.0f));
            recyclerView.setLayoutParams(layoutParams);
        }
        recyclerView.setLayoutManager(holder.f383860s);
        r1 r1Var = holder.f383861t;
        recyclerView.setAdapter(r1Var);
        r1Var.getClass();
        r1Var.f383891e = pairingInfo;
        ArrayList arrayList = (ArrayList) r1Var.f383890d;
        arrayList.clear();
        LinkedList list2 = pairingInfo.getList(4);
        kotlin.jvm.internal.o.f(list2, "getImg_list(...)");
        arrayList.addAll(list2);
        r1Var.notifyDataSetChanged();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        q3 q3Var = q3.f434379s;
        lf0.g gVar = new lf0.g();
        u3 u3Var = u3.f434607e;
        gVar.o("commerceAction", 1068);
        gVar.p("pairing_id", pairingInfo.getLong(0));
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f383868h).size();
    }

    @Override // c75.q0
    public void v(c75.r0 r0Var, int i16) {
        o1 holder = (o1) r0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w(holder, i16, new ArrayList());
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.e5o, (ViewGroup) null, false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new o1(this, viewInflate);
    }
}
