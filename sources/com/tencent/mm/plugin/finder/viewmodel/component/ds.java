package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.plugin.finder.presenter.contract.message.FinderMessageCgiSource;
import com.tencent.mm.plugin.finder.presenter.contract.message.FinderMessageDbSource;
import com.tencent.mm.plugin.finder.ui.FinderFinderMsgUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.shadow.core.common.HostConstants;
import com.tencent.wcdb.FileUtils;
import com.tencent.wcdb.core.Database;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class ds extends UIComponent {

    /* renamed from: i */
    public static final String[] f126146i = {"NotificationCenterLike", "NotificationCenterComment", "NotificationCenterFollow"};

    /* renamed from: m */
    public static final String[] f126147m = {"MemberNotificationCenterLike", "MemberNotificationCenterComment", "MemberNotificationCenterJoin"};

    /* renamed from: d */
    public int f126148d;

    /* renamed from: e */
    public int f126149e;

    /* renamed from: f */
    public int f126150f;

    /* renamed from: g */
    public FinderNotifyContractNew.NotifyViewCallback f126151g;

    /* renamed from: h */
    public FinderNotifyContractNew.NotifyPresenter f126152h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126148d = -1;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b3y;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f126152h;
        if (notifyPresenter != null) {
            FinderMsgOperateVM finderMsgOperateVM = notifyPresenter.f116246w;
            if (finderMsgOperateVM != null) {
                finderMsgOperateVM.d(i16, i17, intent);
            } else {
                kotlin.jvm.internal.o.o("msgOperateVM");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) throws JSONException {
        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback;
        String str;
        StringBuilder sb6;
        super.onCreateAfter(bundle);
        d05.u uVar = d05.u.f207372a;
        this.f126149e = ((to2.t1) uVar.e(dz0.w6.class).a(to2.t1.class)).A3("FinderNotifyUIC", 1, np2.c.e(getContext()));
        int i16 = (((or) uVar.b(getContext()).a(or.class)).f127312w == 1 ? FinderFinderMsgUI.f120896t : FinderFinderMsgUI.f120895s)[this.f126148d];
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.d(fragment);
        Object obj = (((or) uVar.b(getContext()).a(or.class)).f127312w == 1 ? FinderFinderMsgUI.f120894r : FinderFinderMsgUI.f120893q).get(this.f126148d);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        this.f126152h = new FinderNotifyContractNew.NotifyPresenter(fragment, 1, i16, (int[]) obj, this.f126148d, ((or) uVar.b(getContext()).a(or.class)).f127312w);
        Fragment fragment2 = getFragment();
        kotlin.jvm.internal.o.d(fragment2);
        View rootView = getRootView();
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f126152h;
        kotlin.jvm.internal.o.d(notifyPresenter);
        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback2 = new FinderNotifyContractNew.NotifyViewCallback(fragment2, rootView, notifyPresenter, this.f126148d);
        FinderNotifyContractNew.NotifyPresenter notifyPresenter2 = this.f126152h;
        if (notifyPresenter2 != null) {
            StringBuilder sb7 = new StringBuilder("onAttach ");
            int i17 = notifyPresenter2.f116231e;
            sb7.append(i17);
            sb7.append(' ');
            sb7.append(notifyPresenter2.f116232f);
            com.tencent.mm.sdk.platformtools.m2.j(FinderNotifyContractNew.NotifyPresenter.B, sb7.toString(), null);
            notifyPresenter2.f116245v = notifyViewCallback2;
            FinderNotifyContractNew.NotifyViewCallback notifyViewCallback3 = notifyPresenter2.f116245v;
            if (notifyViewCallback3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            notifyPresenter2.f116246w = new FinderMsgOperateVM(notifyViewCallback3.getActivity(), i17);
            notifyPresenter2.f116248y.alive();
            notifyPresenter2.A.alive();
            notifyPresenter2.f116249z.alive();
            boolean zB = zo.y.f446449t.b();
            Fragment fragment3 = notifyPresenter2.f116230d;
            if (zB) {
                int i18 = notifyPresenter2.f116231e;
                int i19 = notifyPresenter2.f116232f;
                int[] iArr = notifyPresenter2.f116233g;
                notifyViewCallback = notifyViewCallback2;
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback4 = notifyPresenter2.f116245v;
                if (notifyViewCallback4 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FinderMessageCgiSource finderMessageCgiSource = new FinderMessageCgiSource(i18, i19, iArr, np2.c.e(notifyViewCallback4.getActivity()), notifyPresenter2.f116235i);
                int i26 = notifyPresenter2.f116231e;
                int i27 = notifyPresenter2.f116232f;
                int[] iArr2 = notifyPresenter2.f116233g;
                str = "FinderNotifyUIC";
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback5 = notifyPresenter2.f116245v;
                if (notifyViewCallback5 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FinderMessageCgiSource finderMessageCgiSource2 = new FinderMessageCgiSource(i26, i27, iArr2, np2.c.e(notifyViewCallback5.getActivity()), notifyPresenter2.f116235i);
                int i28 = notifyPresenter2.f116231e;
                int i29 = notifyPresenter2.f116232f;
                int[] iArr3 = notifyPresenter2.f116233g;
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback6 = notifyPresenter2.f116245v;
                if (notifyViewCallback6 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FinderMessageCgiSource finderMessageCgiSource3 = new FinderMessageCgiSource(i28, i29, iArr3, np2.c.e(notifyViewCallback6.getActivity()), notifyPresenter2.f116235i);
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback7 = notifyPresenter2.f116245v;
                if (notifyViewCallback7 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout = notifyViewCallback7.f116275g;
                kotlin.jvm.internal.o.g(fragment3, "fragment");
                androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(fragment3).a(hi2.a1.class);
                kotlin.jvm.internal.o.e(c1VarA, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.newloader.Loader<T of com.tencent.mm.plugin.finder.newloader.Loader.LoaderBuilder>");
                hi2.a1 a1Var = (hi2.a1) c1VarA;
                a1Var.f261757f = finderMessageCgiSource;
                a1Var.f261758g = null;
                a1Var.f261759h = finderMessageCgiSource2;
                a1Var.f261760i = finderMessageCgiSource3;
                a1Var.f261761m = null;
                a1Var.f261762n = refreshLoadMoreLayout;
                notifyPresenter2.f116243t = a1Var;
                notifyPresenter2.e();
            } else {
                notifyViewCallback = notifyViewCallback2;
                str = "FinderNotifyUIC";
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback8 = notifyPresenter2.f116245v;
                if (notifyViewCallback8 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FinderMessageDbSource finderMessageDbSource = new FinderMessageDbSource(notifyPresenter2.f116233g, i17, np2.c.e(notifyViewCallback8.getActivity()), notifyPresenter2.f116235i);
                finderMessageDbSource.f116355i = Database.DictDefaultMatchValue;
                finderMessageDbSource.f116356m = 20;
                notifyPresenter2.f116247x = finderMessageDbSource;
                int i36 = notifyPresenter2.f116231e;
                int i37 = notifyPresenter2.f116232f;
                int[] iArr4 = notifyPresenter2.f116233g;
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback9 = notifyPresenter2.f116245v;
                if (notifyViewCallback9 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FinderMessageCgiSource finderMessageCgiSource4 = new FinderMessageCgiSource(i36, i37, iArr4, np2.c.e(notifyViewCallback9.getActivity()), notifyPresenter2.f116235i);
                FinderMessageDbSource finderMessageDbSource2 = notifyPresenter2.f116247x;
                kotlin.jvm.internal.o.d(finderMessageDbSource2);
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback10 = notifyPresenter2.f116245v;
                if (notifyViewCallback10 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout2 = notifyViewCallback10.f116275g;
                kotlin.jvm.internal.o.g(fragment3, "fragment");
                androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.b(fragment3).a(hi2.a1.class);
                kotlin.jvm.internal.o.e(c1VarA2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.newloader.Loader<T of com.tencent.mm.plugin.finder.newloader.Loader.LoaderBuilder>");
                hi2.a1 a1Var2 = (hi2.a1) c1VarA2;
                a1Var2.f261757f = finderMessageDbSource;
                a1Var2.f261758g = null;
                a1Var2.f261759h = finderMessageCgiSource4;
                a1Var2.f261760i = finderMessageDbSource2;
                a1Var2.f261761m = null;
                a1Var2.f261762n = refreshLoadMoreLayout2;
                notifyPresenter2.f116243t = a1Var2;
                notifyPresenter2.e();
                hi2.a1 a1Var3 = notifyPresenter2.f116243t;
                if (a1Var3 == null) {
                    kotlin.jvm.internal.o.o(HostConstants.LOADER_APPID);
                    throw null;
                }
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback11 = notifyPresenter2.f116245v;
                if (notifyViewCallback11 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                MMActivity mMActivity = (MMActivity) notifyViewCallback11.getActivity();
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback12 = notifyPresenter2.f116245v;
                if (notifyViewCallback12 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                notifyPresenter2.f116244u = new of2.c(i17, a1Var3, mMActivity, notifyViewCallback12.f116275g);
            }
        } else {
            notifyViewCallback = notifyViewCallback2;
            str = "FinderNotifyUIC";
        }
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int i38 = ((or) zVar.a((AppCompatActivity) context).a(or.class)).f127312w;
        String[] strArr = f126147m;
        String[] strArr2 = f126146i;
        kr2 kr2VarB0 = z8VarKe.b0((i38 == 1 ? strArr : strArr2)[this.f126148d], np2.c.e(getContext()));
        this.f126150f = kr2VarB0 != null ? kr2VarB0.f403373e : 0;
        Fragment fragment4 = getFragment();
        kotlin.jvm.internal.o.d(fragment4);
        FragmentActivity activity = fragment4.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        po2.i iVarP3 = ((or) zVar.a((MMActivity) activity).a(or.class)).P3(this.f126148d);
        if ((iVarP3 instanceof wo2.b) && kr2VarB0 != null) {
            if (this.f126150f > 9999) {
                sb6 = new StringBuilder("+");
                sb6.append(this.f126150f / 10000);
                sb6.append('\u4e07');
            } else {
                sb6 = new StringBuilder("+");
                sb6.append(this.f126150f);
            }
            String string = sb6.toString();
            if (this.f126150f > 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "setRedDot " + this.f126148d + ':' + string, null);
                ((wo2.b) iVarP3).r(string, false);
            } else {
                ((wo2.b) iVarP3).r(string, false);
            }
        }
        notifyViewCallback.b();
        FinderNotifyContractNew.NotifyPresenter notifyPresenter3 = this.f126152h;
        if (notifyPresenter3 != null) {
            if (this.f126149e == this.f126148d) {
                notifyPresenter3.f116237n = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j(FinderNotifyContractNew.NotifyPresenter.B, "loadFirstScreen:", null);
            hi2.a1 a1Var4 = notifyPresenter3.f116243t;
            if (a1Var4 == null) {
                kotlin.jvm.internal.o.o(HostConstants.LOADER_APPID);
                throw null;
            }
            d05.e.launch$default(a1Var4, null, null, new hi2.m0(a1Var4, null), 3, null);
            notifyPresenter3.f();
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String strK4 = ((or) zVar.a((AppCompatActivity) context2).a(or.class)).k4(this.f126148d);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarR = pp2.c9.r(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), strK4, np2.c.e(getContext()), false, false, 12, null);
        kr2 kr2VarB02 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().b0(strK4, np2.c.e(getContext()));
        Fragment fragment5 = getFragment();
        if (raVarR != null && kr2VarB02 != null && fragment5 != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            FragmentActivity activity2 = fragment5.getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            jz jzVar = (jz) zVar.a((MMActivity) activity2).a(jz.class);
            fk2.q2.i(q2Var, "5", raVarR, kr2VarB02, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
            if (this.f126149e == this.f126148d) {
                FragmentActivity activity3 = fragment5.getActivity();
                kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                jz jzVar2 = (jz) zVar.a((MMActivity) activity3).a(jz.class);
                fk2.q2.i(q2Var, "5", raVarR, kr2VarB02, 3, jzVar2 != null ? jzVar2.J3() : null, 1, null, 0, 0, FileUtils.S_IRWXU, null);
            }
        }
        if (this.f126150f > 0) {
            pp2.z8 z8VarKe2 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
            Activity context3 = getContext();
            kotlin.jvm.internal.o.g(context3, "context");
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((or) zVar.a((AppCompatActivity) context3).a(or.class)).f127312w != 1) {
                strArr = strArr2;
            }
            z8VarKe2.D(strArr[this.f126148d], np2.c.e(getContext()));
        }
        this.f126151g = notifyViewCallback;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f126152h;
        if (notifyPresenter != null) {
            notifyPresenter.onDetach();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        WxRecyclerAdapter wxRecyclerAdapter;
        super.onPause();
        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f126151g;
        if (notifyViewCallback == null || (wxRecyclerAdapter = notifyViewCallback.f116284s) == null) {
            return;
        }
        wxRecyclerAdapter.v0();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        WxRecyclerAdapter wxRecyclerAdapter;
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f126152h;
        if (notifyPresenter != null) {
            notifyPresenter.f116240q = System.currentTimeMillis();
        }
        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f126151g;
        if (notifyViewCallback == null || (wxRecyclerAdapter = notifyViewCallback.f116284s) == null) {
            return;
        }
        wxRecyclerAdapter.w0();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f126152h;
        if (notifyPresenter != null) {
            FinderNotifyContractNew.f116228a.getClass();
            FinderNotifyContractNew.f116229b.f54603q = System.currentTimeMillis() - notifyPresenter.f116240q;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        com.tencent.mm.sdk.platformtools.m2.j("FinderNotifyUIC", "onUserVisibleFocused:  " + this.f126148d, null);
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f126152h;
        if (notifyPresenter == null) {
            return;
        }
        notifyPresenter.f116237n = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        com.tencent.mm.sdk.platformtools.m2.j("FinderNotifyUIC", "onUserVisibleUnFocused:  " + this.f126148d, null);
    }
}
