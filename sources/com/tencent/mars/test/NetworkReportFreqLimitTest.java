package com.tencent.mars.test;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.plugin.report.service.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b#\u0010$J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\"\u0010\u001d\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\"\u0010 \u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019\u00a8\u0006%"}, d2 = {"Lcom/tencent/mars/test/NetworkReportFreqLimitTest;", "Landroid/app/Activity;", "Landroid/view/View$OnClickListener;", "Landroid/os/Bundle;", "savedInstanceState", "Loh5/f0;", "onCreate", "Landroid/view/View;", "view", "onClick", "onKVReport", "onIDKeyReprot", "Landroid/widget/EditText;", "et_kv_id", "Landroid/widget/EditText;", "getEt_kv_id", "()Landroid/widget/EditText;", "setEt_kv_id", "(Landroid/widget/EditText;)V", "Landroid/widget/Button;", "bt_kv", "Landroid/widget/Button;", "getBt_kv", "()Landroid/widget/Button;", "setBt_kv", "(Landroid/widget/Button;)V", "et_id", "getEt_id", "setEt_id", "et_key", "getEt_key", "setEt_key", "bt_id", "getBt_id", "setBt_id", "<init>", "()V", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class NetworkReportFreqLimitTest extends HellActivity implements View.OnClickListener {
    public Button bt_id;
    public Button bt_kv;
    public EditText et_id;
    public EditText et_key;
    public EditText et_kv_id;

    public final Button getBt_id() {
        Button button = this.bt_id;
        if (button != null) {
            return button;
        }
        o.o("bt_id");
        throw null;
    }

    public final Button getBt_kv() {
        Button button = this.bt_kv;
        if (button != null) {
            return button;
        }
        o.o("bt_kv");
        throw null;
    }

    public final EditText getEt_id() {
        EditText editText = this.et_id;
        if (editText != null) {
            return editText;
        }
        o.o("et_id");
        throw null;
    }

    public final EditText getEt_key() {
        EditText editText = this.et_key;
        if (editText != null) {
            return editText;
        }
        o.o("et_key");
        throw null;
    }

    public final EditText getEt_kv_id() {
        EditText editText = this.et_kv_id;
        if (editText != null) {
            return editText;
        }
        o.o("et_kv_id");
        throw null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f41894tb4) {
            onKVReport();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.t9n) {
            onIDKeyReprot();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.eax);
        View viewFindViewById = findViewById(R.id.f41895tb5);
        o.f(viewFindViewById, "findViewById(...)");
        setEt_kv_id((EditText) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.f41894tb4);
        o.f(viewFindViewById2, "findViewById(...)");
        setBt_kv((Button) viewFindViewById2);
        getBt_kv().setOnClickListener(this);
        View viewFindViewById3 = findViewById(R.id.h7x);
        o.f(viewFindViewById3, "findViewById(...)");
        setEt_id((EditText) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.f41886tb1);
        o.f(viewFindViewById4, "findViewById(...)");
        setEt_key((EditText) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.t9n);
        o.f(viewFindViewById5, "findViewById(...)");
        setBt_id((Button) viewFindViewById5);
        getBt_id().setOnClickListener(this);
    }

    public final void onIDKeyReprot() {
        String string = getEt_id().getText().toString();
        String string2 = getEt_key().getText().toString();
        for (int i16 = 0; i16 < 11; i16++) {
            g0.INSTANCE.idkeyStat(Long.parseLong(string), Long.parseLong(string2), 1L, true);
        }
    }

    public final void onKVReport() {
        String string = getEt_kv_id().getText().toString();
        for (int i16 = 0; i16 < 11; i16++) {
            g0.INSTANCE.e(Integer.parseInt(string), "1,1", true, true);
        }
    }

    public final void setBt_id(Button button) {
        o.g(button, "<set-?>");
        this.bt_id = button;
    }

    public final void setBt_kv(Button button) {
        o.g(button, "<set-?>");
        this.bt_kv = button;
    }

    public final void setEt_id(EditText editText) {
        o.g(editText, "<set-?>");
        this.et_id = editText;
    }

    public final void setEt_key(EditText editText) {
        o.g(editText, "<set-?>");
        this.et_key = editText;
    }

    public final void setEt_kv_id(EditText editText) {
        o.g(editText, "<set-?>");
        this.et_kv_id = editText;
    }
}
