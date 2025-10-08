package cc2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import pp2.xa;
import wq4.fz1;

/* loaded from: classes.dex */
public final class h3 extends dc2.c {

    /* renamed from: h */
    public final String f22289h;

    /* renamed from: i */
    public xa f22290i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22289h = k() ? "anchorlive.more.morefunction.recommend" : "startlive.more.recommend";
    }

    @Override // dc2.e
    public String g() {
        return this.f22289h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws JSONException, Resources.NotFoundException {
        Object objM311constructorimpl;
        fz1 fz1Var;
        String str;
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        View viewFindViewById;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        if (!k()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "1");
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 32L, jSONObject.toString(), null, 4, null);
        }
        View viewFindViewById2 = view.findViewById(R.id.qod);
        viewFindViewById2.setOnClickListener(new w2(bottomSheet));
        viewFindViewById2.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.jp2));
        if (k() && (viewFindViewById = view.findViewById(R.id.qoe)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        byte[] bArrH = com.tencent.mm.sdk.platformtools.x8.h(rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_RECOMMEND_CONFIG_STRING_SYNC, ""));
        try {
            Result.Companion companion = Result.INSTANCE;
            fz1 fz1Var2 = new fz1();
            fz1Var2.parseFrom(bArrH);
            objM311constructorimpl = Result.m311constructorimpl(fz1Var2);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.n("AnchorRecommendOption", thM314exceptionOrNullimpl, "addItem: parse pb error", new Object[0]);
            objM311constructorimpl = null;
        }
        fz1 fz1Var3 = (fz1) objM311constructorimpl;
        if (fz1Var3 != null) {
            fz1Var = new fz1();
            fz1Var.set(0, Integer.valueOf(fz1Var3.getInteger(0)));
            fz1Var.set(1, Boolean.valueOf(fz1Var3.getBoolean(1)));
            fz1Var.getList(2).addAll(fz1Var3.getList(2));
            fz1Var.getList(4).addAll(fz1Var3.getList(4));
            fz1Var.set(5, Integer.valueOf(fz1Var3.getInteger(5)));
        } else {
            fz1Var = new fz1();
        }
        fz1 fz1Var4 = fz1Var;
        if (fz1Var3 != null) {
            boolean z16 = fz1Var3.getInteger(0) == 0;
            LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.qqe, z16);
            loadingSwitchBtnG.setEnabled(!k());
            String string = ((TextView) view.findViewById(R.id.qr2)).getText().toString();
            View viewFindViewById3 = view.findViewById(R.id.qlh);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            s(string, viewFindViewById3, loadingSwitchBtnG);
            u(view, fz1Var4, fz1Var3);
            boolean z17 = z16;
            str = "findViewById(...)";
            loadingSwitchBtnG.setSwitchListener(new x2(this, z17, view, fz1Var4, fz1Var3));
            if (!k()) {
                view.findViewById(R.id.qoe).setOnClickListener(new b3(fz1Var3, loadingSwitchBtnG, this, p8Var, bottomSheet));
            }
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) fz1Var3.getCustom(3);
            f0Var = oh5.f0.f319900a;
            if (finderJumpInfo != null) {
                t(view, fz1Var3);
                if (!k()) {
                    View viewFindViewById4 = view.findViewById(R.id.qo5);
                    if (viewFindViewById4 != null) {
                        viewFindViewById4.setOnClickListener(new c3(fz1Var3, this, view, fz1Var4, fz1Var3));
                    }
                    View viewFindViewById5 = view.findViewById(R.id.qo_);
                    if (viewFindViewById5 != null) {
                        viewFindViewById5.setOnClickListener(new d3(fz1Var3, this, view, fz1Var4, fz1Var3));
                    }
                    View viewFindViewById6 = view.findViewById(R.id.qo7);
                    if (viewFindViewById6 != null) {
                        viewFindViewById6.setOnClickListener(new g3(fz1Var3, finderJumpInfo, p8Var, this, view, fz1Var4));
                    }
                }
                f0Var2 = f0Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("AnchorRecommendOption", "lite app jump info is null", null);
                View viewFindViewById7 = view.findViewById(R.id.qob);
                if (viewFindViewById7 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById7, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById7.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById8 = view.findViewById(R.id.qo0);
                if (viewFindViewById8 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById8, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById8.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        } else {
            str = "findViewById(...)";
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AnchorRecommendOption", "config pb is null", null);
            View viewFindViewById9 = view.findViewById(R.id.qob);
            if (viewFindViewById9 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById9, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById9.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById10 = view.findViewById(R.id.qo0);
            if (viewFindViewById10 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById10, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById10.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            LoadingSwitchBtn loadingSwitchBtnG2 = p8Var.g(view, R.id.qqe, true);
            String string2 = ((TextView) view.findViewById(R.id.qr2)).getText().toString();
            View viewFindViewById11 = view.findViewById(R.id.qlh);
            kotlin.jvm.internal.o.f(viewFindViewById11, str);
            s(string2, viewFindViewById11, loadingSwitchBtnG2);
        }
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.qoc);
    }

    public final void t(View view, fz1 fz1Var) throws Resources.NotFoundException {
        View view2;
        int i16;
        String string;
        int i17;
        int i18;
        View viewFindViewById = view.findViewById(R.id.qob);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = view.findViewById(R.id.qo0);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = view.findViewById(R.id.qo4);
        View viewFindViewById4 = view.findViewById(R.id.qo9);
        if (k()) {
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(Float.valueOf(0.3f));
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (viewFindViewById4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(Float.valueOf(0.3f));
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById4.setAlpha(((Float) arrayList4.get(0)).floatValue());
                viewFindViewById4 = viewFindViewById4;
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        } else {
            if (viewFindViewById3 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById3.setAlpha(((Float) arrayList5.get(0)).floatValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (viewFindViewById4 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById4.setAlpha(((Float) arrayList6.get(0)).floatValue());
                viewFindViewById4 = viewFindViewById4;
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        if (!fz1Var.getBoolean(1)) {
            if (viewFindViewById3 == null) {
                i17 = 4;
            } else {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                i17 = 4;
                ie0.a.d(viewFindViewById3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById4 == null) {
                i18 = R.id.qo7;
            } else {
                ArrayList arrayList8 = new ArrayList();
                ThreadLocal threadLocal8 = je0.c.f279565a;
                arrayList8.add(Integer.valueOf(i17));
                Collections.reverse(arrayList8);
                Object[] array = arrayList8.toArray();
                i18 = R.id.qo7;
                View view3 = viewFindViewById4;
                ie0.a.d(viewFindViewById4, array, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById5 = view.findViewById(i18);
            if (viewFindViewById5 == null) {
                return;
            }
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById5, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = viewFindViewById4;
        if (viewFindViewById3 == null) {
            view2 = view4;
        } else {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList10.add(4);
            Collections.reverse(arrayList10);
            ie0.a.d(viewFindViewById3, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2 = view4;
        }
        if (view2 == null) {
            i16 = 4;
        } else {
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal11 = je0.c.f279565a;
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(view2, arrayList11.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList11.get(0)).intValue());
            View view5 = view2;
            i16 = 4;
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById6 = view.findViewById(R.id.qo7);
        if (viewFindViewById6 != null) {
            ArrayList arrayList12 = new ArrayList();
            ThreadLocal threadLocal12 = je0.c.f279565a;
            arrayList12.add(0);
            Collections.reverse(arrayList12);
            ie0.a.d(viewFindViewById6, arrayList12.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption", "refreshCityRangeUI", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = (TextView) view.findViewById(R.id.qo1);
        if (textView != null) {
            kotlin.jvm.internal.o.f(fz1Var.getList(i16), "getTranslate_recommend_city_list(...)");
            if (!r4.isEmpty()) {
                Context context = view.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                LinkedList list = fz1Var.getList(i16);
                kotlin.jvm.internal.o.f(list, "getTranslate_recommend_city_list(...)");
                int integer = fz1Var.getInteger(5);
                if (list.isEmpty()) {
                    string = context.getResources().getString(R.string.lv0);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else {
                    String strE0 = ph5.n0.e0(list, "\u3001", null, null, 0, null, null, 62, null);
                    if (integer <= 0) {
                        integer = list.size();
                    }
                    string = context.getResources().getString(R.string.luz, strE0, Integer.valueOf(integer));
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
            } else {
                string = view.getContext().getResources().getString(R.string.lv0);
            }
            textView.setText(string);
            Resources resources = view.getContext().getResources();
            LinkedList list2 = fz1Var.getList(4);
            kotlin.jvm.internal.o.f(list2, "getTranslate_recommend_city_list(...)");
            textView.setTextColor(resources.getColor((!(list2.isEmpty() ^ true) || k()) ? R.color.FG_2 : R.color.m));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.qo2);
        if (textView2 != null) {
            textView2.setTextColor(view.getContext().getResources().getColor(!k() ? R.color.Link_100 : R.color.FG_0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(android.view.View r11, wq4.fz1 r12, wq4.fz1 r13) {
        /*
            r10 = this;
            boolean r12 = r10.k()
            r0 = 0
            r1 = 2131316979(0x7f0950f3, float:1.8252455E38)
            if (r12 == 0) goto L56
            android.view.View r11 = r11.findViewById(r1)
            if (r11 != 0) goto L11
            goto L55
        L11:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.ThreadLocal r13 = je0.c.f279565a
            r13 = 8
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r12.add(r13)
            java.util.Collections.reverse(r12)
            java.lang.Object[] r3 = r12.toArray()
            java.lang.String r4 = "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption"
            java.lang.String r5 = "refreshDoneBtn"
            java.lang.String r6 = "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            r2 = r11
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r12 = r12.get(r0)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11.setVisibility(r12)
            java.lang.String r3 = "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption"
            java.lang.String r4 = "refreshDoneBtn"
            java.lang.String r5 = "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;Lcom/tencent/mm/protocal/protobuf/FinderLiveRecommendConfig;)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r2 = r11
            ie0.a.f(r2, r3, r4, r5, r6, r7, r8)
        L55:
            return
        L56:
            android.view.View r11 = r11.findViewById(r1)
            if (r11 != 0) goto L5d
            goto L82
        L5d:
            r12 = 1
            boolean r1 = r13.getBoolean(r12)
            if (r1 == 0) goto L7e
            r1 = 3
            com.tencent.mm.protobuf.f r1 = r13.getCustom(r1)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r1 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r1
            if (r1 == 0) goto L7e
            r1 = 2
            java.util.LinkedList r13 = r13.getList(r1)
            java.lang.String r1 = "getRecommend_city_list(...)"
            kotlin.jvm.internal.o.f(r13, r1)
            boolean r13 = r13.isEmpty()
            r13 = r13 ^ r12
            if (r13 == 0) goto L7f
        L7e:
            r0 = r12
        L7f:
            r11.setEnabled(r0)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.h3.u(android.view.View, wq4.fz1, wq4.fz1):void");
    }
}
