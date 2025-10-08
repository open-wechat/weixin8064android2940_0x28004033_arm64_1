package cc2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.fz1;

/* loaded from: classes.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fz1 f22186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f22187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f22188f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f22189g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h3 f22190h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f22191i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ fz1 f22192m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(fz1 fz1Var, ArrayList arrayList, ArrayList arrayList2, int i16, h3 h3Var, View view, fz1 fz1Var2) {
        super(0);
        this.f22186d = fz1Var;
        this.f22187e = arrayList;
        this.f22188f = arrayList2;
        this.f22189g = i16;
        this.f22190h = h3Var;
        this.f22191i = view;
        this.f22192m = fz1Var2;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        fz1 fz1Var = this.f22186d;
        fz1Var.getList(4).clear();
        LinkedList list = fz1Var.getList(4);
        ArrayList arrayList = this.f22187e;
        list.addAll(arrayList);
        fz1Var.getList(2).clear();
        fz1Var.getList(2).addAll(this.f22188f);
        fz1Var.set(1, Boolean.TRUE);
        int i16 = this.f22189g;
        fz1Var.set(5, Integer.valueOf(i16 > 0 ? i16 : arrayList.size()));
        com.tencent.mm.sdk.platformtools.m2.j("AnchorRecommendOption", "onDispatch: refreshCityRangeUI, cityNameList=" + ph5.n0.e0(this.f22187e, "\u3001", null, null, 0, null, null, 62, null) + ", cityCount=" + i16, null);
        View rootView = this.f22191i;
        kotlin.jvm.internal.o.f(rootView, "$rootView");
        h3 h3Var = this.f22190h;
        h3Var.t(rootView, fz1Var);
        h3Var.u(rootView, this.f22192m, fz1Var);
        return oh5.f0.f319900a;
    }
}
