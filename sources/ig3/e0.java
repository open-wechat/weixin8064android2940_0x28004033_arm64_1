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
public final class e0 implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileTabVideoFragment f269924d;

    public e0(BizProfileTabVideoFragment bizProfileTabVideoFragment) {
        this.f269924d = bizProfileTabVideoFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        fk fkVar;
        hk hkVar = (hk) obj;
        if (hkVar == null) {
            return;
        }
        BizProfileTabVideoFragment bizProfileTabVideoFragment = this.f269924d;
        if (bizProfileTabVideoFragment.O().f400834h == null) {
            hkVar.f400834h = hkVar.f400834h;
        } else {
            sj sjVar = hkVar.f400834h;
            if (sjVar != null && (fkVar = sjVar.f409898g) != null) {
                bizProfileTabVideoFragment.O().f400834h.f409898g = fkVar;
            }
        }
        sj sjVar2 = hkVar.f400834h;
        if (sjVar2 != null) {
            LinkedList linkedList = sjVar2.f409895d;
            if (linkedList != null && (!linkedList.isEmpty())) {
                List list = bizProfileTabVideoFragment.f145282m;
                int size = ((ArrayList) list).size();
                ((ArrayList) list).addAll(linkedList);
                a0 a0Var = bizProfileTabVideoFragment.f145281i;
                if (a0Var == null) {
                    kotlin.jvm.internal.o.o("mVideoAdapter");
                    throw null;
                }
                a0Var.notifyItemRangeInserted(size, linkedList.size());
            }
            a0 a0Var2 = bizProfileTabVideoFragment.f145281i;
            if (a0Var2 == null) {
                kotlin.jvm.internal.o.o("mVideoAdapter");
                throw null;
            }
            fk fkVar2 = sjVar2.f409898g;
            a0Var2.v(fkVar2 != null && fkVar2.f399127e == 0);
        }
    }
}
