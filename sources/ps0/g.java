package ps0;

import a10.s0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import at0.r;
import b10.y;
import bd0.p1;
import bv4.n0;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import ph5.p0;

/* loaded from: classes12.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d */
    public Object f330436d;

    /* renamed from: e */
    public Object f330437e;

    /* renamed from: f */
    public int f330438f;

    /* renamed from: g */
    public final /* synthetic */ Context f330439g;

    /* renamed from: h */
    public final /* synthetic */ Intent f330440h;

    /* renamed from: i */
    public final /* synthetic */ i f330441i;

    /* renamed from: m */
    public final /* synthetic */ long f330442m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, Intent intent, i iVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f330439g = context;
        this.f330440h = intent;
        this.f330441i = iVar;
        this.f330442m = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f330439g, this.f330440h, this.f330441i, this.f330442m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p1 p1Var;
        String str;
        FlutterPageStyle flutterPageStyle;
        p1 p1Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330438f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var3 = new p1(((s0) ((y) n0.c(y.class))).ma(), "mj_template", p0.f327427d);
            List listDa = ((hr2.e) ((ir2.g) n0.c(ir2.g.class))).da();
            r rVar = this.f330441i.f330450d;
            kotlin.jvm.internal.o.d(rVar);
            p1Var3.a(c0.i(new at0.m(), rVar));
            p1Var3.a(listDa);
            FlutterPageStyle flutterPageStyle2 = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
            flutterPageStyle2.f64121e = -1;
            flutterPageStyle2.a(FlutterActivityLaunchConfigs.BackgroundMode.opaque);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long j16 = this.f330442m;
            if (j16 == 0) {
                p1Var = p1Var3;
                str = "";
            } else {
                if (j16 == 0) {
                    str = "0";
                } else if (j16 > 0) {
                    str = Long.toString(j16, 10);
                } else {
                    char[] cArr = new char[64];
                    p1Var = p1Var3;
                    long j17 = (j16 >>> 1) / 5;
                    long j18 = 10;
                    char cForDigit = Character.forDigit((int) (j16 - (j17 * j18)), 10);
                    int i17 = 63;
                    cArr[63] = cForDigit;
                    for (long j19 = 0; j17 > j19; j19 = 0) {
                        i17--;
                        cArr[i17] = Character.forDigit((int) (j17 % j18), 10);
                        j17 /= j18;
                    }
                    str = new String(cArr, i17, 64 - i17);
                }
                p1Var = p1Var3;
            }
            linkedHashMap.put("EventTopicId", str);
            linkedHashMap.put("PriorityTplId", "");
            linkedHashMap.put("RecMusicId", "");
            p1 p1Var4 = p1Var;
            this.f330436d = p1Var4;
            this.f330437e = flutterPageStyle2;
            this.f330438f = 1;
            if (p1Var4.n("/", linkedHashMap, this) == aVar) {
                return aVar;
            }
            flutterPageStyle = flutterPageStyle2;
            p1Var2 = p1Var4;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                m2.j("MicroMsg.PluginMJTemplate", "launchTemplateSquare", null);
                return f0.f319900a;
            }
            FlutterPageStyle flutterPageStyle3 = (FlutterPageStyle) this.f330437e;
            p1 p1Var5 = (p1) this.f330436d;
            ResultKt.throwOnFailure(obj);
            flutterPageStyle = flutterPageStyle3;
            p1Var2 = p1Var5;
        }
        Context context = this.f330439g;
        Bundle extras = this.f330440h.getExtras();
        this.f330436d = null;
        this.f330437e = null;
        this.f330438f = 2;
        if (p1.u(p1Var2, context, flutterPageStyle, null, null, extras, this, 12, null) == aVar) {
            return aVar;
        }
        m2.j("MicroMsg.PluginMJTemplate", "launchTemplateSquare", null);
        return f0.f319900a;
    }
}
