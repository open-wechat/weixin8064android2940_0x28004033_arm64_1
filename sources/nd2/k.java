package nd2;

import android.view.MenuItem;
import java.util.LinkedList;
import wq4.f7;
import wq4.kw1;
import wq4.qw2;
import wq4.sl6;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f310189d;

    public k(p pVar) {
        this.f310189d = pVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        kw1 kw1Var = new kw1();
        kw1Var.set(0, "https://dldir1.qq.com/weixin/checkresupdate/gift-goal-haptics-test-ani_56bc938338e44c248498b7f5c53bed20.pag");
        kw1Var.set(4, "https://dldir1.qq.com/weixin/checkresupdate/gift-goal-haptics-test-ani_56bc938338e44c248498b7f5c53bed20.pag");
        kw1Var.set(2, 1);
        kw1Var.set(3, null);
        f7 f7Var = new f7();
        qw2 qw2Var = new qw2();
        qw2Var.set(0, "https://dldir1.qq.com/weixin/checkresupdate/gift-goal-haptics-test-sfx_978864974a644da596826d2abfa1f6a8.mp3");
        f7Var.set(0, qw2Var);
        LinkedList list = f7Var.getList(1);
        sl6 sl6Var = new sl6();
        sl6Var.set(0, 0L);
        sl6Var.set(1, 500L);
        list.add(sl6Var);
        LinkedList list2 = f7Var.getList(1);
        sl6 sl6Var2 = new sl6();
        sl6Var2.set(0, 1000L);
        sl6Var2.set(1, 500L);
        list2.add(sl6Var2);
        LinkedList list3 = f7Var.getList(1);
        sl6 sl6Var3 = new sl6();
        sl6Var3.set(0, 2000L);
        sl6Var3.set(1, 500L);
        list3.add(sl6Var3);
        LinkedList list4 = f7Var.getList(1);
        sl6 sl6Var4 = new sl6();
        sl6Var4.set(0, 3000L);
        sl6Var4.set(1, 500L);
        list4.add(sl6Var4);
        kw1Var.set(6, f7Var);
        kw1Var.set(7, (f7) kw1Var.getCustom(6));
        com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(kw1Var.toByteArray());
        p pVar = this.f310189d;
        xa1 xa1VarA = p.a(pVar, gVar, 20096);
        ld2.j1 j1Var = ((zd2.v0) pVar.f310211b.a(zd2.v0.class)).f444149g;
        j82.a aVar = new j82.a(xa1VarA);
        aVar.f278517b = 6000000L;
        ((ld2.e1) j1Var).b(aVar);
        return true;
    }
}
