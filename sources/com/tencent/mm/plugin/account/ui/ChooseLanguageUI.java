package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/account/ui/ChooseLanguageUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes.dex */
public final class ChooseLanguageUI extends VASActivity {

    /* renamed from: g, reason: collision with root package name */
    public int f69023g;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f69021e = oh5.h.a(new v0(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f69022f = oh5.h.a(new q0(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f69024h = oh5.h.a(new r0(this));

    public final CustomOptionPickNew L6() {
        Object value = ((oh5.n) this.f69021e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (CustomOptionPickNew) value;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dpj;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        L6().getView().setBackgroundColor(getContext().getResources().getColor(R.color.aaw));
        L6().setOptionsArray((String[]) vz0.z.f387278c.values().toArray(new String[0]));
        L6().addView(L6().getView(), new FrameLayout.LayoutParams(-1, -2));
        CustomOptionPickNew customOptionPickNewL6 = L6();
        oh5.g gVar = this.f69024h;
        customOptionPickNewL6.c(((Number) ((oh5.n) gVar).getValue()).intValue());
        this.f69023g = ((Number) ((oh5.n) gVar).getValue()).intValue();
        L6().setOnValueChangedListener(new s0(this));
        Object value = ((oh5.n) this.f69022f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeButton) value).setOnClickListener(new u0(this));
    }
}
