package x54;

import java.util.Comparator;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes9.dex */
public final class k implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f420895d;

    public k(h0 h0Var) {
        this.f420895d = h0Var;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        r44.e eVar = (r44.e) obj;
        r44.e eVar2 = (r44.e) obj2;
        h0 h0Var = this.f420895d;
        if (i0.o((String) h0Var.f292782d, eVar.f341981a, false, 2, null)) {
            if (eVar.f341982b.size() <= 1) {
                return o.i(((b64.f) eVar2.f341982b.get(0)).field_CreateTime, ((b64.f) eVar.f341982b.get(0)).field_CreateTime);
            }
            int i16 = ((b64.f) eVar.f341982b.get(1)).field_CreateTime;
            int i17 = ((b64.f) eVar.f341982b.get(0)).field_CreateTime;
            if (i16 < i17) {
                i16 = i17;
            }
            return o.i(((b64.f) eVar2.f341982b.get(0)).field_CreateTime, i16);
        }
        if (i0.o((String) h0Var.f292782d, eVar2.f341981a, false, 2, null) && eVar2.f341982b.size() > 1) {
            int i18 = ((b64.f) eVar2.f341982b.get(1)).field_CreateTime;
            int i19 = ((b64.f) eVar2.f341982b.get(0)).field_CreateTime;
            if (i18 < i19) {
                i18 = i19;
            }
            return o.i(i18, ((b64.f) eVar.f341982b.get(0)).field_CreateTime);
        }
        return o.i(((b64.f) eVar2.f341982b.get(0)).field_CreateTime, ((b64.f) eVar.f341982b.get(0)).field_CreateTime);
    }
}
