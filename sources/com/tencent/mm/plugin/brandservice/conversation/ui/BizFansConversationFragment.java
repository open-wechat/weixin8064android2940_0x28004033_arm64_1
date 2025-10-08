package com.tencent.mm.plugin.brandservice.conversation.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.BasePrivateMsgConvListFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import d05.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.b0;
import rj1.z0;
import wm.a;
import wm.b;
import wm.u;
import wm.v;
import xj1.e;
import yj1.f0;
import yj1.g0;
import yj1.h0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationFragment;", "Lcom/tencent/mm/chatting/BasePrivateMsgConvListFragment;", "Lxj1/e;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BizFansConversationFragment extends BasePrivateMsgConvListFragment<e> {

    /* renamed from: w, reason: collision with root package name */
    public final g f88525w = h.a(new h0(this));

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public a Y() {
        return (f0) ((n) this.f88525w).getValue();
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public List Z() {
        return b0.c(z0.da());
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public b d0() {
        return new g0();
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View f0() {
        View view = this.f193371h;
        o.d(view);
        View viewFindViewById = view.findViewById(R.id.dft);
        o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.dyf;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public int h0() {
        return 15;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View j0() {
        View view = this.f193371h;
        o.d(view);
        View viewFindViewById = view.findViewById(R.id.ilq);
        o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public u k0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        o.f(fragmentActivityRequireActivity, "requireActivity(...)");
        z zVar = z.f207384a;
        if (!(fragmentActivityRequireActivity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) fragmentActivityRequireActivity).a(v.class);
        o.f(c1VarA, "get(...)");
        return (u) c1VarA;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RecyclerView l0() {
        View view = this.f193371h;
        o.d(view);
        View viewFindViewById = view.findViewById(R.id.ciw);
        o.f(viewFindViewById, "findViewById(...)");
        return (RecyclerView) viewFindViewById;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RefreshLoadMoreLayout n0() {
        View view = this.f193371h;
        o.d(view);
        View viewFindViewById = view.findViewById(R.id.m6e);
        o.f(viewFindViewById, "findViewById(...)");
        return (RefreshLoadMoreLayout) viewFindViewById;
    }
}
