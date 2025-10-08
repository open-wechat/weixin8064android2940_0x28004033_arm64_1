package q80;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public interface r0 {
    static WxRecyclerAdapter T2(r0 r0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initRingtoneSelectListAdapter");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        final com.tencent.mm.plugin.ringtone.uic.v vVar = (com.tencent.mm.plugin.ringtone.uic.v) r0Var;
        vVar.getClass();
        ArrayList arrayList = new ArrayList();
        if ((vVar.f149165d == 1) && z16) {
            yq4.n0 n0Var = new yq4.n0();
            n0Var.f438784d = 3;
            arrayList.add(new vl3.g(n0Var));
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.ringtone.uic.RingtoneDataUIC$initRingtoneSelectListAdapter$adapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataUIC", "getItemConvert, type:" + type, null);
                AppCompatActivity activity = vVar.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                int i17 = ((b3) d05.z.f207384a.a(activity).a(b3.class)).f149037f;
                return type != -3 ? type != -2 ? type != -1 ? vVar.D3() ? new vl3.f0(i17, new k(vVar), new l(vVar), new m(vVar), new n(vVar)) : new vl3.k(i17, new o(vVar), new p(vVar)) : new vl3.o() : new vl3.t() : new vl3.m();
            }
        }, arrayList, true);
        wxRecyclerAdapter.setHasStableIds(true);
        wxRecyclerAdapter.f20416o = new com.tencent.mm.plugin.ringtone.uic.j(vVar);
        vVar.f149170i = wxRecyclerAdapter;
        return wxRecyclerAdapter;
    }
}
