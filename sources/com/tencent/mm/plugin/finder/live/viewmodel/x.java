package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class x extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(Intent intent) throws JSONException, Resources.NotFoundException {
        if ((intent != null ? intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) : 0) == 6) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.plugin.finder.live.view.t1 t1VarC3 = ((u) d05.z.f207384a.a(activity).a(u.class)).C3();
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", true);
            t1VarC3.statusChange(aj0.b.Z1, bundle);
            Intent intent2 = getContext().getIntent();
            if (intent2 != null) {
                intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) throws JSONException, Resources.NotFoundException {
        super.onNewIntent(intent);
        B3(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException, Resources.NotFoundException {
        B3(getContext().getIntent());
    }
}
