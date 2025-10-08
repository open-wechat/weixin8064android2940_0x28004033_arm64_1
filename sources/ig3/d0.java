package ig3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabVideoFragment;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.fk;
import wq4.hk;
import wq4.sj;

/* loaded from: classes13.dex */
public final class d0 implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileTabVideoFragment f269923d;

    public d0(BizProfileTabVideoFragment bizProfileTabVideoFragment) {
        this.f269923d = bizProfileTabVideoFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        fk fkVar;
        LinkedList linkedList;
        hk hkVar = (hk) obj;
        if (hkVar == null) {
            return;
        }
        hk hkVar2 = new hk();
        BizProfileTabVideoFragment bizProfileTabVideoFragment = this.f269923d;
        bizProfileTabVideoFragment.getClass();
        bizProfileTabVideoFragment.f145266e = hkVar2;
        bizProfileTabVideoFragment.O().f400834h = hkVar.f400834h;
        sj sjVar = bizProfileTabVideoFragment.O().f400834h;
        if ((sjVar == null || (linkedList = sjVar.f409895d) == null || !(linkedList.isEmpty() ^ true)) ? false : true) {
            List list = bizProfileTabVideoFragment.f145282m;
            ((ArrayList) list).clear();
            LinkedList Msg = hkVar.f400834h.f409895d;
            kotlin.jvm.internal.o.f(Msg, "Msg");
            ((ArrayList) list).addAll(Msg);
            a0 a0Var = bizProfileTabVideoFragment.f145281i;
            if (a0Var == null) {
                kotlin.jvm.internal.o.o("mVideoAdapter");
                throw null;
            }
            a0Var.notifyDataSetChanged();
            sj sjVar2 = bizProfileTabVideoFragment.O().f400834h;
            if (sjVar2 != null && (fkVar = sjVar2.f409898g) != null) {
                a0 a0Var2 = bizProfileTabVideoFragment.f145281i;
                if (a0Var2 == null) {
                    kotlin.jvm.internal.o.o("mVideoAdapter");
                    throw null;
                }
                a0Var2.v(fkVar.f399127e == 0);
            }
        } else {
            a0 a0Var3 = bizProfileTabVideoFragment.f145281i;
            if (a0Var3 == null) {
                kotlin.jvm.internal.o.o("mVideoAdapter");
                throw null;
            }
            a0Var3.v(false);
        }
        String strB = com.tencent.mm.plugin.profile.ui.tab.a.b(bizProfileTabVideoFragment.getContext(), 64, hkVar);
        a0 a0Var4 = bizProfileTabVideoFragment.f145281i;
        if (a0Var4 == null) {
            kotlin.jvm.internal.o.o("mVideoAdapter");
            throw null;
        }
        if (strB == null) {
            strB = "";
        }
        a0Var4.f269916h = strB;
    }
}
