package com.tencent.mm.chatroom.ui.preference;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import c75.q;
import c75.t0;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.i6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.e2;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import di5.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tm.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0004\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/chatroom/ui/preference/StillNotifyMessageManagerFollowMemberPreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class StillNotifyMessageManagerFollowMemberPreference extends Preference {
    public View K;
    public RecyclerView L;
    public ViewGroup M;
    public final ArrayList N;
    public e2 P;
    public i6 Q;
    public a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StillNotifyMessageManagerFollowMemberPreference(Context context) {
        super(context);
        o.g(context, "context");
        this.N = new ArrayList();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        T();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.K == null) {
            View viewG = super.G(viewGroup);
            this.K = viewG;
            View viewFindViewById = viewG.findViewById(R.id.th8);
            ViewGroup viewGroup2 = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            Context context = this.f186180d;
            View.inflate(context, R.layout.e_o, viewGroup2);
            View view = this.K;
            RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.gas) : null;
            this.L = recyclerView;
            if (recyclerView != null) {
                WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(context);
                wxLinearLayoutManager.Q(1);
                recyclerView.setLayoutManager(wxLinearLayoutManager);
            }
            RecyclerView recyclerView2 = this.L;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(new tm.a(this.N, this.P, this.Q));
            }
            RecyclerView recyclerView3 = this.L;
            if (recyclerView3 != null) {
                o.f(context, "getContext(...)");
                t0 t0Var = new t0(context);
                t0Var.f20439c = q.f20423d;
                t0Var.c(R.color.FG_3);
                t0Var.b(R.color.FG_3);
                Resources resources = t0Var.f20438b;
                t0Var.f20440d = resources.getDimensionPixelSize(R.dimen.f36949pc);
                t0Var.f20442f = resources.getDimensionPixelSize(R.dimen.f36537dh);
                recyclerView3.N(t0Var.a());
            }
            m2.j("MicroMsg.StillNotifyMessageManagerFollowMemberPreference", "[onBindView] roomId mFollowMemberRv:" + this.L, null);
            View view2 = this.K;
            ViewGroup viewGroup3 = view2 != null ? (ViewGroup) view2.findViewById(R.id.dbd) : null;
            this.M = viewGroup3;
            if (viewGroup3 != null) {
                viewGroup3.setOnClickListener(new b(this));
            }
        }
        return this.K;
    }

    public final void T() {
        if (this.N.size() >= 4) {
            ViewGroup viewGroup = this.M;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = this.M;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }

    public final void V(List followContacts) {
        c2 adapter;
        o.g(followContacts, "followContacts");
        m2.j("MicroMsg.StillNotifyMessageManagerFollowMemberPreference", "[updateData] followContacts: " + followContacts, null);
        ArrayList arrayList = this.N;
        arrayList.clear();
        arrayList.addAll(followContacts);
        RecyclerView recyclerView = this.L;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        T();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StillNotifyMessageManagerFollowMemberPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.N = new ArrayList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StillNotifyMessageManagerFollowMemberPreference(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.N = new ArrayList();
        this.G = R.layout.byv;
    }
}
