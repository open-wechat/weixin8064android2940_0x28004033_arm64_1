package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class mi extends ob3.a implements i3 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f151821d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f151822e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f151823f;

    /* renamed from: g, reason: collision with root package name */
    public final wp3.c f151824g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f151825h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f151821d = new ArrayList();
        this.f151824g = wp3.c.f394251d;
        this.f151825h = oh5.h.a(new li(this));
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i3
    public boolean N1(ho.k composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        Integer num = this.f151823f;
        return num != null && num.intValue() == composition.f263486a;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.clo;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i3
    public void n6(ho.k composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        Integer num = this.f151822e;
        int i16 = composition.f263486a;
        if (num == null || num.intValue() != i16) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).enableOptionMenu(i16, true);
        }
        this.f151823f = Integer.valueOf(i16);
        this.f151824g.getClass();
        wp3.c.f394252e = wp3.b.f394243e.a(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationHelper", "updateApnsBannerDisplayContentSetting mBannerContentType = " + wp3.c.f394252e, null);
        List list = MMReportPreference.f151978e;
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new tp3.y("select_view_notification_banner", composition.f263487b));
        }
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i3
    public void notifyDataSetChanged() {
        androidx.recyclerview.widget.c2 adapter = ((hl.o2) ((oh5.n) this.f151825h).getValue()).a().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ArrayList arrayList = this.f151821d;
        Map map = wp3.c.f394257m;
        arrayList.addAll(map.values());
        this.f151822e = -1;
        this.f151823f = -1;
        wp3.c cVar = this.f151824g;
        cVar.a();
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u6a2a\u5e45\u663e\u793a\u5185\u5bb9");
            baseMvvmActivityC3.enableOptionMenu(0, false);
            baseMvvmActivityC3.hideActionbarLine();
            baseMvvmActivityC3.setBackBtn(new ki(baseMvvmActivityC3));
        }
        oh5.g gVar = this.f151825h;
        ((hl.o2) ((oh5.n) gVar).getValue()).a().setAdapter(new h3(arrayList, this));
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(getContext());
        wxLinearLayoutManager.Q(1);
        ((hl.o2) ((oh5.n) gVar).getValue()).a().setLayoutManager(wxLinearLayoutManager);
        RecyclerView recyclerViewA = ((hl.o2) ((oh5.n) gVar).getValue()).a();
        c75.t0 t0Var = new c75.t0(getContext());
        t0Var.f20439c = c75.q.f20423d;
        t0Var.c(R.color.f36136vn);
        t0Var.b(R.color.a9e);
        Resources resources = t0Var.f20438b;
        t0Var.f20440d = resources.getDimensionPixelSize(R.dimen.f36453bd);
        t0Var.f20442f = resources.getDimensionPixelSize(R.dimen.f36506cn);
        t0Var.f20441e = resources.getDimensionPixelSize(R.dimen.f36506cn);
        recyclerViewA.N(t0Var.a());
        cVar.a();
        ho.k kVar = (ho.k) map.get(wp3.c.f394252e);
        if (kVar != null) {
            n6(kVar);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        wp3.c cVar = this.f151824g;
        cVar.a();
        if (wp3.c.f394253f == wp3.c.f394252e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationHelper", "finish mBannerContentType = " + wp3.c.f394252e, null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsNotificationHelper", "finish not main process", null);
            return;
        }
        wq4.k7 k7Var = new wq4.k7();
        k7Var.f402943d = wp3.c.f394252e.f394250d;
        if (!wp3.c.f394255h) {
            ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).a(235, cVar, true);
            wp3.c.f394255h = true;
        }
        ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).b(new s53.h0(235, k7Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationHelper", "doOplog mBannerContentType = " + wp3.c.f394252e.f394250d, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationHelper", "finish mBannerContentType = " + wp3.c.f394252e, null);
    }
}
