package cj2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s2 f24083d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(s2 s2Var) {
        super(0);
        this.f24083d = s2Var;
    }

    @Override // di5.a
    public Object invoke() {
        r1 r1Var = new r1(a3.f181960a);
        LinkedList list = this.f24083d.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ah0.v.t(((FinderObject) it.next()).getId()).concat("\n"));
        }
        String string = arrayList.toString();
        r1Var.g(string);
        r1Var.t("Debug(\u63a8\u8350\u6d41\u9884\u52a0\u8f7dfeedId)");
        r1Var.n("\u590d\u5236");
        r1Var.l(new f1(string, r1Var));
        r1Var.j("\u53d6\u6d88");
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
