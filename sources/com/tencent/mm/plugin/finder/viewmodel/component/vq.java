package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class vq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yq f128129d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq(yq yqVar) {
        super(0);
        this.f128129d = yqVar;
    }

    @Override // di5.a
    public Object invoke() {
        yq yqVar = this.f128129d;
        AppCompatActivity activity = yqVar.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.setNavigationbarColor(yqVar.f128414g);
        }
        return oh5.f0.f319900a;
    }
}
