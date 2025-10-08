package sk2;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.na;
import dz0.w6;
import fk2.f3;
import fk2.o3;
import fk2.p1;
import java.io.Serializable;
import java.util.ArrayList;
import nt0.kc;
import nt0.w1;
import pp2.f5;
import r53.i3;
import rg0.j1;
import to2.i0;
import to2.l0;
import wq4.al2;
import wq4.pw2;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f356989d;

    public k(m mVar) {
        this.f356989d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        int i16;
        int iJg;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderShareGuideEntranceUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f356989d;
        mVar.getClass();
        long jK = w1.k();
        if ((34359738368L & jK) != 0) {
            long j16 = jK & (-34359738369L);
            j1.u().d().w(147457, Long.valueOf(j16));
            m2.j(mVar.f356978d, "openFinderEntrance extstatus:" + j16, null);
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 57;
            pw2Var.f407715e = 1;
            ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        }
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119301y2).getValue()).p()).intValue();
        if (iIntValue == 0) {
            i16 = 3;
            iJg = ((f3) n0.c(f3.class)).Jg(3);
            str = "KEY_FINDER_JUMP_FOLLOW_TAB";
        } else if (iIntValue != 2) {
            iJg = 18;
            str = "KEY_FINDER_JUMP_FRIEND_TAB";
            i16 = 1;
        } else {
            iJg = ((f3) n0.c(f3.class)).Jg(4);
            str = "KEY_FINDER_JUMP_HOT_TAB";
            i16 = 4;
        }
        String string = mVar.getString(R.string.cmp);
        d05.u uVar = d05.u.f207372a;
        al2 al2VarJ3 = ((jz) uVar.c(mVar.getActivity()).a(jz.class)).J3();
        o3 o3Var = o3.f230525a;
        long jC = kc.c();
        kotlin.jvm.internal.o.d(string);
        o3.a(o3Var, al2VarJ3, 2, jC, 0, 2, string, 0, null, 128, null);
        mVar.getActivity().finish();
        ((l0) uVar.e(w6.class).a(l0.class)).A3(i16).a(i0.f366252e);
        Intent intent = new Intent();
        intent.putExtra(str, true);
        intent.putExtra("KEY_FROM_SHARE_REL", true);
        intent.putExtra("KEY_TARGET_TAB_TYPE", 4);
        intent.putExtra("KEY_GUIDE_BAR_OBJ_ID", (Serializable) null);
        String string2 = al2VarJ3.getString(1);
        int i17 = (string2 == null || (str2 = (String) wk5.n0.a0(string2, new char[]{'-'}, false, 0, 6, null).get(0)) == null) ? -1 : Integer.parseInt(str2);
        if (i17 > 0 && iJg > 0) {
            ((w6) ((f5) n0.c(f5.class))).Rb(i17, 9, iJg, intent);
        }
        p1.f230543a.d();
        bv4.m mVarC = n0.c(j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        na.s1((na) mVarC, mVar.getActivity(), intent, 1, false, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderShareGuideEntranceUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
