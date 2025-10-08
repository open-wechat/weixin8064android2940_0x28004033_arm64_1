package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class g6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(lb lbVar) {
        super(0);
        this.f116810d = lbVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f116810d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return (LinearLayout) ((oh5.n) ((i0) d05.z.f207384a.a(activity).a(i0.class)).f116887h).getValue();
    }
}
