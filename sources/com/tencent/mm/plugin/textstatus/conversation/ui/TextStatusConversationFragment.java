package com.tencent.mm.plugin.textstatus.conversation.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.BasePrivateMsgConvListFragment;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import e54.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.b0;
import s65.a1;
import v44.h;
import v44.j;
import v44.l;
import wm.b;
import y44.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/conversation/ui/TextStatusConversationFragment;", "Lcom/tencent/mm/chatting/BasePrivateMsgConvListFragment;", "Ly44/a;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TextStatusConversationFragment extends BasePrivateMsgConvListFragment<a> {

    /* renamed from: w, reason: collision with root package name */
    public l54.a f163305w;

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public void W() {
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public wm.a Y() {
        h hVar = new h();
        hVar.f378308g = new j(this);
        hVar.f378309h = new l(this, null, 2, null);
        return hVar;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public List Z() {
        return b0.c(x.f218689d.s());
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public b d0() {
        return new y44.b(0, 0, 3, null);
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View f0() {
        l54.a aVar = this.f163305w;
        if (aVar == null) {
            o.o("uiBinding");
            throw null;
        }
        TextView emptyTip = aVar.f296041c;
        o.f(emptyTip, "emptyTip");
        return emptyTip;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.cyz;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public int h0() {
        return 15;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View j0() {
        l54.a aVar = this.f163305w;
        if (aVar == null) {
            o.o("uiBinding");
            throw null;
        }
        MMProcessBar loadingIcon = aVar.f296042d;
        o.f(loadingIcon, "loadingIcon");
        return loadingIcon;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RecyclerView l0() {
        l54.a aVar = this.f163305w;
        if (aVar == null) {
            o.o("uiBinding");
            throw null;
        }
        RecyclerView conversationRecyclerView = aVar.f296040b;
        o.f(conversationRecyclerView, "conversationRecyclerView");
        return conversationRecyclerView;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RefreshLoadMoreLayout n0() {
        l54.a aVar = this.f163305w;
        if (aVar == null) {
            o.o("uiBinding");
            throw null;
        }
        RefreshLoadMoreLayout rlLayout = aVar.f296043e;
        o.f(rlLayout, "rlLayout");
        return rlLayout;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        x xVar = x.f218689d;
        xVar.p().remove(b0());
        xVar.s().remove(b0());
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.o4y);
        int i16 = R.id.ciw;
        RecyclerView recyclerView = (RecyclerView) q5.b.a(viewFindViewById, R.id.ciw);
        if (recyclerView != null) {
            i16 = R.id.dft;
            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.dft);
            if (textView != null) {
                i16 = R.id.ilq;
                MMProcessBar mMProcessBar = (MMProcessBar) q5.b.a(viewFindViewById, R.id.ilq);
                if (mMProcessBar != null) {
                    i16 = R.id.m6e;
                    RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                    if (refreshLoadMoreLayout != null) {
                        TouchableLayout touchableLayout = (TouchableLayout) viewFindViewById;
                        this.f163305w = new l54.a(touchableLayout, recyclerView, textView, mMProcessBar, refreshLoadMoreLayout, touchableLayout);
                        super.onViewCreated(view, bundle);
                        x xVar = x.f218689d;
                        xVar.p().add(b0());
                        xVar.s().add(b0());
                        a1.g(l0(), new d54.a());
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        super.setUserVisibleHint(z16);
    }
}
