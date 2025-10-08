package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(lb lbVar) {
        super(0);
        this.f116910d = lbVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f116910d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return (WeImageView) ((i0) d05.z.f207384a.a(activity).a(i0.class)).f116888i.getValue();
    }
}
