package com.tencent.mm.plugin.textstatus.ui;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@tw4.a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusTransparentActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes7.dex */
public final class TextStatusTransparentActivity extends MMActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f163762h = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f163763e = oh5.h.a(new kf(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f163764f = oh5.h.a(new lf(this));

    /* renamed from: g, reason: collision with root package name */
    public String f163765g = "ACTION_SHOW_DISABLE_TIPS_DIALOG";

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        ResultReceiver resultReceiver = (ResultReceiver) ((oh5.n) this.f163763e).getValue();
        if (resultReceiver != null) {
            resultReceiver.send(0, null);
        }
        if (kotlin.jvm.internal.o.b(this.f163765g, "ACTION_SHOW_DISABLE_TIPS_DIALOG")) {
            f64.o oVar = f64.o.f226133a;
            Object value = ((oh5.n) this.f163764f).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            oVar.e((s44.d1) value, 7L);
        }
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        String stringExtra = getIntent().getStringExtra("INTENT_KEY_ACTION");
        if (stringExtra == null) {
            stringExtra = "ACTION_SHOW_DISABLE_TIPS_DIALOG";
        }
        this.f163765g = stringExtra;
        if (!kotlin.jvm.internal.o.b(stringExtra, "ACTION_SHOW_DISABLE_TIPS_DIALOG")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TextStatus.TextStatusTransparentActivity", "onCreate: action error :%s", this.f163765g);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
        r1Var.g(getString(R.string.jvb));
        r1Var.a(true);
        r1Var.l(new mf(this));
        r1Var.e(new nf(this));
        r1Var.o();
    }
}
