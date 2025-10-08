package mi2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.uc0;
import wq4.xc0;

/* loaded from: classes10.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f305479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f305480e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f305479d = kVar;
        this.f305480e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList<uc0> list;
        LinkedList list2;
        k kVar = this.f305479d;
        kVar.f305491g = null;
        ArrayList arrayList = kVar.f305492h;
        int size = arrayList.size();
        com.tencent.mm.modelbase.f fVar = this.f305480e;
        int i16 = fVar.f66520a;
        if (i16 == 0 && fVar.f66521b == 0) {
            StringBuilder sb6 = new StringBuilder("updateLastOffset, from:");
            sb6.append(kVar.f305486b);
            sb6.append(", to:");
            xc0 xc0Var = (xc0) fVar.f66523d;
            sb6.append(xc0Var != null ? xc0Var.getInteger(4) : kVar.f305486b);
            String string = sb6.toString();
            String str = kVar.f305490f;
            m2.j(str, string, null);
            StringBuilder sb7 = new StringBuilder("result size:");
            xc0 xc0Var2 = (xc0) fVar.f66523d;
            sb7.append((xc0Var2 == null || (list2 = xc0Var2.getList(1)) == null) ? null : Integer.valueOf(list2.size()));
            m2.j(str, sb7.toString(), null);
            xc0 xc0Var3 = (xc0) fVar.f66523d;
            kVar.f305486b = xc0Var3 != null ? xc0Var3.getInteger(4) : kVar.f305486b;
            xc0 xc0Var4 = (xc0) fVar.f66523d;
            if (xc0Var4 != null && (list = xc0Var4.getList(1)) != null) {
                for (uc0 uc0Var : list) {
                    if (uc0Var != null) {
                        String string2 = uc0Var.getString(10);
                        if (string2 == null) {
                            string2 = "";
                        }
                        arrayList.add(new a(uc0Var, string2));
                    }
                }
            }
            kVar.f305488d.v(Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66523d, Integer.valueOf(size), Integer.valueOf(arrayList.size()));
        } else {
            kVar.f305488d.v(Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66523d, Integer.valueOf(size), Integer.valueOf(size));
        }
        return f0.f319900a;
    }
}
