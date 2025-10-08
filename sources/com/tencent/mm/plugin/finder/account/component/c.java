package com.tencent.mm.plugin.finder.account.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.v1;
import pp2.r4;

/* loaded from: classes.dex */
public final class c extends UIComponent implements r4 {

    /* renamed from: d, reason: collision with root package name */
    public v1 f95994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        v1 v1Var = new v1(getContext());
        v1Var.j(R.layout.adb);
        v1Var.f198624o = true;
        v1Var.f198618f.findViewById(R.id.ea7).setOnClickListener(new b(v1Var));
        this.f95994d = v1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
