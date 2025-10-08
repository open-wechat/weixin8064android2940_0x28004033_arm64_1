package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.profile.FinderProfileUIFragment;
import com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.component.UIComponent;
import org.json.JSONException;

/* loaded from: classes2.dex */
public abstract class a6 extends UIComponent {

    /* renamed from: d */
    public final oh5.g f116590d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f116590d = oh5.h.a(new z5(this));
    }

    public final void finish() {
        oh5.f0 f0Var;
        Fragment fragment = getFragment();
        if (fragment != null) {
            if (fragment instanceof FinderProfileUIFragment) {
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var != null || getActivity().isFinishing()) {
            return;
        }
        getActivity().finish();
    }

    public final boolean getFragmentMode() {
        return ((Boolean) this.f116590d.getValue()).booleanValue();
    }

    public final void jumpProfile(String username, long j16) throws JSONException {
        kotlin.jvm.internal.o.g(username, "username");
        Intent intent = new Intent();
        intent.putExtra("finder_username", username);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        g4 g4Var = (g4) zVar.a((AppCompatActivity) context).e(g4.class);
        boolean z16 = false;
        if (g4Var != null && !g4Var.f116801s) {
            z16 = true;
        }
        if (z16) {
            intent.putExtra("finder_read_feed_id", j16);
        }
        if (!(getContext() instanceof FinderShareFeedRelUI) && !(getContext() instanceof FinderShareFeedDetailUI) && !(getContext() instanceof FinderMsgFeedDetailUI)) {
            intent.putExtra("KEY_FROM_TIMELINE", true);
        }
        intent.putExtra("key_entrance_type", -1);
        fz.e(jz.f126821y1, getContext(), intent, j16, null, 0, 1, false, 0, 192, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(getContext(), intent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116590d = oh5.h.a(new z5(this));
    }
}
