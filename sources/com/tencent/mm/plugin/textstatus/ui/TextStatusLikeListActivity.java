package com.tencent.mm.plugin.textstatus.ui;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusLikeListActivity;", "Lcom/tencent/mm/ui/vas/VASActivity;", "Lht4/o0;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TextStatusLikeListActivity extends VASActivity implements ht4.o0 {

    /* renamed from: g */
    public static final /* synthetic */ int f163703g = 0;

    /* renamed from: e */
    public final oh5.g f163704e = oh5.h.a(new rb(this));

    /* renamed from: f */
    public final oh5.g f163705f = oh5.h.a(new sb(this));

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.czu;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        int i16 = 2;
        String strK = es2.n.k(2);
        kotlin.jvm.internal.o.f(strK, "getUnsignedMd5UInt(...)");
        y44.m.f429762g = strK;
        super.onCreate(bundle);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(y44.j.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        int iIntValue = ((Number) ((oh5.n) ((y44.j) c1VarA).f429758e).getValue()).intValue();
        oh5.g gVar = this.f163704e;
        int i17 = 0;
        if (iIntValue > 1) {
            ((l54.f) ((oh5.n) this.f163705f).getValue()).f296065b.setAdapter((androidx.fragment.app.e2) ((oh5.n) gVar).getValue());
        } else {
            androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            i2VarBeginTransaction.h(R.id.j8i, ((androidx.fragment.app.e2) ((oh5.n) gVar).getValue()).getItem(0), null, 1);
            i2VarBeginTransaction.d();
            if (getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0) == 1) {
                setMMTitle(R.string.jwe);
                i16 = 1;
            } else {
                setMMTitle(R.string.jx3);
            }
            setBackBtn(new qb(this));
            i17 = i16;
        }
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.TextStatusLikeListActivity);
        aVar.Rd(this, "TextStatusLikeListActivity");
        aVar.ae(this, 4, 28809);
        aVar.Wd(this, "status_notif_page_source", Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(y44.j.class);
        set.add(z1.class);
        set.add(y44.m.class);
        y44.f fVar = y44.j.f429756g;
        if (fVar.a(this) > 1) {
            set.add(wm.u.class);
            set.add(qe.class);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", "superImportUIComponents: pageCnt=" + fVar.a(this), null);
    }
}
