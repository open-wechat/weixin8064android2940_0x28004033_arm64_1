package sc1;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import ph5.p0;
import wq4.f07;
import wq4.p37;

/* loaded from: classes4.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f07 f354669d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f354670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f07 f07Var, WeakReference weakReference) {
        super(0);
        this.f354669d = f07Var;
        this.f354670e = weakReference;
    }

    @Override // di5.a
    public Object invoke() {
        List list;
        f07 f07Var = this.f354669d;
        LinkedList wxa_item_list = f07Var.f398687d;
        kotlin.jvm.internal.o.f(wxa_item_list, "wxa_item_list");
        ArrayList arrayList = new ArrayList();
        Iterator it = wxa_item_list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            list = p0.f327427d;
            y yVar = null;
            if (!zHasNext) {
                break;
            }
            p37 p37Var = (p37) it.next();
            String str = p37Var.f407032d;
            List list2 = p37Var.f407033e;
            b5 b5VarG1 = h9.Pa().G1(str, new String[0]);
            if (b5VarG1 == null) {
                m2.s("MicroMsg.WxaAppGetUserAuthorizeScopeListWithAttrs", "doFetch, wxaAttrs of " + str + " is null", null);
            } else {
                if (list2 != null) {
                    list = list2;
                }
                yVar = new y(b5VarG1, list, p37Var.f407034f);
            }
            if (yVar != null) {
                arrayList.add(yVar);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        WeakReference weakReference = this.f354670e;
        if (zIsEmpty) {
            m2.s("MicroMsg.WxaAppGetUserAuthorizeScopeListWithAttrs", "doFetch, userAuthScopeList is empty", null);
            kotlinx.coroutines.q qVar = (kotlinx.coroutines.q) weakReference.get();
            if (qVar != null) {
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
            }
        } else {
            kotlinx.coroutines.q qVar2 = (kotlinx.coroutines.q) weakReference.get();
            if (qVar2 != null) {
                int i16 = f07Var.f398688e;
                List list3 = f07Var.f398689f;
                if (list3 != null) {
                    list = list3;
                }
                ((kotlinx.coroutines.r) qVar2).resumeWith(Result.m311constructorimpl(new f0(i16, arrayList, list)));
            }
        }
        return oh5.f0.f319900a;
    }
}
