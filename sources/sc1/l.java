package sc1;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import ph5.n0;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f354702d;

    /* renamed from: e, reason: collision with root package name */
    public Object f354703e;

    /* renamed from: f, reason: collision with root package name */
    public Object f354704f;

    /* renamed from: g, reason: collision with root package name */
    public Object f354705g;

    /* renamed from: h, reason: collision with root package name */
    public Object f354706h;

    /* renamed from: i, reason: collision with root package name */
    public Object f354707i;

    /* renamed from: m, reason: collision with root package name */
    public int f354708m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r3 f354709n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f354710o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ rc1.a f354711p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ h0 f354712q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ w f354713r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354714s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ LoadMoreRecyclerView f354715t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r3 r3Var, ViewGroup viewGroup, rc1.a aVar, h0 h0Var, w wVar, AppBrandPrivacyManagePage appBrandPrivacyManagePage, LoadMoreRecyclerView loadMoreRecyclerView, Continuation continuation) {
        super(2, continuation);
        this.f354709n = r3Var;
        this.f354710o = viewGroup;
        this.f354711p = aVar;
        this.f354712q = h0Var;
        this.f354713r = wVar;
        this.f354714s = appBrandPrivacyManagePage;
        this.f354715t = loadMoreRecyclerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f354709n, this.f354710o, this.f354711p, this.f354712q, this.f354713r, this.f354714s, this.f354715t, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ViewGroup viewGroup;
        rc1.a aVar;
        h0 h0Var;
        w wVar;
        AppBrandPrivacyManagePage appBrandPrivacyManagePage;
        Object objA;
        LoadMoreRecyclerView loadMoreRecyclerView;
        y yVar;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f354708m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e0 e0Var = e0.f354676a;
            viewGroup = this.f354710o;
            this.f354702d = viewGroup;
            aVar = this.f354711p;
            this.f354703e = aVar;
            h0Var = this.f354712q;
            this.f354704f = h0Var;
            wVar = this.f354713r;
            this.f354705g = wVar;
            appBrandPrivacyManagePage = this.f354714s;
            this.f354706h = appBrandPrivacyManagePage;
            LoadMoreRecyclerView loadMoreRecyclerView2 = this.f354715t;
            this.f354707i = loadMoreRecyclerView2;
            this.f354708m = 1;
            objA = e0Var.a(Integer.MAX_VALUE, this);
            if (objA == aVar2) {
                return aVar2;
            }
            loadMoreRecyclerView = loadMoreRecyclerView2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            loadMoreRecyclerView = (LoadMoreRecyclerView) this.f354707i;
            AppBrandPrivacyManagePage appBrandPrivacyManagePage2 = (AppBrandPrivacyManagePage) this.f354706h;
            wVar = (w) this.f354705g;
            h0Var = (h0) this.f354704f;
            aVar = (rc1.a) this.f354703e;
            viewGroup = (ViewGroup) this.f354702d;
            ResultKt.throwOnFailure(obj);
            appBrandPrivacyManagePage = appBrandPrivacyManagePage2;
            objA = obj;
        }
        f0 f0Var = (f0) objA;
        d dVar = AppBrandPrivacyManagePage.f84712e;
        if (f0Var == null) {
            m2.j("MicroMsg.AppBrandPrivacyManagePage", "onFirstTimesFetched, userAuthScopeList is null", null);
            m2.j("MicroMsg.AppBrandPrivacyManagePage", "showEmptyView", null);
            appBrandPrivacyManagePage.getLayoutInflater().inflate(R.layout.f44168g2, viewGroup);
        } else {
            View viewFindViewById = viewGroup.findViewById(R.id.d1y);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage", "initContentArea$onFirstTimesFetched", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/appbrand/ui/privacy/AppBrandPrivacyFooterController;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/UserAuthorizeScopeListAdapter;Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage;Lcom/tencent/mm/plugin/appbrand/widget/recyclerview/LoadMoreRecyclerView;Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/WxaAppUserAuthorizeScopeListWithAttrs;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage", "initContentArea$onFirstTimesFetched", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/appbrand/ui/privacy/AppBrandPrivacyFooterController;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/UserAuthorizeScopeListAdapter;Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage;Lcom/tencent/mm/plugin/appbrand/widget/recyclerview/LoadMoreRecyclerView;Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/WxaAppUserAuthorizeScopeListWithAttrs;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            int i17 = f0Var.f354680a;
            aVar.a(1 == i17);
            h0Var.f292782d = (!(1 == i17) || (yVar = (y) n0.i0(f0Var.f354681b)) == null) ? null : Integer.valueOf(yVar.f354740c);
            wVar.v(appBrandPrivacyManagePage.P(f0Var));
            loadMoreRecyclerView.post(new m(loadMoreRecyclerView));
            MMActivity mMActivityA = rc1.c.a(appBrandPrivacyManagePage);
            if (mMActivityA != null) {
                new c(mMActivityA, new n(wVar, appBrandPrivacyManagePage, f0Var));
            }
        }
        this.f354709n.dismiss();
        return oh5.f0.f319900a;
    }
}
