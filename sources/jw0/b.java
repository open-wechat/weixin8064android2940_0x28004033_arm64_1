package jw0;

import com.tencent.mm.plugin.appbrand.jsapi.la;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.oh5;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f284387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f284388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f284389f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f284390g;

    public b(d dVar, List list, String str, String str2) {
        this.f284390g = dVar;
        this.f284387d = list;
        this.f284388e = str;
        this.f284389f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = new LinkedList();
        for (String str : this.f284387d) {
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = str;
            oh5Var.f406578e = true;
            linkedList.add(oh5Var);
        }
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = this.f284388e;
        oh5Var2.f406578e = true;
        oh5 oh5Var3 = new oh5();
        oh5Var3.f406577d = this.f284389f;
        oh5Var3.f406578e = true;
        j1.d().a(la.CTRL_INDEX, this.f284390g);
        j1.d().g(new a(linkedList.size(), linkedList, oh5Var2, oh5Var3));
    }
}
