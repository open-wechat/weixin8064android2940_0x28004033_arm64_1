package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import android.text.format.DateFormat;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.Metadata;
import wq4.kt2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSettingProtectUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes9.dex */
public final class FinderSettingProtectUI extends MMFinderUI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f121103t = 0;

    /* renamed from: q, reason: collision with root package name */
    public qp2.f f121104q;

    /* renamed from: r, reason: collision with root package name */
    public String f121105r = "";

    /* renamed from: s, reason: collision with root package name */
    public final og f121106s = new og(this);

    public final void T6() {
        kt2 kt2Var;
        if (!j42.r.g()) {
            ((TextView) findViewById(R.id.t4y)).setText(getString(R.string.nr5));
            ((TextView) findViewById(R.id.t4p)).setText(getString(R.string.f47879nr2));
            Button button = (Button) findViewById(R.id.t4o);
            button.setText(getString(R.string.f46479x2));
            button.setTextColor(button.getContext().getColor(R.color.f35675io));
            button.setBackgroundResource(R.drawable.f37860jk);
            return;
        }
        ((TextView) findViewById(R.id.t4y)).setText(getString(R.string.nqx));
        TextView textView = (TextView) findViewById(R.id.t4p);
        Object[] objArr = new Object[1];
        String string = getContext().getString(R.string.fcl);
        long j16 = 1000;
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, bVar.A(), false, 2, null);
        objArr[0] = DateFormat.format(string, j16 * ((bVarT == null || (kt2Var = (kt2) bVarT.D0().getCustom(52)) == null) ? 0L : kt2Var.getLong(0)));
        textView.setText(getString(R.string.f47880nr3, objArr));
        Button button2 = (Button) findViewById(R.id.t4o);
        button2.setText(getString(R.string.nqv));
        com.tencent.mm.ui.sj.b(button2);
        button2.setTextColor(button2.getContext().getColor(R.color.aax));
        button2.setBackgroundResource(R.drawable.f37871jy);
    }

    public final void U6() {
        qp2.f fVar = this.f121104q;
        if (fVar != null) {
            fVar.b();
        }
        qp2.c cVar = qp2.f.f338740d;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qp2.f fVarA = qp2.c.a(cVar, context, getContext().getString(R.string.f46576zq), 0L, null, 8, null);
        this.f121104q = fVarA;
        fVarA.a();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45149e75;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f121105r = stringExtra;
        if (stringExtra.length() == 0) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f121105r = np2.c.e(context);
        }
        T6();
        setMMTitle("");
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(getResources().getColor(R.color.f35332c, null));
        getController().q0(getContext().getResources().getColor(R.color.f35332c, null));
        hideActionbarLine();
        findViewById(R.id.t4o).setOnClickListener(new pg(this));
        setBackBtn(new qg(this));
    }
}
