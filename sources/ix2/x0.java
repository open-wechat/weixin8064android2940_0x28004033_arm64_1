package ix2;

import android.content.Intent;
import android.util.Pair;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f274973d;

    public x0(f1 f1Var) {
        this.f274973d = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        hx2.a aVarF;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/SuggestSolitatireTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.groupsolitaire.SuggestSolitatireTips", "click Tips", null);
        f1 f1Var = this.f274973d;
        if (f1Var.f274914l == null && !gx2.g.B(f1Var.f274904b, f1Var.f274924v)) {
            m2.e("MicroMsg.groupsolitaire.SuggestSolitatireTips", "why here???", null);
            ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/SuggestSolitatireTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        hx2.a aVar = f1Var.f274914l;
        if (aVar == null) {
            f1Var.f274914l = new hx2.a();
            f1Var.f274914l.H = f1Var.f274915m + "\n";
            hx2.a aVar2 = f1Var.f274914l;
            aVar2.field_key = gx2.g.o(aVar2);
            hx2.a aVar3 = f1Var.f274914l;
            aVar3.K = ".";
            aVar3.Q = 1;
            intent.putExtra("key_group_solitatire_create", true);
            intent.putExtra("key_group_solitatire_scene", 4);
        } else {
            aVar.field_key = gx2.g.o(aVar);
            String str = f1Var.f274913k;
            String str2 = f1Var.f274914l.field_key;
            Pair pair = (x8.K0(str2) || (aVarF = ((cx2.e) bv4.n0.c(cx2.e.class)).aa().f(str, str2)) == null) ? new Pair(Boolean.FALSE, null) : new Pair(Boolean.TRUE, aVarF);
            if (!((Boolean) pair.first).booleanValue()) {
                if (!gx2.g.D(f1Var.f274904b, f1Var.f274924v)) {
                    f1Var.f274914l.H = f1Var.f274904b.getString(R.string.fsk) + "\n" + f1Var.f274914l.H;
                    hx2.a aVar4 = f1Var.f274914l;
                    aVar4.field_key = gx2.g.o(aVar4);
                }
                intent.putExtra("key_group_solitatire_create", true);
            } else if (f1Var.f274927y) {
                intent.putExtra("key_group_solitatire_create", true);
                if (!gx2.g.D(f1Var.f274904b, f1Var.f274924v)) {
                    f1Var.f274914l.H = f1Var.f274904b.getString(R.string.fsk) + "\n" + f1Var.f274914l.H;
                    hx2.a aVar5 = f1Var.f274914l;
                    aVar5.field_key = gx2.g.o(aVar5);
                }
            } else {
                intent.putExtra("key_group_solitatire_create", false);
                f1Var.f274914l = gx2.g.J(f1Var.f274914l, f1Var.f274920r, (hx2.a) pair.second);
            }
            intent.putExtra("key_group_solitatire_scene", 3);
        }
        intent.putExtra("key_group_solitatire_key", f1Var.f274914l.field_key);
        intent.putExtra("key_group_solitatire_chatroom_username", f1Var.f274913k);
        gx2.g.e(f1Var.f274913k, f1Var.f274914l);
        ((cx2.e) bv4.n0.c(cx2.e.class)).aa().k(f1Var.f274913k, f1Var.f274914l);
        oq4.l.r(f1Var.f274905c, "groupsolitaire", ".ui.GroupSolitatireEditUI", intent, 3001, new w0(this));
        f1Var.a();
        ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/SuggestSolitatireTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
