package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class h9 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22297h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22298i;

    /* renamed from: j, reason: collision with root package name */
    public final List f22299j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22297h = helper.E;
        this.f22298i = "audience.more.morefunction";
        this.f22299j = ph5.c0.k(new o9(helper, i16), new e9(helper, i16), new y8(helper, i16), new t8(helper, i16), new m9(helper, i16));
    }

    @Override // dc2.e
    public List f() {
        return this.f22299j;
    }

    @Override // dc2.e
    public String g() {
        return this.f22298i;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VISITOR_HAS_SHOW_MORE_SETTING_BOOLEAN_SYNC;
        boolean zO = r2VarD.o(y2Var, false);
        StringBuilder sb6 = new StringBuilder("canShowVisitorMoreSettingRedDot:");
        sb6.append(!zO);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "hasClickVisitorMoreSettingRedDot", null);
        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
        int i16 = this.f22297h;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dxw);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        q(menu, i16, string, R.raw.icons_outlined_more2, p8Var.f22521d.getResources().getColor(R.color.FG_0));
        c7.f22139a.c(4, 1, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22297h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        z(false, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    public final void z(boolean z16, Integer num) {
        y8 next;
        com.tencent.mm.plugin.finder.view.w2 w2Var;
        com.tencent.mm.plugin.finder.view.w2 w2Var2;
        View view;
        com.tencent.mm.plugin.finder.view.w2 w2Var3;
        com.tencent.mm.plugin.finder.view.w2 w2Var4;
        com.tencent.mm.plugin.finder.view.w2 w2Var5;
        c7 c7Var = c7.f22139a;
        c7Var.c(4, 2, null);
        p8 p8Var = this.f209953a;
        e8 e8Var = p8Var.f22525f;
        if (e8Var != null) {
            e8Var.f22207h = new com.tencent.mm.plugin.finder.view.w2(p8Var.f22521d);
        }
        e8 e8Var2 = p8Var.f22525f;
        if (e8Var2 != null && (w2Var5 = e8Var2.f22207h) != null) {
            w2Var5.f(R.layout.b17);
            View view2 = w2Var5.f125216f;
            View viewFindViewById = view2.findViewById(R.id.jrn);
            viewFindViewById.setContentDescription(viewFindViewById.getContext().getString(R.string.dkw));
            viewFindViewById.setOnClickListener(new f9(w2Var5, p8Var));
            TextView textView = (TextView) view2.findViewById(R.id.odf);
            if (textView != null) {
                sj.a(textView);
            }
            w2Var5.c(true);
            w2Var5.b();
        }
        List<dc2.e> list = this.f22299j;
        if (e8Var2 != null && (w2Var4 = e8Var2.f22207h) != null) {
            for (dc2.e eVar : list) {
                dc2.c cVar = eVar instanceof dc2.c ? (dc2.c) eVar : null;
                if (cVar != null) {
                    cVar.o(w2Var4, num);
                }
            }
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((dc2.e) next) instanceof y8) {
                    break;
                }
            } else {
                next = 0;
                break;
            }
        }
        y8 y8Var = next instanceof y8 ? next : null;
        if (y8Var != null) {
            y8Var.f22803i = z16;
        }
        if (e8Var2 != null && (w2Var3 = e8Var2.f22207h) != null) {
            w2Var3.f125225r = new g9(this);
        }
        if (e8Var2 != null && (w2Var2 = e8Var2.f22207h) != null && (view = w2Var2.f125216f) != null) {
            View viewFindViewById2 = view.findViewById(R.id.cq5);
            View viewFindViewById3 = view.findViewById(R.id.cq6);
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) view.findViewById(R.id.ntg);
            if (((zd2.b2) p8Var.c(zd2.b2.class)).G3()) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                mMSwitchBtn.setCheck(((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) p8Var.c(zd2.b2.class)).f443595q).getValue()).booleanValue());
                c7.d(c7Var, 4, 0, 4, 1, null, 16, null);
                mMSwitchBtn.setSwitchListener(new x5(p8Var));
            } else {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/DanmakuCustomerSwitchKt", "addDanmakuCustomerSwitchOption", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (e8Var2 == null || (w2Var = e8Var2.f22207h) == null) {
            return;
        }
        w2Var.i();
    }
}
