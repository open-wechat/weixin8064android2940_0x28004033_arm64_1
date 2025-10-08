package dk2;

import java.util.LinkedList;
import oh5.f0;
import wq4.uk1;

/* loaded from: classes9.dex */
public final class n implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ o f212148a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f212149b;

    public n(o oVar, di5.l lVar) {
        this.f212148a = oVar;
        this.f212149b = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        o oVar = this.f212148a;
        if (i16 == 0 && fVar.f66521b == 0) {
            oVar.f212153i = ((uk1) fVar.f66523d).getByteString(3);
            boolean z16 = true;
            oVar.f212155n = ((uk1) fVar.f66523d).getBoolean(1);
            oVar.f212151g.addAll(((uk1) fVar.f66523d).getList(2));
            String string = ((uk1) fVar.f66523d).getString(4);
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                oVar.f212154m = ((uk1) fVar.f66523d).getString(4);
                LinkedList list = ((uk1) fVar.f66523d).getList(6);
                kotlin.jvm.internal.o.f(list, "getResolution_node_list(...)");
                oVar.f212152h = list;
                di5.l lVar = this.f212149b;
                if (lVar != null) {
                    String str = oVar.f212154m;
                    kotlin.jvm.internal.o.d(str);
                    lVar.invoke(str);
                }
            }
        } else {
            String str2 = oVar.f212150f;
        }
        return f0.f319900a;
    }
}
