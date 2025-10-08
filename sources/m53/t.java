package m53;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.po;
import n53.p1;
import urgen.ur_54A4.UR_1007;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class t implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f302724d;

    public t(v vVar) {
        this.f302724d = vVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        po poVar;
        j9 j9Var = (j9) obj;
        v vVar = this.f302724d;
        String str = vVar.f302726d;
        StringBuilder sb6 = new StringBuilder("LongVideo-Trace, reddot expose change: ");
        ra raVar = j9Var.f99559c;
        sb6.append(raVar != null ? raVar.field_tips_uuid : null);
        sb6.append(", invalid: ");
        sb6.append(vVar.f302727e);
        sb6.append(", show: ");
        boolean z16 = j9Var.f99557a;
        sb6.append(z16);
        m2.j(str, sb6.toString(), null);
        if (vVar.f302727e || !z16) {
            return;
        }
        ra raVar2 = j9Var.f99559c;
        lk2 lk2Var = (raVar2 == null || !raVar2.l1()) ? null : raVar2.field_ctrInfo;
        if (lk2Var == null) {
            poVar = null;
        } else {
            try {
                poVar = new po();
                poVar.parseFrom(lk2Var.toByteArray());
            } catch (Exception unused) {
            }
        }
        UR_1007.UR_29C5(((p1) p1.f308979d.a()).getCppPointer(), poVar != null ? poVar.toByteArray() : null);
    }
}
