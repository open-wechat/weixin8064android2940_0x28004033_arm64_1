package p92;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import md2.k4;
import wq4.oj1;
import zd2.d4;
import zd2.f2;

/* loaded from: classes3.dex */
public final class e extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f325828h;

    /* renamed from: i, reason: collision with root package name */
    public final p f325829i;

    /* renamed from: m, reason: collision with root package name */
    public View f325830m;

    /* renamed from: n, reason: collision with root package name */
    public final b f325831n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f325832o;

    /* renamed from: p, reason: collision with root package name */
    public long f325833p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, tb2.e buContext, p closeBlock) {
        super(context, false, null, false, 14, null);
        o.g(context, "context");
        o.g(buContext, "buContext");
        o.g(closeBlock, "closeBlock");
        this.f325828h = buContext;
        this.f325829i = closeBlock;
        View view = this.f325830m;
        if (view == null) {
            o.o("rootView");
            throw null;
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.f_m);
        b bVar = new b(this);
        this.f325831n = bVar;
        this.f325832o = new ArrayList();
        recyclerView.setAdapter(bVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f111732d, 1, false));
        this.f111735g.c(context.getResources().getDrawable(R.drawable.a0m));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return g();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.aui;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.dut);
        o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        o.g(rootView, "rootView");
        this.f325830m = rootView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        this.f325829i.invoke(Boolean.FALSE, 0L);
    }

    public final void w(long j16, long j17) throws Resources.NotFoundException {
        u();
        this.f325833p = j17;
        k4 k4Var = k4.f304092a;
        boolean z16 = !v.y((int) j16, 4);
        tb2.e eVar = this.f325828h;
        oj1 oj1Var = ((f2) eVar.a(f2.class)).f443767g;
        boolean z17 = oj1Var != null && oj1Var.getBoolean(10);
        boolean z18 = !v.y((int) ((d4) eVar.a(d4.class)).T.f405536e, 16);
        boolean z19 = z18 && z17;
        m2.j("FinderLiveMicConditionPanelWidget", "prepareData, isSuperFansClub = " + z17 + ", superFAnsFlag = " + z18, null);
        String strA = f.a(this.f325833p);
        StringBuilder sb6 = new StringBuilder("prepareData  buyProductSwitchEnable:");
        sb6.append(z16);
        m2.j("FinderLiveMicConditionPanelWidget", sb6.toString(), null);
        ArrayList arrayList = this.f325832o;
        arrayList.clear();
        Context context = this.f111732d;
        String string = context.getResources().getString(R.string.duo);
        o.f(string, "getString(...)");
        c cVar = new c(string, false, 2, null);
        cVar.f325825b = o.b(cVar.f325824a, strA);
        arrayList.add(cVar);
        String string2 = context.getResources().getString(R.string.duu);
        o.f(string2, "getString(...)");
        c cVar2 = new c(string2, false, 2, null);
        cVar2.f325825b = o.b(cVar2.f325824a, strA);
        arrayList.add(cVar2);
        String string3 = context.getResources().getString(R.string.dur);
        o.f(string3, "getString(...)");
        c cVar3 = new c(string3, false, 2, null);
        cVar3.f325825b = o.b(cVar3.f325824a, strA);
        arrayList.add(cVar3);
        if (z16) {
            String string4 = context.getResources().getString(R.string.dup);
            o.f(string4, "getString(...)");
            c cVar4 = new c(string4, false, 2, null);
            cVar4.f325825b = o.b(cVar4.f325824a, strA);
            arrayList.add(cVar4);
        }
        if (z19) {
            String string5 = context.getResources().getString(R.string.lz6);
            o.f(string5, "getString(...)");
            c cVar5 = new c(string5, false, 2, null);
            cVar5.f325825b = o.b(cVar5.f325824a, strA);
            arrayList.add(cVar5);
        }
        this.f325831n.notifyDataSetChanged();
    }
}
