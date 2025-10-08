package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ov extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public Runnable f127325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOWN_GET_POST_QUALITY_TIPS_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) objM).booleanValue();
        c0Var.f292771d = zBooleanValue;
        if (zBooleanValue) {
            return;
        }
        com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
        ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.f99854e, getActivity(), new mv(c0Var, this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f127325d != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostQualityUIC", "showBottomSheet onResume", null);
            Runnable runnable = this.f127325d;
            kotlin.jvm.internal.o.d(runnable);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(runnable, 0L);
        }
    }
}
