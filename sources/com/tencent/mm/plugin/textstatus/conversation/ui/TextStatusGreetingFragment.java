package com.tencent.mm.plugin.textstatus.conversation.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b54.g0;
import b64.i;
import com.tencent.mm.R;
import com.tencent.mm.chatting.BasePrivateMsgConvListFragment;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import e54.x;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l54.c;
import ph5.b0;
import s65.a1;
import v44.s;
import v44.v;
import v44.w;
import wm.a;
import wm.b;
import y44.d;
import y44.e;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/conversation/ui/TextStatusGreetingFragment;", "Lcom/tencent/mm/chatting/BasePrivateMsgConvListFragment;", "Ly44/e;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TextStatusGreetingFragment extends BasePrivateMsgConvListFragment<e> {

    /* renamed from: w */
    public c f163308w;

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public void W() {
        Context context = getContext();
        if (context != null) {
            a aVarB0 = b0();
            s sVar = aVarB0 instanceof s ? (s) aVarB0 : null;
            if (sVar != null) {
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = sVar.f378330e;
                int iMin = Math.min(3, linkedList2.size());
                for (int i16 = 0; i16 < iMin; i16++) {
                    linkedList.add(((e) linkedList2.get(i16)).field_encUsername);
                }
                g0.f12695a.c(context, linkedList, "greeting");
            }
        }
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public a Y() {
        s sVar = new s();
        sVar.f378332g = new w(null, 1, null);
        sVar.f378331f = new v(null, 1, null);
        return sVar;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public List Z() {
        return b0.c(x.f218689d.s());
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public b d0() {
        return new d(0, 0, 3, null);
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View f0() {
        c cVar = this.f163308w;
        if (cVar == null) {
            o.o("uiBinding");
            throw null;
        }
        TextView emptyTip = cVar.f296053c;
        o.f(emptyTip, "emptyTip");
        return emptyTip;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.czf;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public int h0() {
        return 15;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View j0() {
        c cVar = this.f163308w;
        if (cVar == null) {
            o.o("uiBinding");
            throw null;
        }
        MMProcessBar loadingIcon = cVar.f296054d;
        o.f(loadingIcon, "loadingIcon");
        return loadingIcon;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RecyclerView l0() {
        c cVar = this.f163308w;
        if (cVar == null) {
            o.o("uiBinding");
            throw null;
        }
        RecyclerView conversationRecyclerView = cVar.f296052b;
        o.f(conversationRecyclerView, "conversationRecyclerView");
        return conversationRecyclerView;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RefreshLoadMoreLayout n0() {
        c cVar = this.f163308w;
        if (cVar == null) {
            o.o("uiBinding");
            throw null;
        }
        RefreshLoadMoreLayout rlLayout = cVar.f296055e;
        o.f(rlLayout, "rlLayout");
        return rlLayout;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c54.b bVarP = x.f218689d.p();
        bVarP.getClass();
        String[] strArr = i.f12824e;
        bVarP.f19700d.i("TextStatusLike", "update TextStatusGreetingItem set Read = 1 where Read != 1");
        bVarP.doNotify(c54.b.f19699f, 6, null);
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.o4z);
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
                        this.f163308w = new c(touchableLayout, recyclerView, textView, mMProcessBar, refreshLoadMoreLayout, touchableLayout);
                        super.onViewCreated(view, bundle);
                        x.f218689d.n().add(b0());
                        a1.g(l0(), new d54.c());
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
