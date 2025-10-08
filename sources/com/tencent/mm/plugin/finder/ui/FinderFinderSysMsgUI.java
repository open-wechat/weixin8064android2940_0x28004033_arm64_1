package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderFinderSysMsgUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$MsgViewCallback$UICallbackListener;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFinderSysMsgUI extends MMFinderUI implements FinderMsgContract.MsgViewCallback.UICallbackListener {

    /* renamed from: q, reason: collision with root package name */
    public final String f120898q = "Finder.FinderFinderSysMsgUI";

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f120899r = oh5.h.a(new a6(this));

    public FinderFinderSysMsgUI() {
        new HashMap();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 118;
    }

    public final FinderMsgContract.MsgPresenter T6() {
        return (FinderMsgContract.MsgPresenter) ((oh5.n) this.f120899r).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b3w;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getString(R.string.cqn));
        setBackBtn(new z5(this));
        View contentView = getContentView();
        kotlin.jvm.internal.o.f(contentView, "getContentView(...)");
        FinderMsgContract.MsgViewCallback msgViewCallback = new FinderMsgContract.MsgViewCallback(this, contentView, T6(), this);
        T6().f(msgViewCallback);
        msgViewCallback.b();
        k12.b bVar = k12.b.f285577e;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        if (strE == null) {
            strE = "";
        }
        q12.c cVar = new q12.c(strE);
        cVar.field_systemMsgCount = 0;
        bVar.P2(cVar, q12.j.A);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MSG_SYSTEM_INT_SYNC, 0);
        pp2.z7 z7VarU = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().U();
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((com.tencent.mm.plugin.finder.extension.reddot.b1) z7VarU).h(np2.c.e(context2), pp2.y7.f329634p);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        com.tencent.mm.plugin.finder.assist.w1.f97149d = new WeakReference(this);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFinderSysMsgUI)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        T6().onDetach();
        WeakReference weakReference = com.tencent.mm.plugin.finder.assist.w1.f97149d;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity == null || !kotlin.jvm.internal.o.b(activity, this)) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.w1.f97149d = null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        FinderMsgContract.MsgPresenter msgPresenterT6 = T6();
        msgPresenterT6.getClass();
        msgPresenterT6.f115913o = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        FinderMsgContract.MsgPresenter msgPresenterT6 = T6();
        msgPresenterT6.getClass();
        msgPresenterT6.f115914p.f54603q = System.currentTimeMillis() - msgPresenterT6.f115913o;
        com.tencent.mm.sdk.platformtools.m2.j(this.f120898q, "onStop", null);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract.MsgViewCallback.UICallbackListener
    public void s(gl.dd mention) {
        kotlin.jvm.internal.o.g(mention, "mention");
    }
}
