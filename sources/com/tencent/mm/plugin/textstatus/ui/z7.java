package com.tencent.mm.plugin.textstatus.ui;

import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f164482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f164483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f164484f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164485g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(ComponentActivity componentActivity, RecordConfigProvider recordConfigProvider, TextStatusEditActivity textStatusEditActivity, Continuation continuation) {
        super(2, continuation);
        this.f164483e = componentActivity;
        this.f164484f = recordConfigProvider;
        this.f164485g = textStatusEditActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z7(this.f164483e, this.f164484f, this.f164485g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f164482d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e80.w0 w0Var = (e80.w0) bv4.n0.c(e80.w0.class);
            this.f164482d = 1;
            obj = ((d80.d2) w0Var).aa(this.f164483e, this.f164484f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        e80.g1 g1Var = (e80.g1) obj;
        if (g1Var.f219659b == -1 && g1Var.f219660c == 0) {
            TextStatusEditActivity textStatusEditActivity = this.f164485g;
            RecordMediaReportInfo recordMediaReportInfo = g1Var.f219663f;
            if (recordMediaReportInfo != null) {
                z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
                AppCompatActivity context = textStatusEditActivity.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
                if (h2Var != null) {
                    Object objB = recordMediaReportInfo.b("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", new Long(0L));
                    kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
                    h2Var.f219133o = ((Number) objB).longValue();
                    h2Var.f219139r = ((Number) recordMediaReportInfo.b("KEY_MEDIA_SOURCE_INT", new Integer(0))).intValue() + 1;
                }
            }
            e80.f1 f1VarA = g1Var.a();
            h7 h7Var = TextStatusEditActivity.f163629p2;
            textStatusEditActivity.getClass();
            if (f1VarA != null) {
                e80.h1 h1Var = e80.h1.f219668d;
                e80.h1 h1Var2 = f1VarA.f219647a;
                boolean z16 = h1Var2 == h1Var;
                String str = f1VarA.f219649c;
                String str2 = f1VarA.f219648b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "[handleCaptureResult]isVideo:%s,thumbPath:%s,filePath:%s", Boolean.valueOf(h1Var2 == h1Var), z16 ? str : str2, str2);
                textStatusEditActivity.M6();
                k7 k7VarU6 = textStatusEditActivity.U6();
                AppCompatActivity context2 = textStatusEditActivity.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                k7VarU6.b();
                n54.e.b(k7VarU6.f164107a);
                k7VarU6.f164112f = false;
                if (h1Var2 == h1Var) {
                    k7VarU6.f164110d = 2;
                    k7VarU6.f164108b = str2;
                    k7VarU6.f164109c = str;
                    k7VarU6.f164113g = f1VarA.f219650d;
                } else {
                    k7VarU6.f164110d = 1;
                    k7VarU6.f164108b = str2;
                    k7VarU6.f164111e = true;
                }
                long jL = com.tencent.mm.vfs.w6.l(k7VarU6.f164108b);
                k7VarU6.f164116j = jL;
                k7VarU6.f164114h = jL;
                k7VarU6.f164115i = rj.k.e(k7VarU6.f164108b);
                k7VarU6.a(context2);
                textStatusEditActivity.k7(str2, h1Var2 == h1Var ? 2 : 1);
                textStatusEditActivity.H7();
                textStatusEditActivity.M7();
                textStatusEditActivity.I7();
                ((m64.d) d05.z.f207384a.a(textStatusEditActivity).a(m64.d.class)).f302897h = true;
            }
        }
        return oh5.f0.f319900a;
    }
}
