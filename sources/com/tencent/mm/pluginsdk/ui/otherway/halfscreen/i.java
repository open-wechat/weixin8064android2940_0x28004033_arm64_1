package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import ob3.m;

/* loaded from: classes.dex */
public final class i extends ob3.a implements m {

    /* renamed from: d, reason: collision with root package name */
    public final String f180529d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f180530e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f180529d = "MicroMsg.BaseBottomSheetOpenWayEnhance";
        this.f180530e = oh5.h.a(new h(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.f45364ea2;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new g(this));
        }
    }
}
