package ce2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;
import tw4.u7;
import wq4.i35;

/* loaded from: classes.dex */
public final class r implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f23211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f23212b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f23213c;

    public r(t tVar, ArrayList arrayList, ArrayList arrayList2) {
        this.f23211a = tVar;
        this.f23212b = arrayList;
        this.f23213c = arrayList2;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public final void onResult(boolean z16, Object obj, Object obj2) {
        t tVar = this.f23211a;
        com.tencent.mm.ui.widget.picker.b0 b0Var = tVar.A;
        if (b0Var != null) {
            b0Var.d();
        }
        if (z16) {
            try {
                ArrayList arrayList = this.f23212b;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.CharSequence");
                int iA0 = n0.a0(arrayList, (CharSequence) obj);
                Object obj3 = this.f23213c.get(iA0);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.CharSequence");
                int iIndexOf = ((List) obj3).indexOf((CharSequence) obj2);
                int i16 = (iA0 * 3600) + (iIndexOf * 60);
                StringBuilder sb6 = new StringBuilder("chosen time:");
                sb6.append(obj);
                sb6.append(' ');
                sb6.append(obj2);
                sb6.append(",firstChosenIndex:");
                sb6.append(iA0);
                sb6.append(",secChosenIndex:");
                sb6.append(iIndexOf);
                sb6.append(",duration:");
                sb6.append(i16);
                sb6.append(",preview_type:");
                i35 i35Var = (i35) tVar.C.getCustom(3);
                boolean z17 = false;
                sb6.append(i35Var != null ? Integer.valueOf(i35Var.getInteger(0)) : null);
                m2.j("FinderLiveChargeWhiteListUIC", sb6.toString(), null);
                if (i16 <= 0) {
                    u7.m(tVar.getActivity(), tVar.getActivity().getResources().getString(R.string.f47399d91));
                    return;
                }
                tVar.D = true;
                i35 i35Var2 = (i35) tVar.C.getCustom(3);
                if (i35Var2 != null && i35Var2.getInteger(0) == 2) {
                    z17 = true;
                }
                if (z17) {
                    i35 i35Var3 = (i35) tVar.C.getCustom(3);
                    if (i35Var3 != null) {
                        i35Var3.set(2, Integer.valueOf(i16));
                    }
                } else {
                    i35 i35Var4 = (i35) tVar.C.getCustom(3);
                    if (i35Var4 != null) {
                        i35Var4.set(1, Integer.valueOf(i16));
                    }
                }
                tVar.F3();
            } catch (Throwable th6) {
                m2.j("FinderLiveChargeWhiteListUIC", th6.getMessage(), null);
            }
        }
    }
}
