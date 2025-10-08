package hv2;

import com.tencent.mm.modelbase.c3;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f265332a = new m();

    public static final void a(m mVar, String str) {
        mVar.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        xt2.c cVar = new xt2.c();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        cVar.f427612d = linkedList;
        lVar.f66574a = cVar;
        lVar.f66575b = new xt2.d();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gameconfigappsvr/geturlliteconf";
        lVar.f66577d = 4830;
        c3.d(lVar.a(), new k(str), false);
    }
}
