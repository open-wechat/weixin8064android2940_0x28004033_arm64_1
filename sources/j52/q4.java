package j52;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import gf5.xk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import qb2.nc;
import x52.nl;

/* loaded from: classes.dex */
public final class q4 extends UIComponent {

    /* renamed from: d */
    public MMSwitchBtn f277190d;

    /* renamed from: e */
    public final String f277191e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277191e = "266";
    }

    public static final void B3(q4 q4Var, int i16, di5.l lVar) {
        q4Var.getClass();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        LinkedList linkedList = new LinkedList();
        i4 i4Var = new i4(i16, lVar);
        k32.h hVar = k32.h.f286011e;
        hVar.getClass();
        xk xkVar = new xk();
        xkVar.f246156d = i16;
        boolean[] zArr = xkVar.f246158f;
        zArr[1] = true;
        xkVar.f246157e = linkedList;
        zArr[2] = true;
        com.tencent.mm.sdk.platformtools.m2.j(k32.h.f286012f, "modifyPlayHistorySet op_type:" + xkVar.f246156d, null);
        k32.u0.r(hVar, xkVar, i4Var, false, false, null, null, 60, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.V).getValue()).p()).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRecentWatchSettingUIC", "Recent watch experiment is close", null);
            View viewFindViewById = contentView.findViewById(R.id.tqw);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveRecentWatchSettingUIC", "onViewCreated", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveRecentWatchSettingUIC", "onViewCreated", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        boolean z16 = nc.A;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRecentWatchSettingUIC", "recentWatchEnable from backend: " + z16, null);
        lf0.g gVar = new lf0.g();
        gVar.h("switch_status", String.valueOf(z16 ? 1 : 0));
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        String str = this.f277191e;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        z3Var.a(str, "", fx1.b.c(), "person_page_more_recent_switch", string);
        View viewFindViewById2 = contentView.findViewById(R.id.tqz);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById2;
        this.f277190d = mMSwitchBtn;
        mMSwitchBtn.setCheck(rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_LIVE_RECENT_WATCH_SETTING_BOOLEAN_SYNC, z16));
        MMSwitchBtn mMSwitchBtn2 = this.f277190d;
        if (mMSwitchBtn2 != null) {
            mMSwitchBtn2.setSwitchListener(new l4(this));
        } else {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f277191e = "266";
    }
}
