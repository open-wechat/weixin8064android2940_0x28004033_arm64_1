package ii3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.s64;

/* loaded from: classes12.dex */
public final class k0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f270375a;

    public k0(l0 l0Var) {
        this.f270375a = l0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        l0 l0Var = this.f270375a;
        l0Var.f270340x = false;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = "LogStory: getRecommendMusic callback " + i16 + ' ' + i17 + ", " + fVar.f66522c;
        String str2 = l0Var.f270321e;
        m2.j(str2, str, null);
        if (i16 == 0 && i17 == 0) {
            s64 s64Var = (s64) fVar.f66523d;
            l0Var.f270324h = s64Var.f409623d;
            LinkedList linkedList = s64Var.f409624e;
            m2.j(str2, "get audio list count:" + linkedList.size() + ", " + s64Var, null);
            di5.l lVar = l0Var.f270339w;
            if (lVar != null) {
                lVar.invoke(linkedList);
            }
        } else {
            di5.l lVar2 = l0Var.f270339w;
            if (lVar2 != null) {
                lVar2.invoke(new LinkedList());
            }
        }
        return null;
    }
}
