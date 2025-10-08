package com.tencent.mm.feature.openmsg.uic;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import ra1.w0;

/* loaded from: classes6.dex */
public final class z extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f63439d;

    /* renamed from: e, reason: collision with root package name */
    public w0 f63440e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f63439d = oh5.h.a(new y(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.OpenMsgByOtherAppUIC", "onActivityResult requestCode:" + i16 + " resultCode:" + i17, null);
        if (i16 == 2) {
            bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
            AppCompatActivity activity = getActivity();
            ((as.a) vVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.h(activity, i16, i17, intent, true, R.string.brq, R.string.brr, 17);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new x(this));
        }
    }
}
