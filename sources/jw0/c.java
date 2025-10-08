package jw0;

import com.tencent.mm.plugin.appbrand.jsapi.la;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.oh5;
import wq4.re5;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f284391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f284392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f284393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f284394g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f284395h;

    public c(d dVar, List list, String str, String str2, int i16) {
        this.f284395h = dVar;
        this.f284391d = list;
        this.f284392e = str;
        this.f284393f = str2;
        this.f284394g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = new LinkedList();
        for (String str : this.f284391d) {
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = str;
            oh5Var.f406578e = true;
            linkedList.add(oh5Var);
        }
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = this.f284392e;
        oh5Var2.f406578e = true;
        oh5 oh5Var3 = new oh5();
        oh5Var3.f406577d = this.f284393f;
        oh5Var3.f406578e = true;
        j1.d().a(la.CTRL_INDEX, this.f284395h);
        a aVar = new a(linkedList.size(), linkedList, oh5Var2, oh5Var3);
        re5 re5Var = aVar.f284386f;
        if (re5Var != null) {
            re5Var.f408998h = this.f284394g;
        }
        j1.d().g(aVar);
    }
}
