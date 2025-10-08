package pg2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import oh5.f0;
import wq4.dr1;
import wq4.w21;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w21 f327037d;

    /* renamed from: e */
    public final /* synthetic */ g f327038e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(w21 w21Var, g gVar) {
        super(0);
        this.f327037d = w21Var;
        this.f327038e = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        String string2;
        mh2.d dVar = mh2.d.f304978a;
        w21 w21Var = this.f327037d;
        LinkedList list = w21Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getTab_list(...)");
        m2.j("NearbyPreloadManager", "onGetLiveTabList tabSize:" + list.size(), null);
        LinkedList linkedList = mh2.d.f304981d;
        linkedList.clear();
        linkedList.addAll(list);
        di5.s sVar = this.f327038e.f327046n;
        if (sVar != null) {
            String string3 = w21Var.getString(7);
            String str = string3 == null ? "" : string3;
            dr1 dr1Var = (dr1) w21Var.getCustom(2);
            String str2 = (dr1Var == null || (string2 = dr1Var.getString(2)) == null) ? "" : string2;
            dr1 dr1Var2 = (dr1) w21Var.getCustom(2);
            String str3 = (dr1Var2 == null || (string = dr1Var2.getString(3)) == null) ? "" : string;
            LinkedList list2 = w21Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getTab_list(...)");
            sVar.v(str, str2, str3, list2, Boolean.valueOf(w21Var.getInteger(8) == 1));
        }
        m2.j("NearbyLiveSquareTabFetcher", "onSceneEnd list:" + w21Var.getList(1), null);
        return f0.f319900a;
    }
}
