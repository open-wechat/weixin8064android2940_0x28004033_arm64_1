package vi2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.plugin.finder.ui.FinderSelfUI;
import com.tencent.mm.ui.component.UIComponent;
import dz0.pa;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import tw4.u7;
import wq4.ic2;

/* loaded from: classes2.dex */
public final class p4 extends UIComponent implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public ic2 f382352d;

    /* renamed from: e */
    public boolean f382353e;

    /* renamed from: f */
    public boolean f382354f;

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.r3 f382355g;

    /* renamed from: h */
    public di5.a f382356h;

    /* renamed from: i */
    public final List f382357i;

    /* renamed from: m */
    public final Vector f382358m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382357i = ph5.c0.i(FinderTopicFeedUI.class, FinderSelfUI.class, FinderProfileUI.class);
        this.f382358m = new Vector();
    }

    public final void B3(int i16, int i17, String str, ic2 ic2Var) {
        boolean z16;
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "errType:" + i16 + " , errCode:" + i17, null);
        boolean z17 = false;
        this.f382353e = false;
        if (i16 == 0 && i17 == 0) {
            this.f382352d = ic2Var;
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f382355g;
            if (r3Var2 != null && r3Var2.isShowing()) {
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "loadingDialog is showing", null);
                di5.a aVar = this.f382356h;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            z16 = false;
        } else {
            u7.makeText(getActivity(), R.string.cnc, 0).show();
            z16 = true;
        }
        this.f382354f = z16;
        com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f382355g;
        if (r3Var3 != null && r3Var3.isShowing()) {
            z17 = true;
        }
        if (z17 && (r3Var = this.f382355g) != null) {
            r3Var.dismiss();
        }
        Iterator it = this.f382358m.iterator();
        while (it.hasNext()) {
            ((di5.q) it.next()).invoke(Integer.valueOf(i16), Integer.valueOf(i17), this.f382354f ? null : this.f382352d);
        }
    }

    public final void C3() {
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "prepareResp null,isNetSceneFailed:" + this.f382354f + " , isNetScenePending:" + this.f382353e, null);
        if (this.f382354f) {
            u7.makeText(getActivity(), R.string.cnc, 0).show();
        } else if (this.f382353e) {
            this.f382355g = com.tencent.mm.ui.widget.dialog.r3.g(getActivity(), getString(R.string.zq), true, 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D3(di5.a r17, di5.a r18) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi2.p4.D3(di5.a, di5.a):boolean");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        rg0.j1.d().a(7289, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f382358m.clear();
        rg0.j1.d().s(7289, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f382352d == null) {
            this.f382353e = true;
            if (this.f382357i.contains(getActivity().getClass())) {
                return;
            }
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pa.v3((pa) mVarC, 8, null, 2, null);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.network.v0 reqResp = n1Var != null ? n1Var.getReqResp() : null;
        com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
        Object obj = oVar != null ? oVar.f66621b.f66604a : null;
        B3(i16, i17, str, obj instanceof ic2 ? (ic2) obj : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f382357i = ph5.c0.i(FinderTopicFeedUI.class, FinderSelfUI.class, FinderProfileUI.class);
        this.f382358m = new Vector();
    }
}
