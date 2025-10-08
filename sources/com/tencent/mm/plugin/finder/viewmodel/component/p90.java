package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes6.dex */
public final class p90 extends UIComponent implements pp2.na {

    /* renamed from: d */
    public yb0.o2 f127363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p90(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        yb0.o2 o2Var = this.f127363d;
        if (o2Var != null) {
            Activity context = getContext();
            com.tencent.mm.plugin.webview.modeltools.r rVar = (com.tencent.mm.plugin.webview.modeltools.r) o2Var;
            if (rVar.f173288f == null && i16 == 201) {
                rVar.f(context, i16, i17, intent);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        yb0.o2 o2Var = this.f127363d;
        if (o2Var != null) {
            ((com.tencent.mm.plugin.webview.modeltools.r) o2Var).g(getContext(), i16, permissions, grantResults);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p90(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
