package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes2.dex */
public final class i9 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97998a;

    public i9(c75.s0 s0Var) {
        this.f97998a = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        Context context = this.f97998a.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        return fk2.x1.f230685a.b(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3(), null);
    }
}
