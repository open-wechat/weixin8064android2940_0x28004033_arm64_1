package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a30;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSayHiConvFragment;", "Lcom/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderSayHiConvFragment extends FinderBaseConversationFragment {
    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public wm.a Y() {
        t32.i0 i0Var = new t32.i0(this);
        i0Var.f360399s = new t32.l0(ec.f121422d);
        i0Var.f360398r = new t32.g0(this, new fc(this), null, 4, null);
        Bundle arguments = getArguments();
        i0Var.f360397q = arguments != null ? arguments.getInt("KEY_TALKER_SCENE", -1) : -1;
        Bundle arguments2 = getArguments();
        i0Var.f360396p = arguments2 != null ? arguments2.getInt("KEY_TALKER_TYPE", -1) : -1;
        return i0Var;
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        if (b0() instanceof t32.i0) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
            int integer = bVarT != null ? bVarT.D0().getInteger(49) : 0;
            if (integer == 2 || integer == 3) {
                return;
            }
            wm.a aVarB0 = b0();
            kotlin.jvm.internal.o.e(aVarB0, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversationFirstFixAdapter");
            ArrayList arrayList = ((t32.i0) aVarB0).f360444t;
            t32.t tVarA = a30.f119328e.a();
            tVarA.field_type = 10000;
            tVarA.f360519z1 = view.getContext().getResources().getString(R.string.cqh);
            arrayList.add(tVarA);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment
    public void q0() {
        if (b0().v().size() == 1 && ((t32.t) b0().v().get(0)).field_type != 1) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(1);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.overridePendingTransition(0, 0);
            }
        }
    }
}
