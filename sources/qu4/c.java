package qu4;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.dw3;
import wq4.ew3;

/* loaded from: classes10.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f340409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dw3 f340410e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dw3 f340411f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, dw3 dw3Var, dw3 dw3Var2) {
        super(0);
        this.f340409d = i16;
        this.f340410e = dw3Var;
        this.f340411f = dw3Var2;
    }

    @Override // di5.a
    public Object invoke() {
        dw3 dw3Var;
        int i16 = -1;
        e.f340419g--;
        int i17 = 0;
        int i18 = this.f340409d;
        if (i18 == 2) {
            e eVar = e.f340413a;
            String LensId = this.f340410e.f397704d;
            o.f(LensId, "LensId");
            ew3 ew3Var = e.f340418f;
            LinkedList lensInfoList = ew3Var.f398555d;
            o.f(lensInfoList, "lensInfoList");
            Iterator it = lensInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (o.b(((dw3) it.next()).f397704d, LensId)) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
            if (i16 >= 0) {
                ew3Var.f398555d.remove(i16);
                eVar.b();
            }
        } else if (i18 == 0 && (dw3Var = this.f340411f) != null) {
            LinkedList lensInfoList2 = e.f340418f.f398555d;
            o.f(lensInfoList2, "lensInfoList");
            Iterator it5 = lensInfoList2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (o.b(((dw3) it5.next()).f397704d, dw3Var.f397704d)) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
            if (i16 > 0) {
                Object obj = e.f340418f.f398555d.get(i16);
                o.f(obj, "get(...)");
                dw3 dw3Var2 = (dw3) obj;
                dw3Var2.f397704d = dw3Var.f397704d;
                dw3Var2.f397708h = dw3Var.f397708h;
                dw3Var2.f397705e = dw3Var.f397705e;
                dw3Var2.f397706f = dw3Var.f397706f;
                dw3Var2.f397707g = dw3Var.f397707g;
            }
        }
        return f0.f319900a;
    }
}
