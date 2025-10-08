package s72;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.coroutines.Continuation;
import wq4.an0;
import wq4.i42;
import wq4.n95;
import wq4.q36;
import wq4.v85;
import wq4.vn3;

/* loaded from: classes2.dex */
public final class o3 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v3 f353189d;

    public o3(v3 v3Var) {
        this.f353189d = v3Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        kotlinx.coroutines.x0 x0Var;
        kotlinx.coroutines.x0 x0Var2;
        FinderItem feedObject;
        i42 i42Var = (i42) obj;
        if (i42Var != null) {
            v3 v3Var = this.f353189d;
            u42.g gVar = v3Var.f369882d;
            BaseFinderFeed baseFinderFeed = gVar.f369889h;
            kotlinx.coroutines.q2 q2VarD = null;
            FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
            an0 an0VarD = finderObject != null ? FinderItem.Companion.d(finderObject) : null;
            if (((vn3) i42Var.getCustom(0)) != null) {
                ViewGroup viewGroup = v3Var.f353418e;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                vn3 vn3Var = (vn3) i42Var.getCustom(0);
                vn3 vn3Var2 = (vn3) i42Var.getCustom(0);
                n95 n95Var = vn3Var2 != null ? (n95) vn3Var2.getCustom(4) : null;
                q36 q36Var = an0VarD != null ? (q36) an0VarD.getCustom(8) : null;
                if (vn3Var != null && n95Var != null && q36Var != null) {
                    View view = v3Var.f353419f;
                    kotlinx.coroutines.q2 q2Var = v3Var.f353420g;
                    if (q2Var != null) {
                        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    }
                    c75.s0 s0Var = gVar.f369890i;
                    if (s0Var != null && (x0Var2 = s0Var.f20430d) != null) {
                        q2VarD = kotlinx.coroutines.l.d(x0Var2, null, null, new u3(q36Var, v3Var, vn3Var, n95Var, view, null), 3, null);
                    }
                    v3Var.f353420g = q2VarD;
                }
            } else if (((v85) i42Var.getCustom(1)) != null) {
                ViewGroup viewGroup2 = v3Var.f353418e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                v85 v85Var = (v85) i42Var.getCustom(1);
                v85 v85Var2 = (v85) i42Var.getCustom(1);
                n95 n95Var2 = v85Var2 != null ? (n95) v85Var2.getCustom(1) : null;
                q36 q36Var2 = an0VarD != null ? (q36) an0VarD.getCustom(8) : null;
                if (v85Var != null && n95Var2 != null && q36Var2 != null) {
                    View view2 = v3Var.f353419f;
                    kotlinx.coroutines.q2 q2Var2 = v3Var.f353421h;
                    if (q2Var2 != null) {
                        kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                    }
                    c75.s0 s0Var2 = gVar.f369890i;
                    if (s0Var2 != null && (x0Var = s0Var2.f20430d) != null) {
                        q2VarD = kotlinx.coroutines.l.d(x0Var, null, null, new t3(q36Var2, v3Var, v85Var, n95Var2, view2, null), 3, null);
                    }
                    v3Var.f353421h = q2VarD;
                }
            } else {
                ViewGroup viewGroup3 = v3Var.f353418e;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
