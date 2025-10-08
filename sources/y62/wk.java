package y62;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class wk extends d72.b implements View.OnClickListener, d72.e {

    /* renamed from: m */
    public final String f432076m;

    /* renamed from: n */
    public View f432077n;

    /* renamed from: o */
    public j72.q f432078o;

    /* renamed from: p */
    public j72.a f432079p;

    /* renamed from: q */
    public j72.f f432080q;

    /* renamed from: r */
    public View f432081r;

    /* renamed from: s */
    public FrameLayout f432082s;

    /* renamed from: t */
    public MMPAGView f432083t;

    /* renamed from: u */
    public ImageView f432084u;

    /* renamed from: v */
    public ws1 f432085v;

    /* renamed from: w */
    public boolean f432086w;

    /* renamed from: x */
    public di5.l f432087x;

    /* renamed from: y */
    public ok f432088y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432076m = "Finder.LiveMileStoneLotteryResultController";
        this.f432088y = ok.f431423e;
    }

    public final void N3() {
        MMPAGView mMPAGView;
        View view = this.f432077n;
        boolean z16 = false;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController", "hideLotteryResule", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController", "hideLotteryResule", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f432085v = null;
        O3(ok.f431423e);
        MMPAGView mMPAGView2 = this.f432083t;
        if (mMPAGView2 != null && mMPAGView2.f()) {
            z16 = true;
        }
        if (!z16 || (mMPAGView = this.f432083t) == null) {
            return;
        }
        mMPAGView.n();
    }

    public final void O3(ok value) {
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j(this.f432076m, "set source:" + value, null);
        this.f432088y = value;
    }

    /* JADX WARN: Removed duplicated region for block: B:499:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:759:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:764:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:767:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:844:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:964:0x0a5d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(y62.ok r36, wq4.ws1 r37, boolean r38, boolean r39, di5.l r40, kotlin.coroutines.Continuation r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.wk.P3(y62.ok, wq4.ws1, boolean, boolean, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:342:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q3(android.view.View r30) {
        /*
            Method dump skipped, instructions count: 1142
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.wk.Q3(android.view.View):void");
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        q01.b bVar;
        byte[] byteArrayExtra;
        j72.q qVar = this.f432078o;
        if (qVar != null && i16 == qVar.f278308g && i17 == -1) {
            if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("launch_from_select_addr")) == null) {
                bVar = null;
            } else {
                bVar = new q01.b();
                bVar.parseFrom(byteArrayExtra);
            }
            if (bVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e(qVar.f278307f, "request addr but result is empty!", null);
                return;
            }
            Context context = qVar.f278305d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.g(context.getResources().getString(R.string.dpc));
            r1Var.n(context.getResources().getString(R.string.dpb));
            r1Var.j(context.getResources().getString(R.string.dpa));
            r1Var.i(new qe2.b3(r1Var));
            r1Var.l(new j72.m(qVar, bVar));
            r1Var.o();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z16 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.fb6) && (numValueOf == null || numValueOf.intValue() != R.id.bys)) {
            z16 = false;
        }
        if (z16) {
            ld2.u.p(this, null, null, new pk(this, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f432076m, "onLiveActivate", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f432077n = null;
        this.f432078o = null;
        this.f432079p = null;
        this.f432080q = null;
        this.f432083t = null;
        this.f432085v = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f432076m, "set Back:false", null);
        this.f432087x = null;
        O3(ok.f431423e);
        this.f432084u = null;
    }

    @Override // d72.e
    public void resume() {
        j72.q qVar;
        StringBuilder sb6 = new StringBuilder("onResume cacheMilestoneLotteryInfo:");
        Object obj = this.f432085v;
        if (obj == null) {
            obj = "";
        }
        sb6.append(ah0.b0.g(obj));
        com.tencent.mm.sdk.platformtools.m2.j(this.f432076m, sb6.toString(), null);
        ws1 ws1Var = this.f432085v;
        if (ws1Var == null || (qVar = this.f432078o) == null) {
            return;
        }
        ld2.u.d(qVar.f278306e, null, null, new j72.n(ws1Var, qVar, null), 3, null);
    }
}
