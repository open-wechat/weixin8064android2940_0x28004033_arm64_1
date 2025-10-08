package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class je extends UIComponent implements pp2.i6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 2 || intent == null) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.v4.f97129a.X(intent);
        tw4.u7.i(getContext(), getContext().getResources().getString(R.string.f46528yf), R.raw.toast_ok);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
