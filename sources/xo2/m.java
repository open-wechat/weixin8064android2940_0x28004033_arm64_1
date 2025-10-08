package xo2;

import ah0.v;
import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.o1;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.component.UIComponent;
import l44.a0;
import nt0.w1;
import rn0.q;
import wq4.um2;

/* loaded from: classes7.dex */
public final class m extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f425732d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f425733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final boolean B3(int i16, long j16) {
        oh5.l lVar;
        FinderObject feedObject;
        boolean z16;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!((a0) n0.c(a0.class)).isTeenMode()) {
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z = true;
            } else {
                String str2 = z.f182616a;
            }
            if (z && ((Boolean) ((q32.a) ((oh5.n) a20.f118998dd).getValue()).p()).booleanValue()) {
                D3(j16);
            }
            return true;
        }
        if (i16 == 17 || i16 == 18 || i16 == 20 || i16 == 155) {
            D3(j16);
            return true;
        }
        boolean z17 = ((a0) n0.c(a0.class)).X7() == 1;
        String strConcat = "finder_feedId_".concat(v.t(j16));
        if (z17) {
            FinderItem finderItemH = cl2.k.f24702a.h(j16);
            int permissionFlag = (finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null) ? -1 : feedObject.getPermissionFlag();
            if (((8388608 & permissionFlag) > 0) || permissionFlag == -1) {
                lVar = permissionFlag == -1 ? new oh5.l(Boolean.TRUE, "\u672c\u5730\u65e0feed\u7f13\u5b58\uff0c\u5148\u653e\u8fc7") : new oh5.l(Boolean.TRUE, "\u7b26\u5408\u89c4\u5219\uff08\u9752\u5c11\u5e74\u5185\u5bb9 && \u5728\u5b89\u5168\u6c60\u5185\uff09");
            } else {
                boolean zId = ((a0) n0.c(a0.class)).Id(4, strConcat);
                lVar = new oh5.l(Boolean.valueOf(zId), "\u5185\u5bb9\u4e0d\u5728\u5b89\u5168\u6c60\u5185(\u4e34\u65f6\u6388\u6743\uff1a" + zId + ')');
            }
        } else {
            boolean zId2 = ((a0) n0.c(a0.class)).Id(4, strConcat);
            lVar = new oh5.l(Boolean.valueOf(zId2), "\u9752\u5c11\u5e74-\u4e0d\u53ef\u8bbf\u95ee(\u4e34\u65f6\u6388\u6743\uff1a" + zId2 + ')');
        }
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        m2.j("MicroMsg.FinderTeenModeTempAuthMgr", "cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms reason=" + ((String) lVar.f319908e), null);
        if (zBooleanValue) {
            D3(j16);
        }
        return zBooleanValue;
    }

    public final void C3(long j16, String authContent) {
        String string;
        um2 um2Var;
        kotlin.jvm.internal.o.g(authContent, "authContent");
        if (this.f425732d || this.f425733e) {
            return;
        }
        this.f425732d = true;
        boolean z16 = x8.f182599a;
        q qVarU = q.u(authContent);
        pp2.i iVar = qVarU != null ? (pp2.i) qVarU.x(pp2.i.class) : null;
        String str = "<fromusr>" + w1.s() + "</fromusr><type>49</type><content>" + x8.p(authContent) + "</content>";
        kotlin.jvm.internal.o.f(str, "toString(...)");
        String strConcat = "finder_feedId_".concat(v.t(j16));
        m2.j("MicroMsg.FinderTeenModeTempAuthMgr", "jumpToAuthorization to isChecking " + this.f425732d + " isFinishing:" + getActivity().isFinishing() + " activity:" + getActivity(), null);
        a0 a0Var = (a0) n0.c(a0.class);
        AppCompatActivity activity = getActivity();
        String string2 = getResources().getString(R.string.f7d);
        Resources resources = getResources();
        Object[] objArr = new Object[1];
        if (iVar == null || (um2Var = iVar.f329481b) == null || (string = um2Var.getString(4)) == null) {
            string = "";
        }
        objArr[0] = string;
        a0Var.g2(activity, 10013, 4, strConcat, string2, resources.getString(R.string.f7b, objArr), str, true, new l(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D3(long r16) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xo2.m.D3(long):boolean");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.FinderTeenModeTempAuthMgr", "requestCode " + i16 + ", resultCode " + i17, null);
        if (i16 != 10013 || i17 != 0 || getActivity().isFinishing() || getActivity().isDestroyed()) {
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        o1 o1Var = (o1) d05.z.f207384a.a(activity).e(o1.class);
        if (o1Var != null) {
            o1Var.f127244g = true;
        }
        getActivity().finish();
        getActivity().overridePendingTransition(0, R.anim.f34736ed);
    }
}
