package h52;

import com.tencent.mm.plugin.scanner.j1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes3.dex */
public final class k implements io3.g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f259135d;

    public k(n nVar) {
        this.f259135d = nVar;
    }

    @Override // io3.g
    public void c5(Object obj, Object obj2) {
        String str = (String) obj;
        io3.j jVar = (io3.j) obj2;
        if (str == null || jVar == null) {
            m2.e("FinderCommentImageMenuData", "onEnd, input:" + str + " result:" + jVar, null);
            return;
        }
        List list = jVar.f271767a;
        int iB = j1.b(list);
        boolean zH = j1.h(iB);
        boolean zG = j1.g(list);
        Boolean boolValueOf = Boolean.valueOf(zH);
        n nVar = this.f259135d;
        nVar.f259140c.put(str, boolValueOf);
        nVar.f259141d.put(str, Boolean.valueOf(zG));
        m2.j("FinderCommentImageMenuData", "local translate, img " + str + ", result " + list + ", ratio " + iB + ", showTransEntrance " + zH + ", showOCREntrance " + zG, null);
    }
}
