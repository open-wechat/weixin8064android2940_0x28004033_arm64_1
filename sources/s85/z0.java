package s85;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.view.TextureRegistry;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;

/* loaded from: classes12.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f354026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f354027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f354028f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(boolean z16, Context context, Continuation continuation) {
        super(2, continuation);
        this.f354027e = z16;
        this.f354028f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f354027e, this.f354028f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f354026d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (s1.f353989n != null) {
                ad4.b.f2556a.E1();
            }
            s1.f353982d.Lc();
            bd0.p1 p1Var = s1.f353985g;
            if (p1Var != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                this.f354026d = 1;
                if (p1Var.n("full_screen", linkedHashMap, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                m2.j("MicroMsg.VoIPMP.Launcher", "launch page ", null);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        TextureRegistry textureRegistry = s1.f353987i;
        if (textureRegistry != null) {
            s1.f353982d.l().E0(textureRegistry);
        }
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64121e = -1;
        flutterPageStyle.a(FlutterActivityLaunchConfigs.BackgroundMode.opaque);
        flutterPageStyle.f64128o = false;
        if (this.f354027e) {
            s1 s1Var = s1.f353982d;
            s1Var.l().A = false;
            s1Var.l().z0(13);
            Bundle bundle = new Bundle();
            if (((dz0.d2) ((w6) ((f5) bv4.n0.c(f5.class))).f217474p0).hb()) {
                bundle.putBoolean("EXTRA_VOIP_FROM_FINDER", true);
            }
            bd0.p1 p1Var2 = s1.f353985g;
            if (p1Var2 != null) {
                Context context = this.f354028f;
                this.f354026d = 2;
                if (bd0.p1.u(p1Var2, context, flutterPageStyle, VideoActivity.class, null, bundle, this, 8, null) == aVar) {
                    return aVar;
                }
            }
        }
        m2.j("MicroMsg.VoIPMP.Launcher", "launch page ", null);
        return oh5.f0.f319900a;
    }
}
