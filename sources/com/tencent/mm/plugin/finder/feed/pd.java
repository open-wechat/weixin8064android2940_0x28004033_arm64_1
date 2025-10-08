package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class pd extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getIntent().getIntExtra("finder_jump_type", 0) == 1) {
            try {
                String stringExtra = getIntent().getStringExtra("finder_jump_data");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                String str = stringExtra;
                md mdVar = md.f101499a;
                md.f101502d = new od(this);
                boolean booleanExtra = getIntent().getBooleanExtra("is_from_app_brand", false);
                pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                if (f5Var != null) {
                    ((dz0.w6) f5Var).rg(getActivity(), str, md.f101500b, md.f101501c, booleanExtra);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(d05.o.TAG, e16, "reserveChannelsLive exception", new Object[0]);
                md mdVar2 = md.f101499a;
                md.f101501c.a(-1);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        md.f101499a.a();
    }
}
