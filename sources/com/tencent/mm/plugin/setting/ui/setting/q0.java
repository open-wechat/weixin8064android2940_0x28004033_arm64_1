package com.tencent.mm.plugin.setting.ui.setting;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class q0 implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f151921a;

    public q0(kotlin.jvm.internal.h0 h0Var) {
        this.f151921a = h0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream os5) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(os5, "os");
        try {
            os5.write((byte[]) this.f151921a.f292782d);
            ai5.b.a(os5, null);
        } finally {
        }
    }
}
