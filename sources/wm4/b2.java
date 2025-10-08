package wm4;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f393703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f393704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f393705f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(d2 d2Var, int i16, String str) {
        super(0);
        this.f393703d = d2Var;
        this.f393704e = i16;
        this.f393705f = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        Object next;
        x0 x0Var;
        us4.n nVar;
        d2 d2Var = this.f393703d;
        try {
            Iterator it = d2Var.f393731f.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                i16 = this.f393704e;
                if (!zHasNext) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((s1) next).f393922a == ((long) i16)) {
                    break;
                }
            }
            s1 s1Var = (s1) next;
            if (s1Var != null) {
                long j16 = s1Var.f393922a;
                int iOptInt = new JSONObject(this.f393705f).optInt("animEnd");
                ArrayList arrayList = d2Var.f393731f;
                if (iOptInt == 1 || iOptInt == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#weVisionJsonCallback ptr=" + i16 + " end. remove now", null);
                    lc0.y yVar = d2Var.f393728c;
                    if (yVar != null) {
                        ((k4) yVar).u(j16);
                    }
                    arrayList.remove(s1Var);
                } else if (iOptInt == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#weVisionJsonCallback ptr=" + i16 + " stage:" + s1Var.f393925d + "->222", null);
                    s1Var.f393925d = 222;
                    Iterator it5 = arrayList.iterator();
                    kotlin.jvm.internal.o.f(it5, "iterator(...)");
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        kotlin.jvm.internal.o.f(next2, "next(...)");
                        s1 s1Var2 = (s1) next2;
                        if (kotlin.jvm.internal.o.b(s1Var2.f393923b, s1Var.f393923b)) {
                            break;
                        }
                        lc0.y yVar2 = d2Var.f393728c;
                        if (yVar2 != null) {
                            ((k4) yVar2).u(s1Var2.f393922a);
                        }
                        it5.remove();
                    }
                    if (s1Var.f393926e) {
                        lc0.y yVar3 = d2Var.f393728c;
                        if (yVar3 != null) {
                            ((k4) yVar3).u(j16);
                        }
                        arrayList.remove(s1Var);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#weVisionJsonCallback done. workingEffectNativeIds.size=" + arrayList.size(), null);
                if (arrayList.isEmpty() && (x0Var = d2Var.f393732g) != null && (nVar = ((l72.g) x0Var).f296368b) != null) {
                    nVar.a(0);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePkGiftEffect", e16.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
