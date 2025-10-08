package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.Metadata;
import wq4.d24;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderLiveShareProductUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes.dex */
public final class FinderLiveShareProductUI extends MMFinderUI {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f120945q = 0;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dce;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(2097280);
        getWindow().addFlags(67108864);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
        getWindow().setSoftInputMode(51);
        tw4.f.c(this, o8.f121880a);
        d24 d24Var = new d24();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_share_params");
        if (byteArrayExtra == null) {
            d24Var = null;
        } else {
            try {
                d24Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (d24Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShareProductUI", "open product share, appId = " + d24Var.getString(0) + ", entranceGMsgId = " + d24Var.getString(7) + ", productId = " + d24Var.getString(1) + ", ecSource = " + d24Var.getString(4) + ", token = " + d24Var.getString(5) + ", finderUsername = " + d24Var.getString(6), null);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 0, true);
            i1Var.O1 = false;
            i1Var.L1 = true;
            i1Var.U1 = false;
            ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
            com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            mVar.ga(context, i1Var, 2, null, new v8(d24Var, i1Var));
            i1Var.f198461i = new r8(i1Var, this);
            i1Var.f198463m = new s8(this, d24Var);
            u8 u8Var = new u8(this, d24Var, i1Var);
            i1Var.f198469q = u8Var;
            i1Var.f198475t = u8Var;
            i1Var.f198453d = new q8(this);
            i1Var.u();
        }
        findViewById(R.id.asv).setOnClickListener(new n8(this));
    }
}
