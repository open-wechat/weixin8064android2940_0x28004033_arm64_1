package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/BindGuardianUI;", "Lcom/tencent/mm/ui/MMActivity;", "Ll44/g0;", "<init>", "()V", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class BindGuardianUI extends MMActivity implements l44.g0 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f162927i = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f162928e = oh5.h.a(new w0(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f162929f = oh5.h.a(new x0(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f162930g = oh5.h.a(new g1(this));

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f162931h = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();

    public static final void K6(BindGuardianUI bindGuardianUI, String str) {
        TextView textView = (TextView) bindGuardianUI.findViewById(R.id.dhj);
        textView.setVisibility(0);
        if (str == null) {
            str = bindGuardianUI.getString(R.string.f46361tn);
            kotlin.jvm.internal.o.f(str, "getString(...)");
        }
        textView.setText(str);
    }

    public final void L6(boolean z16) {
        Intent intent = new Intent();
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.f193826b & (-65));
        intent.putExtra("list_type", 1);
        intent.putExtra("titile", getString(R.string.f49087jr2));
        intent.putExtra("show_too_many_member", false);
        intent.putExtra("without_openim", true);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
        ArrayList arrayList = new ArrayList();
        arrayList.add(nt0.w1.s());
        com.tencent.mm.storage.d3 d3Var = this.f162931h;
        if (d3Var != null) {
            arrayList.add(d3Var.h1());
        }
        intent.putExtra("block_contact", ph5.n0.e0(arrayList, ",", null, null, 0, null, d1.f163067d, 30, null));
        oq4.l.v(this, ".ui.contact.SelectContactUI", intent, z16 ? 102 : 101);
    }

    public final void M6() {
        if (this.f162931h == null) {
            Button button = (Button) ((oh5.n) this.f162928e).getValue();
            button.setVisibility(0);
            button.setOnClickListener(new h1(this));
        } else if (nt0.b2.X()) {
            Button button2 = (Button) ((oh5.n) this.f162929f).getValue();
            button2.setVisibility(0);
            button2.setOnClickListener(new i1(this));
        } else {
            Button button3 = (Button) ((oh5.n) this.f162930g).getValue();
            button3.setVisibility(0);
            button3.setOnClickListener(new k1(button3, this));
        }
        if (this.f162931h == null) {
            ((TextView) findViewById(R.id.f40666cu2)).setText(R.string.jrb);
            ((LinearLayout) findViewById(R.id.aiu)).setVisibility(8);
            ((TextView) findViewById(R.id.o3_)).setVisibility(8);
            return;
        }
        TextView textView = (TextView) findViewById(R.id.f40666cu2);
        Object[] objArr = new Object[1];
        com.tencent.mm.storage.d3 d3Var = this.f162931h;
        objArr[0] = d3Var != null ? d3Var.l2() : null;
        textView.setText(getString(R.string.f49088jr3, objArr));
        ((LinearLayout) findViewById(R.id.aiu)).setVisibility(0);
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        ImageView imageView = (ImageView) findViewById(R.id.gvg);
        com.tencent.mm.storage.d3 d3Var2 = this.f162931h;
        ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView, d3Var2 != null ? d3Var2.h1() : null);
        TextView textView2 = (TextView) findViewById(R.id.gvj);
        com.tencent.mm.storage.d3 d3Var3 = this.f162931h;
        textView2.setText(d3Var3 != null ? d3Var3.l2() : null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cy9;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if ((i16 == 101 || i16 == 102) && i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            if (stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(this, "", getContext().getString(R.string.ggd), true, false, null);
            r3VarP.show();
            ((TextView) findViewById(R.id.dhj)).setVisibility(8);
            kotlin.jvm.internal.o.d(stringExtra);
            int i18 = i16 != 101 ? 1 : 0;
            com.tencent.mm.storage.d3 d3Var = this.f162931h;
            ma5.g gVarJ = new m44.e1(stringExtra, i18, d3Var != null ? d3Var.h1() : null).j();
            gVarJ.m(this);
            gVarJ.s(new a1(r3VarP, this, stringExtra, i16));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        View viewFindViewById = findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        sj.b((TextView) viewFindViewById);
        setBackBtn(new b1(this));
        M6();
        ((l44.a0) bv4.n0.c(l44.a0.class)).Cc(this);
    }

    @Override // l44.g0
    public void onDataChanged() {
        this.f162931h = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
        ah0.v.V(new c1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((l44.a0) bv4.n0.c(l44.a0.class)).Bc(this);
        super.onDestroy();
    }
}
