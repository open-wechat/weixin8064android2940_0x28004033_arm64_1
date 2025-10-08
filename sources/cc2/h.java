package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class h extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public final String f22284h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22284h = k() ? "anchorlive.more.morefunction.hidenick" : "startlive.more.morefunction.hidenick";
    }

    @Override // dc2.e
    public String g() {
        return this.f22284h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        b32.s1 s1VarC;
        p8 p8Var = this.f209953a;
        if (((zd2.x0) p8Var.c(zd2.x0.class)).S3()) {
            return false;
        }
        if (k()) {
            return ((zd2.v0) p8Var.c(zd2.v0.class)).f444244x;
        }
        l8 l8Var = p8Var.f22527g;
        return ah0.v.y((int) ((l8Var == null || (s1VarC = l8Var.c()) == null) ? 0L : s1VarC.field_liveSwitchFlag), 4096);
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        boolean z16 = !ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 8192);
        boolean zL = l();
        int i16 = R.id.hvi;
        if (!zL) {
            if (!k()) {
                i16 = R.id.qlg;
            }
            View viewFindViewById = view.findViewById(i16);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorAnonymousOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorAnonymousOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = view.findViewById(k() ? R.id.hvi : R.id.qlg);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorAnonymousOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/AnchorAnonymousOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, k() ? R.id.ntd : R.id.qqd, z16);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new e(this, p8Var), new f(this, view, loadingSwitchBtnG, p8Var, null));
        }
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.f434446p0, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.w4((qa) mVarC2, yc2.r1.Z, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        }
        if (k()) {
            Integer num2 = 1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            if (num2 != null) {
                num2.intValue();
                jSONObject.put("type", num2.intValue());
            }
            jSONObject.put("sub_element", 5);
            jSONObject.put("sub_type", 1);
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa.L6((qa) mVarC3, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            Integer num3 = 1;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 6);
            if (num3 != null) {
                num3.intValue();
                jSONObject2.put("type", num3.intValue());
            }
            jSONObject2.put("sub_element", 5);
            jSONObject2.put("sub_type", 1);
            bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf((qa) mVarC4, 37L, jSONObject2.toString(), null, 4, null);
        }
        String string = ((TextView) view.findViewById(k() ? R.id.okv : R.id.qqx)).getText().toString();
        if (!k()) {
            i16 = R.id.qlg;
        }
        View viewFindViewById3 = view.findViewById(i16);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        s(string, viewFindViewById3, loadingSwitchBtnG);
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(k() ? R.id.f39805vq : R.id.gdk);
    }
}
