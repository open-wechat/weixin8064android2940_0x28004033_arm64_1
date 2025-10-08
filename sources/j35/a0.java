package j35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class a0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f276523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f276524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.x f276525f;

    public a0(HashMap map, d0 d0Var, x25.x xVar) {
        this.f276523d = map;
        this.f276524e = d0Var;
        this.f276525f = xVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        fs2.u uVar;
        d0 d0Var;
        ft4.f stateCenter;
        x25.l0 l0Var;
        fs2.u uVar2 = (fs2.u) obj;
        int i16 = 0;
        Integer num = new Integer(0);
        HashMap map = this.f276523d;
        map.put(num, uVar2);
        d0 d0Var2 = this.f276524e;
        ft4.f fVarD3 = d0Var2.D3();
        if (fVarD3 != null) {
            ArrayList arrayList = new ArrayList();
            List list = uVar2.f233130e;
            if (list != null) {
                int i17 = 0;
                for (Object obj2 : list) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    fs2.w wVar = (fs2.w) obj2;
                    d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(wVar.f233145e, true);
                    if (d3VarN == null || d3VarN.v2()) {
                        uVar = uVar2;
                        d0Var = d0Var2;
                    } else {
                        w25.g gVar = new w25.g(0L, wVar, uVar2.f233129d, i17, 1, null);
                        s25.h hVar = s25.j.G;
                        int i19 = s25.j.S;
                        String strH1 = d3VarN.h1();
                        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                        String id6 = hVar.a(strH1, i19, i16);
                        AppCompatActivity activity = d0Var2.getActivity();
                        String str = (String) ((oh5.n) d0Var2.f276538g).getValue();
                        kotlin.jvm.internal.o.f(str, "<get-selectShowHeadDisplay>(...)");
                        String str2 = (String) ((oh5.n) d0Var2.f276539h).getValue();
                        kotlin.jvm.internal.o.f(str2, "<get-chatroomSessionWord>(...)");
                        kotlin.jvm.internal.o.g(activity, "activity");
                        kotlin.jvm.internal.o.g(id6, "id");
                        uVar = uVar2;
                        t25.e eVarB = t25.b.f360362a.b(activity, gVar.f388689c, d3VarN, gVar.f388688b, null);
                        d0Var = d0Var2;
                        String strH12 = d3VarN.h1();
                        kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                        CharSequence charSequence = eVarB.f360366a;
                        if (charSequence == null) {
                            charSequence = "";
                        }
                        s25.j jVar = new s25.j(id6, i19, strH12, charSequence, gVar, 0, 32, null);
                        jVar.k(eVarB.f360367b);
                        if ((activity instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) activity).getStateCenter()) != null && (l0Var = (x25.l0) stateCenter.getState()) != null) {
                            jVar.f351545x = l0Var.e();
                            String str3 = jVar.f351530f;
                            jVar.f351544w = l0Var.f(str3);
                            jVar.f351543v = l0Var.d(str3);
                        }
                        if (jVar.f351544w) {
                            jVar.f351537p = str;
                        } else {
                            jVar.f351537p = str2;
                        }
                        jVar.f351538q = activity.getResources().getColor(R.color.f35332c);
                        arrayList.add(jVar);
                    }
                    uVar2 = uVar;
                    d0Var2 = d0Var;
                    i17 = i18;
                    i16 = 0;
                }
            }
            fVarD3.v(new x25.t(this.f276525f, map, arrayList));
        }
        return oh5.f0.f319900a;
    }
}
