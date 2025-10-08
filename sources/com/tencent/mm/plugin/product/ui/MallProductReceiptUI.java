package com.tencent.mm.plugin.product.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.AutoCompleteTextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.d85;

/* loaded from: classes8.dex */
public class MallProductReceiptUI extends MallBaseUI {

    /* renamed from: g, reason: collision with root package name */
    public nf3.j f144401g;

    /* renamed from: f, reason: collision with root package name */
    public nf3.k f144400f = null;

    /* renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f144402h = null;

    /* renamed from: i, reason: collision with root package name */
    public e0 f144403i = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.caf;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.grt);
        addTextOptionMenu(0, getString(R.string.f46412v5), new f0(this));
        this.f144402h = (AutoCompleteTextView) findViewById(R.id.j_t);
        d85 d85VarH = this.f144401g.h();
        if (d85VarH != null && !x8.K0(d85VarH.f397221e)) {
            this.f144402h.setText(d85VarH.f397221e);
        }
        AutoCompleteTextView autoCompleteTextView = this.f144402h;
        autoCompleteTextView.setSelection(autoCompleteTextView.getText().length());
        e0 e0Var = new e0(this);
        this.f144403i = e0Var;
        this.f144402h.setAdapter(e0Var);
        this.f144402h.setOnItemClickListener(new g0(this));
        View.inflate(getContext(), R.layout.cac, null).setOnClickListener(new h0(this));
    }

    @Override // com.tencent.mm.plugin.product.ui.MallBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f144400f = mf3.e.aa().fa();
        this.f144401g = mf3.e.aa().da();
        initView();
    }
}
