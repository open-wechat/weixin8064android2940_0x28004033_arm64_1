package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.nz;

/* loaded from: classes2.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f96713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(Context context) {
        super(1);
        this.f96713d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Context activity = this.f96713d;
        kotlin.jvm.internal.o.f(activity, "$activity");
        nz nzVar = (nz) d05.z.f207384a.a((AppCompatActivity) activity).e(nz.class);
        if (nzVar != null) {
            nzVar.f127234f = false;
        }
        return oh5.f0.f319900a;
    }
}
