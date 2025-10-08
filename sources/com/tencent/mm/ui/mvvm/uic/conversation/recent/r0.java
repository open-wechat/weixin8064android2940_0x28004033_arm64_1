package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public class r0 extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f196186d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f196186d = oh5.h.a(new q0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.r(getActivity(), new o0(this));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.l3(getActivity(), p0.f196176d);
    }
}
