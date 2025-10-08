package rg2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.GestureDetector;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nt0.kc;
import wq4.ac2;
import wq4.al2;
import wq4.i52;
import wq4.w21;

/* loaded from: classes9.dex */
public final class v extends UIComponent implements com.tencent.mm.modelbase.u0 {

    /* renamed from: i, reason: collision with root package name */
    public static w21 f345832i;

    /* renamed from: d, reason: collision with root package name */
    public pg2.z f345833d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f345834e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f345835f;

    /* renamed from: g, reason: collision with root package name */
    public int f345836g;

    /* renamed from: h, reason: collision with root package name */
    public long f345837h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f345834e = kotlinx.coroutines.y0.b();
    }

    public final void B3(ac2 ac2Var, boolean z16) {
        StringBuilder sb6 = new StringBuilder("checkShowMode flags: ");
        sb6.append(ac2Var != null ? Integer.valueOf(ac2Var.getInteger(11)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", sb6.toString(), null);
        if (ah0.v.y(ac2Var != null ? ac2Var.getInteger(11) : 0, 1)) {
            View viewFindViewById = findViewById(R.id.b1h);
            viewFindViewById.setContentDescription(getContext().getString(R.string.f45789ck));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "showSearchEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "showSearchEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WeImageView weImageView = (WeImageView) findViewById(R.id.b1i);
            if (weImageView != null) {
                if (weImageView.getVisibility() == 8) {
                    E3("main_page_search", true);
                }
                weImageView.setVisibility(0);
                weImageView.setOnClickListener(new u(this));
                weImageView.setContentDescription(weImageView.getContext().getString(R.string.jzr));
                mh4.a1 a1Var = (mh4.a1) bv4.n0.c(mh4.a1.class);
                if (a1Var != null) {
                    Context context = weImageView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ((sb0.n2) a1Var).da(125, context);
                }
            }
        } else {
            View viewFindViewById2 = findViewById(R.id.b1i);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "checkShowMode", "(Lcom/tencent/mm/protocal/protobuf/FinderNavLiveStreamResponse;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "checkShowMode", "(Lcom/tencent/mm/protocal/protobuf/FinderNavLiveStreamResponse;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (z16) {
                Activity context2 = getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((v) zVar.a((AppCompatActivity) context2).a(v.class)).F3(f345832i);
            } else {
                Activity context3 = getContext();
                kotlin.jvm.internal.o.g(context3, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                v vVar = (v) zVar2.a((AppCompatActivity) context3).a(v.class);
                AppCompatActivity activity = vVar.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                al2 al2VarJ3 = ((jz) zVar2.a(activity).a(jz.class)).J3();
                qh2.s sVar = qh2.s.f337091a;
                com.tencent.mm.sdk.platformtools.m2.j("FinderNearbyLiveLoadingReporter", "tickTabCgiStart", null);
                qh2.s.f337099i = kc.c();
                vVar.f345833d = new pg2.z(al2VarJ3, 9, null, null, null, null, 60, null);
                rg0.j1.d().a(4210, vVar);
                rg0.j1.d().g(vVar.f345833d);
            }
        }
        if (ah0.v.y(ac2Var != null ? ac2Var.getInteger(11) : 0, 2)) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", "checkPreloadPersonalCenterPage", null);
            this.f345836g = hashCode();
            kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new n(this, null), 3, null);
        }
    }

    public final void C3(int i16, Context ctx, i52 i52Var) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        d05.z zVar = d05.z.f207384a;
        if (!(ctx instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String string = ((jz) zVar.a((AppCompatActivity) ctx).a(jz.class)).J3().getString(1);
        if (string == null) {
            string = "";
        }
        hg2.a.f261462h = 2;
        bc.n nVar = (bc.n) bv4.n0.c(bc.n.class);
        Intent intent = new Intent();
        intent.putExtra("key_request_scene", 9);
        if (i52Var != null) {
            intent.putExtra("nearby_live_target_square_page_params_key", i52Var.toByteArray());
            mh2.d dVar = mh2.d.f304978a;
            Intent intent2 = getIntent();
            if (intent2 == null) {
                intent2 = new Intent();
            }
            int integer = i52Var.getInteger(0);
            String string2 = i52Var.getString(1);
            if (string2 == null) {
                string2 = "";
            }
            dVar.l(intent2, integer, i16, string2);
        }
        intent.putExtra("key_context_id", string);
        intent.putExtra("enter_from_type", 1);
        ((v00.s) nVar).da(ctx, intent);
        Activity activity = ctx instanceof Activity ? (Activity) ctx : null;
        if (activity != null) {
            d05.z zVar2 = d05.z.f207384a;
            boolean z16 = activity instanceof AppCompatActivity;
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            al2 al2VarJ3 = ((jz) zVar2.a(appCompatActivity).a(jz.class)).J3();
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar2.a(appCompatActivity).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((qh2.w) c1VarA).D3(al2VarJ3.getString(1), "main_page_recmd_more", "");
        }
        E3("main_page_more_button", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3(wq4.i52 r22) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.v.D3(wq4.i52):void");
    }

    public final void E3(String eid, boolean z16) {
        kotlin.jvm.internal.o.g(eid, "eid");
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity2).a(jz.class)).J3();
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            qh2.w wVar = (qh2.w) c1VarA;
            com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", "optionIconReport: " + z16, null);
            if (z16) {
                wVar.C3("", al2VarJ3.getString(1), eid, "");
            } else {
                wVar.D3(al2VarJ3.getString(1), eid, "");
            }
        }
    }

    public final void F3(w21 w21Var) {
        LinkedList list = w21Var != null ? w21Var.getList(9) : null;
        int integer = list == null || list.isEmpty() ? 18 : w21Var != null ? w21Var.getInteger(4) : 0;
        if (w21Var != null) {
            w21Var.getList(9);
        }
        View viewFindViewById = findViewById(R.id.b1h);
        viewFindViewById.setContentDescription(getContext().getString(R.string.f45789ck));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "renderTagView", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "renderTagView", "(ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new t(this, integer));
        E3("main_page_more_button", true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "renderTagView$startShow$renderDefault", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon", "renderTagView$startShow$renderDefault", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(4210, this);
        pg2.z zVar = this.f345833d;
        if (zVar != null) {
            if (!(!zVar.isCanceled())) {
                zVar = null;
            }
            if (zVar != null) {
                rg0.j1.d().d(zVar);
            }
        }
        kotlinx.coroutines.y0.e(this.f345834e, null, 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        mh4.a1 a1Var;
        findViewById(R.id.b1h);
        WeImageView weImageView = (WeImageView) findViewById(R.id.b1i);
        if (weImageView == null || weImageView.getVisibility() != 0 || (a1Var = (mh4.a1) bv4.n0.c(mh4.a1.class)) == null) {
            return;
        }
        ((sb0.n2) a1Var).da(125, getContext());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        rg0.j1.d().s(4210, this);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelbase.o oVar = ((pg2.z) scene).f327093h;
            kotlin.jvm.internal.o.d(oVar);
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveTabsResponse");
            f345832i = (w21) fVar;
            ah0.v.V(new q(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        WeImageView weImageView = (WeImageView) contentView.findViewById(R.id.ico);
        this.f345835f = weImageView;
        if (weImageView != null) {
            weImageView.setContentDescription(contentView.getContext().getString(R.string.f9w));
        }
        WeImageView weImageView2 = this.f345835f;
        if (weImageView2 != null) {
            weImageView2.setOnClickListener(new r(this));
        }
        View viewFindViewById = contentView.findViewById(R.id.fnn);
        GestureDetector gestureDetector = new GestureDetector(getContext(), new p(this));
        gestureDetector.setIsLongpressEnabled(false);
        viewFindViewById.setOnTouchListener(new o(gestureDetector));
        ah0.v.x(k9.K, getActivity(), new s(this));
    }
}
