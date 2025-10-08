package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import pp2.qa;

/* loaded from: classes.dex */
public final class c1 extends dc2.c {

    /* renamed from: h */
    public final String f22124h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22124h = k() ? "anchorlive.more.morefunction.connectmic" : "startlive.more.morefunction.connectmic";
    }

    @Override // dc2.e
    public String g() {
        return this.f22124h;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0120  */
    @Override // dc2.c, dc2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.c1.l():boolean");
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        boolean zE4 = ((zd2.v0) this.f209953a.c(zd2.v0.class)).E4();
        boolean z16 = !zE4 && ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 64);
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "canShowLinkMic:$, linkMicEnable:" + z16 + ", isSecondDevice:" + (k4Var.A1() && !k4Var.B1()), null);
        View viewFindViewById = view.findViewById(R.id.hx7);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorLinkMicOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorLinkMicOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.ntj, z16);
        if (((zd2.x0) p8Var.c(zd2.x0.class)).S3()) {
            loadingSwitchBtnG.setCheck(true);
            loadingSwitchBtnG.setEnabled(false);
            if (!ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 64)) {
                ((zd2.v0) p8Var.c(zd2.v0.class)).n5(64 | ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p);
            }
            ((zd2.v0) p8Var.c(zd2.v0.class)).n5(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p & (-16385));
        } else {
            kotlinx.coroutines.x0 x0VarH = h();
            if (x0VarH != null) {
                loadingSwitchBtnG.g(x0VarH, new z0(zE4, p8Var), new b1(this, view, loadingSwitchBtnG, zE4, p8Var, null));
            }
        }
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.H, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.w4((qa) mVarC2, yc2.r1.G, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        }
        String string = ((TextView) view.findViewById(R.id.i31)).getText().toString();
        View viewFindViewById2 = view.findViewById(R.id.hx7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        s(string, viewFindViewById2, loadingSwitchBtnG);
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.i30);
    }
}
