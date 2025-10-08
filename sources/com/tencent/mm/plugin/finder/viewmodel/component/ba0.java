package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class ba0 extends UIComponent implements FinderMsgContract.MsgViewCallback.UICallbackListener {

    /* renamed from: d, reason: collision with root package name */
    public final FinderMsgContract.MsgPresenter f125852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125852d = new FinderMsgContract.MsgPresenter(2, 1, new int[]{3, 2, 7, 8});
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b3w;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(nt0.w1.s(), true);
        if (d3VarN != null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).setMMTitle(getActivity().getString(R.string.eps, d3VarN.k2()));
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity2).setBackBtn(new y90(this));
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View rootView = getRootView();
        FinderMsgContract.MsgPresenter msgPresenter = this.f125852d;
        FinderMsgContract.MsgViewCallback msgViewCallback = new FinderMsgContract.MsgViewCallback((MMActivity) activity3, rootView, msgPresenter, this);
        msgPresenter.f(msgViewCallback);
        msgViewCallback.b();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC;
        r2VarD.r(y2Var, 0);
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC;
        r2VarD2.r(y2Var2, 0);
        rg0.j1.u().d().r(y2Var2, 0);
        rg0.j1.u().d().r(y2Var2, 0);
        rg0.j1.u().d().x(y2Var, 0);
        rg0.j1.u().d().x(y2Var2, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FOLLOW_ACCEPT_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC, 0);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().Q("TLWxBubble");
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().o("WxMessageEntryRight", z90.f128484d, false, np2.c.e(getContext()));
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().o("WxMessageEntry", aa0.f125736d, false, np2.c.e(getContext()));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f125852d.onDetach();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        FinderMsgContract.MsgPresenter msgPresenter = this.f125852d;
        msgPresenter.getClass();
        msgPresenter.f115913o = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        FinderMsgContract.MsgPresenter msgPresenter = this.f125852d;
        msgPresenter.getClass();
        msgPresenter.f115914p.f54603q = System.currentTimeMillis() - msgPresenter.f115913o;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract.MsgViewCallback.UICallbackListener
    public void s(gl.dd mention) {
        kotlin.jvm.internal.o.g(mention, "mention");
    }
}
