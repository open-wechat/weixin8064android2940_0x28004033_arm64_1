package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.base.MMClearEditText;

/* loaded from: classes6.dex */
public final class wb extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f152156d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f152157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f152157e = oh5.h.a(new vb(this));
    }

    public final hl.n2 I3() {
        return (hl.n2) ((oh5.n) this.f152157e).getValue();
    }

    public final void J3(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            I3().b().setVisibility(8);
        } else {
            I3().b().setVisibility(0);
            I3().b().setText(str);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eb9;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setActionbarColor(getColor(R.color.aaw));
        }
        BaseMvvmActivity baseMvvmActivityC33 = C3();
        if (baseMvvmActivityC33 != null) {
            baseMvvmActivityC33.setBackBtn(new sb(this), R.raw.xmark_regular);
        }
        Object objL = rg0.j1.u().d().l(7, null);
        Integer num = objL instanceof Integer ? (Integer) objL : null;
        this.f152156d = (num == null || (num.intValue() & 2) == 0) ? false : true;
        hl.n2 n2VarI3 = I3();
        if (n2VarI3.f262819b == null) {
            n2VarI3.f262819b = (TextView) n2VarI3.f262818a.findViewById(R.id.st9);
        }
        n2VarI3.f262819b.setText(getString(this.f152156d ? R.string.f48820o72 : R.string.o6w));
        MMClearEditText mMClearEditTextA = I3().a();
        mMClearEditTextA.requestFocus();
        mMClearEditTextA.clearFocus();
        mMClearEditTextA.setText(getIntent().getStringExtra("change_bind_email"));
        mMClearEditTextA.addTextChangedListener(new tb(this));
        I3().c().setOnClickListener(new ub(this));
    }
}
