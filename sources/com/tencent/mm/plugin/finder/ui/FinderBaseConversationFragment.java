package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.BasePrivateMsgConvListFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment;", "Lcom/tencent/mm/chatting/BasePrivateMsgConvListFragment;", "Lt32/t;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderBaseConversationFragment extends BasePrivateMsgConvListFragment<t32.t> {
    public static final /* synthetic */ int B = 0;

    /* renamed from: z, reason: collision with root package name */
    public jw4.c f120816z;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f120813w = oh5.h.a(new x0(this));

    /* renamed from: x, reason: collision with root package name */
    public int f120814x = -1;

    /* renamed from: y, reason: collision with root package name */
    public int f120815y = -1;
    public final oh5.g A = oh5.h.a(new b1(this));

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public wm.a Y() {
        Bundle arguments = getArguments();
        this.f120814x = arguments != null ? arguments.getInt("KEY_TALKER_TYPE", -1) : -1;
        Bundle arguments2 = getArguments();
        this.f120815y = arguments2 != null ? arguments2.getInt("KEY_TALKER_SCENE", -1) : -1;
        t32.b0 b0Var = new t32.b0(this);
        b0Var.f360399s = new t32.l0(y0.f122260d);
        b0Var.f360398r = new t32.g0(this, new z0(this), null, 4, null);
        b0Var.f360397q = this.f120815y;
        b0Var.f360396p = this.f120814x;
        return b0Var;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public List Z() {
        return ph5.c0.i(((dz0.w6) bv4.n0.c(dz0.w6.class)).yc(), ((dz0.w6) bv4.n0.c(dz0.w6.class)).Zd(), ((dz0.w6) bv4.n0.c(dz0.w6.class)).Xd());
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public wm.b d0() {
        Bundle arguments = getArguments();
        this.f120814x = arguments != null ? arguments.getInt("KEY_TALKER_TYPE", -1) : -1;
        Bundle arguments2 = getArguments();
        this.f120815y = arguments2 != null ? arguments2.getInt("KEY_TALKER_SCENE", -1) : -1;
        return new t32.h0((String) ((oh5.n) this.f120813w).getValue(), this.f120814x, this.f120815y);
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View f0() {
        TextView emptyTip = p0().f429157c;
        kotlin.jvm.internal.o.f(emptyTip, "emptyTip");
        return emptyTip;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.aft;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public int h0() {
        return 15;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public View j0() {
        MMProcessBar loadingIcon = p0().f429158d;
        kotlin.jvm.internal.o.f(loadingIcon, "loadingIcon");
        return loadingIcon;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RecyclerView l0() {
        RecyclerView conversationRecyclerView = p0().f429156b;
        kotlin.jvm.internal.o.f(conversationRecyclerView, "conversationRecyclerView");
        conversationRecyclerView.f(new a1(this));
        return conversationRecyclerView;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public RefreshLoadMoreLayout n0() {
        RefreshLoadMoreLayout rlLayout = p0().f429159e;
        kotlin.jvm.internal.o.f(rlLayout, "rlLayout");
        return rlLayout;
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public void o0(long j16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f120814x);
        sb6.append('-');
        sb6.append(this.f120815y);
        String sql = sb6.toString();
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("enterFinderConversationPage", wk5.i0.s(sql, ',', ';', false, 4, null), j16, "", 0L).a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        jz jzVar;
        super.onDestroy();
        fk2.p pVar = fk2.p.f230534a;
        Context context = getContext();
        al2 al2VarJ3 = null;
        if (context != null) {
            if (context instanceof MMFragmentActivity) {
                jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
            } else {
                jzVar = null;
            }
            if (jzVar != null) {
                al2VarJ3 = jzVar.J3();
            }
        }
        fk2.o5 o5Var = fk2.p.f230536c;
        if (o5Var.f230527a) {
            o5Var.d(al2VarJ3);
        } else {
            fk2.p.f230535b.d(al2VarJ3);
        }
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        jw4.c cVar = this.f120816z;
        if (cVar != null) {
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(cVar, 200L);
            this.f120816z = null;
        }
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        int i16 = this.f120815y;
        if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1473L, 11L, 1L);
            return;
        }
        if (i16 == 2) {
            int i17 = this.f120814x;
            if (i17 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1473L, 12L, 1L);
            } else if (i17 == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1473L, 13L, 1L);
            }
        }
    }

    public final y32.h p0() {
        return (y32.h) ((oh5.n) this.A).getValue();
    }

    public void q0() {
    }
}
