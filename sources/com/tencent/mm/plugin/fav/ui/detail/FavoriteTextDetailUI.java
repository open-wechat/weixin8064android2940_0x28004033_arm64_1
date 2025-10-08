package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.MMLoadScrollView;
import tw4.t4;
import vz1.g4;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes13.dex */
public class FavoriteTextDetailUI extends BaseFavDetailReportUI {

    /* renamed from: s, reason: collision with root package name */
    public static final int f95065s = ho.c.d();

    /* renamed from: n, reason: collision with root package name */
    public TextView f95066n;

    /* renamed from: o, reason: collision with root package name */
    public vz1.d2 f95067o;

    /* renamed from: p, reason: collision with root package name */
    public vz1.d2 f95068p;

    /* renamed from: q, reason: collision with root package name */
    public long f95069q;

    /* renamed from: r, reason: collision with root package name */
    public final t4 f95070r = new r1(this);

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI
    public MMLoadScrollView M6() {
        return (MMLoadScrollView) findViewById(R.id.mcm);
    }

    public final void O6() {
        tl0 tl0Var;
        bm0 bm0Var;
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(this.f95069q);
        this.f95067o = d2VarV;
        N6(d2VarV);
        vz1.d2 d2Var = this.f95067o;
        if (d2Var == null || d2Var.field_favProto == null) {
            m2.s("MicroMsg.FavoriteTextDetailUI", "id[%d] info is null, return", Long.valueOf(this.f95069q));
            return;
        }
        t1.a(this, d2Var);
        vz1.d2 d2Var2 = this.f95068p;
        if (d2Var2 != null && d2Var2.field_edittime == this.f95067o.field_edittime) {
            m2.s("MicroMsg.FavoriteTextDetailUI", "not change, return", null);
            return;
        }
        vz1.d2 d2Var3 = this.f95067o;
        this.f95068p = d2Var3;
        this.f95066n.setText(d2Var3.field_favProto.f410848s);
        Bundle bundle = new Bundle();
        bundle.putString("key_wxa_short_link_launch_scene", "FAVORITE");
        vz1.d2 d2Var4 = this.f95067o;
        if (d2Var4 != null && (tl0Var = d2Var4.field_favProto) != null && (bm0Var = tl0Var.f410836d) != null) {
            bundle.putInt("geta8key_scene", 14);
            bundle.putString("serverMsgID", bm0Var.f395715s);
            bundle.putString("msgUsername", bm0Var.f395705f);
            bundle.putString("geta8key_username", vz1.m2.b(bm0Var));
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        TextView textView = this.f95066n;
        x90.r rVar = x90.x.f421566i1;
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.a0.o(textView, 1, 3, bundle, rVar, true, false);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.acd;
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (1 != i16 || -1 != i17) {
            super.onActivityResult(i16, i17, intent);
        } else {
            tw4.e1.S(getContext(), getString(R.string.f46520y7));
            new q3().postDelayed(new s1(this), 250L);
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f95066n = (TextView) findViewById(R.id.bfo);
        this.f95069q = getIntent().getLongExtra("key_detail_info_id", -1L);
        mq4.f0.f306261a = 5;
        new m5(getContext()).c(this.f95066n, this, this.f95070r);
        setMMTitle(getString(R.string.c_m));
        setBackBtn(new l1(this));
        addIconOptionMenu(0, R.string.jzq, R.raw.icons_outlined_more, new q1(this));
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, getString(R.string.f46330sr));
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O6();
    }
}
