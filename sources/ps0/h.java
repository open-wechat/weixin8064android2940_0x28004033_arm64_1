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
public final class h extends vh5.l implements p {

    /* renamed from: d */
    public Object f330443d;

    /* renamed from: e */
    public Object f330444e;

    /* renamed from: f */
    public int f330445f;

    /* renamed from: g */
    public final /* synthetic */ Context f330446g;

    /* renamed from: h */
    public final /* synthetic */ Intent f330447h;

    /* renamed from: i */
    public final /* synthetic */ i f330448i;

    /* renamed from: m */
    public final /* synthetic */ String f330449m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, Intent intent, i iVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f330446g = context;
        this.f330447h = intent;
        this.f330448i = iVar;
        this.f330449m = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f330446g, this.f330447h, this.f330448i, this.f330449m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FlutterPageStyle flutterPageStyle;
        p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330445f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var2 = new p1(((s0) ((y) n0.c(y.class))).ma(), "mj_template", p0.f327427d);
            List listDa = ((hr2.e) ((ir2.g) n0.c(ir2.g.class))).da();
            r rVar = this.f330448i.f330450d;
            kotlin.jvm.internal.o.d(rVar);
            p1Var2.a(c0.i(new at0.m(), rVar));
            p1Var2.a(listDa);
            FlutterPageStyle flutterPageStyle2 = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
            flutterPageStyle2.f64121e = -1;
            flutterPageStyle2.a(FlutterActivityLaunchConfigs.BackgroundMode.opaque);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("RecMusicId", this.f330449m);
            linkedHashMap.put("EventTopicId", "");
            linkedHashMap.put("PriorityTplId", "");
            this.f330443d = p1Var2;
            this.f330444e = flutterPageStyle2;
            this.f330445f = 1;
            if (p1Var2.n("/", linkedHashMap, this) == aVar) {
                return aVar;
            }
            flutterPageStyle = flutterPageStyle2;
            p1Var = p1Var2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                m2.j("MicroMsg.PluginMJTemplate", "launchTemplateSquareWithMusicId", null);
                return f0.f319900a;
            }
            FlutterPageStyle flutterPageStyle3 = (FlutterPageStyle) this.f330444e;
            p1 p1Var3 = (p1) this.f330443d;
            ResultKt.throwOnFailure(obj);
            flutterPageStyle = flutterPageStyle3;
            p1Var = p1Var3;
        }
        Context context = this.f330446g;
        Bundle extras = this.f330447h.getExtras();
        this.f330443d = null;
        this.f330444e = null;
        this.f330445f = 2;
        if (p1.u(p1Var, context, flutterPageStyle, null, null, extras, this, 12, null) == aVar) {
            return aVar;
        }
        m2.j("MicroMsg.PluginMJTemplate", "launchTemplateSquareWithMusicId", null);
        return f0.f319900a;
    }
}
