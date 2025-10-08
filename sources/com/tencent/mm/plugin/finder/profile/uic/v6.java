package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes.dex */
public final class v6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(lb lbVar) {
        super(0);
        this.f117407d = lbVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f117407d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
    }
}
