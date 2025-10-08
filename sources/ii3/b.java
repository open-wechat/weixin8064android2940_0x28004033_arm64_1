package ii3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.s64;

/* loaded from: classes12.dex */
public final class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e f270300a;

    public b(e eVar) {
        this.f270300a = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        e eVar = this.f270300a;
        eVar.f270340x = false;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = "LogStory: getRecommendMusic callback " + i16 + ' ' + i17 + ", " + fVar.f66522c;
        String str2 = eVar.f270321e;
        m2.j(str2, str, null);
        if (i16 == 0 && i17 == 0) {
            s64 s64Var = (s64) fVar.f66523d;
            eVar.f270324h = s64Var.f409623d;
            LinkedList linkedList = s64Var.f409624e;
            m2.j(str2, "get audio list count:" + linkedList.size() + ", " + s64Var, null);
            di5.l lVar = eVar.f270339w;
            if (lVar != null) {
                lVar.invoke(linkedList);
            }
        } else {
            di5.l lVar2 = eVar.f270339w;
            if (lVar2 != null) {
                lVar2.invoke(new LinkedList());
            }
        }
        return null;
    }
}
