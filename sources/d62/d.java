package d62;

import android.os.Bundle;
import bv4.n0;
import cc2.a8;
import cc2.e8;
import cc2.p8;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import dz0.na;
import oh5.f0;
import qo4.w1;
import y62.xu;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f208358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(0);
        this.f208358d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        p8 p8Var;
        e8 e8Var;
        xu xuVar = (xu) this.f208358d.T0(xu.class);
        if (xuVar != null && (p8Var = xuVar.f432198q) != null && (e8Var = p8Var.f22525f) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("requestCode", 16);
            p8 p8Var2 = e8Var.f22221v;
            MMActivity mMActivity = p8Var2.f22521d;
            int i16 = bundle.getInt("requestCode");
            FinderObject finderObject = ((v0) p8Var2.c(v0.class)).f444180m;
            if (finderObject != null) {
                p8Var2.k(finderObject, ((x0) p8Var2.c(x0.class)).f444317q);
                FinderItem finderItemA = FinderItem.Companion.a(finderObject, 16384);
                finderItemA.setEcSource(((v0) p8Var2.c(v0.class)).S2);
                Bundle bundle2 = new Bundle();
                w1 w1Var = e8Var.f22210k;
                bundle2.putInt("quick_share_item_count", w1Var != null ? ((com.tencent.mm.pluginsdk.forward.m) w1Var).f178507e : 0);
                bundle2.putInt("Select_Conv_Type", 16);
                bundle2.putIntArray("search_range", new int[]{131075});
                bv4.m mVarC = n0.c(na.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                na.E2((na) mVarC, mMActivity, finderItemA, bundle2, 0, new a8(p8Var2, i16), 8, null);
                ((v0) p8Var2.c(v0.class)).E1 = false;
            }
        }
        return f0.f319900a;
    }
}
