package lp2;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.plugin.finder.ui.FinderWxMsgUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import dz0.w6;
import gl.dd;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.g0;
import po2.i;
import pp2.z8;
import rh5.a;
import wq4.kr2;
import zo.x;
import zo.y;

/* loaded from: classes2.dex */
public final class a extends UIComponent implements FinderNotifyContract.NotifyViewCallback.UICallbackListener {

    /* renamed from: m */
    public static final String[] f299050m = {"WxMessageLike", "WxMessageComment"};

    /* renamed from: d */
    public int f299051d;

    /* renamed from: e */
    public int f299052e;

    /* renamed from: f */
    public int f299053f;

    /* renamed from: g */
    public boolean f299054g;

    /* renamed from: h */
    public FinderNotifyContract.NotifyViewCallback f299055h;

    /* renamed from: i */
    public FinderNotifyContract.NotifyPresenter f299056i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f299051d = -1;
    }

    public final FinderNotifyContract.NotifyPresenter B3() {
        Fragment fragment = getFragment();
        if (!((fragment != null ? fragment.getActivity() : null) instanceof FinderWxMsgUI)) {
            return null;
        }
        Fragment fragment2 = getFragment();
        FragmentActivity activity = fragment2 != null ? fragment2.getActivity() : null;
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderWxMsgUI");
        return ((FinderWxMsgUI) activity).f121147q;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b3y;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        List list;
        int i16;
        StringBuilder sb6;
        super.onCreateAfter(bundle);
        Activity context = getContext();
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f299052e = ((e) zVar.a((AppCompatActivity) context).a(e.class)).f299057w;
        this.f299056i = B3();
        Fragment fragment = getFragment();
        FragmentActivity activity = fragment != null ? fragment.getActivity() : null;
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View rootView = getRootView();
        FinderNotifyContract.NotifyPresenter notifyPresenterB3 = B3();
        o.d(notifyPresenterB3);
        FinderNotifyContract.NotifyViewCallback notifyViewCallback = new FinderNotifyContract.NotifyViewCallback((MMActivity) activity, rootView, notifyPresenterB3, this, this.f299051d);
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f299056i;
        if (notifyPresenter != null) {
            x xVar = y.f446449t;
            y.f446450u.clear();
            ArrayList arrayList = notifyPresenter.f116091o;
            arrayList.add(notifyViewCallback);
            if (arrayList.size() > 1) {
                g0.t(arrayList, new Comparator() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$onAttach$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return a.b(Integer.valueOf(((FinderNotifyContract.NotifyViewCallback) obj).f116158d), Integer.valueOf(((FinderNotifyContract.NotifyViewCallback) obj2).f116158d));
                    }
                });
            }
            if (notifyPresenter.f116092p == null) {
                notifyPresenter.f116092p = new FinderMsgOperateVM(notifyViewCallback.f116162h, notifyPresenter.f116083d);
            }
            m2.j(notifyPresenter.f116086g, "onAttach " + notifyPresenter.f116084e, null);
        }
        notifyViewCallback.b();
        z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
        String[] strArr = f299050m;
        kr2 kr2VarG0 = z8VarKe.G0(strArr[this.f299051d]);
        this.f299053f = kr2VarG0 != null ? kr2VarG0.f403373e : 0;
        Fragment fragment2 = getFragment();
        o.d(fragment2);
        FragmentActivity activity2 = fragment2.getActivity();
        o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        i iVarP3 = ((e) zVar.a((MMActivity) activity2).a(e.class)).P3(this.f299051d);
        if ((iVarP3 instanceof wo2.b) && (i16 = this.f299053f) > 0) {
            if (i16 > 9999) {
                sb6 = new StringBuilder("+");
                sb6.append(this.f299053f / 10000);
                sb6.append('\u4e07');
            } else {
                sb6 = new StringBuilder("+");
                sb6.append(this.f299053f);
            }
            String string = sb6.toString();
            m2.j(d05.o.TAG, "setRedDot " + this.f299051d + ':' + string, null);
            ((wo2.b) iVarP3).r(string, this.f299052e == this.f299051d);
        }
        int i17 = this.f299052e;
        int i18 = this.f299051d;
        if (i17 == i18) {
            FinderNotifyContract.NotifyPresenter notifyPresenter2 = this.f299056i;
            if (notifyPresenter2 != null && (list = notifyPresenter2.f116087h) != null) {
            }
            notifyViewCallback.s();
            this.f299054g = true;
        } else if (!this.f299054g) {
            m2.j(d05.o.TAG, "refresh index: " + this.f299051d, null);
            notifyViewCallback.t();
            this.f299054g = true;
        }
        if (this.f299053f > 0) {
            ((w6) n0.c(w6.class)).ke().Q(strArr[this.f299051d]);
        }
        this.f299055h = notifyViewCallback;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        WxRecyclerAdapter wxRecyclerAdapter;
        super.onPause();
        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f299055h;
        if (notifyViewCallback == null || (wxRecyclerAdapter = notifyViewCallback.f116164m) == null) {
            return;
        }
        wxRecyclerAdapter.v0();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        WxRecyclerAdapter wxRecyclerAdapter;
        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f299055h;
        if (notifyViewCallback == null || (wxRecyclerAdapter = notifyViewCallback.f116164m) == null) {
            return;
        }
        wxRecyclerAdapter.w0();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        List list;
        m2.j(d05.o.TAG, "onUserVisibleFocused:" + this.f299054g + "  " + this.f299051d, null);
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f299056i;
        if (notifyPresenter == null || (list = notifyPresenter.f116087h) == null) {
            return;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        m2.j(d05.o.TAG, "onUserVisibleUnFocused:" + this.f299054g + "  " + this.f299051d, null);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract.NotifyViewCallback.UICallbackListener
    public void s(dd mention) {
        o.g(mention, "mention");
    }
}
