package com.tencent.mm.plugin.setting.ui.setting;

import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class y1 implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f152207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f152208b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152209c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f152210d;

    public y1(kotlin.jvm.internal.h0 h0Var, String str, ColorfulSelfQRCodeUI colorfulSelfQRCodeUI, di5.a aVar) {
        this.f152207a = h0Var;
        this.f152208b = str;
        this.f152209c = colorfulSelfQRCodeUI;
        this.f152210d = aVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream outputStream) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (outputStream != null) {
            kotlin.jvm.internal.h0 h0Var = this.f152207a;
            String str = this.f152208b;
            ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f152209c;
            di5.a aVar = this.f152210d;
            try {
                outputStream.write((byte[]) h0Var.f292782d);
                ((rd5.t0) rd5.t0.f344539d).B(new x1(aVar));
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                AppCompatActivity context = colorfulSelfQRCodeUI.getContext();
                ((i70.e) oVar).getClass();
                mt4.c.f(str, context);
                ai5.b.a(outputStream, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(outputStream, th6);
                    throw th7;
                }
            }
        }
    }
}
