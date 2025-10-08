package cf1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bd0.p1;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f23393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f23394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f23395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p1 f23396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f23397h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FlutterPageStyle f23398i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Long f23399m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Bundle bundle, a0 a0Var, p1 p1Var, Context context, FlutterPageStyle flutterPageStyle, Long l16, Continuation continuation) {
        super(2, continuation);
        this.f23394e = bundle;
        this.f23395f = a0Var;
        this.f23396g = p1Var;
        this.f23397h = context;
        this.f23398i = flutterPageStyle;
        this.f23399m = l16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f23394e, this.f23395f, this.f23396g, this.f23397h, this.f23398i, this.f23399m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23393d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Bundle bundle = this.f23394e;
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            bundle2.putString("session_id", this.f23395f.f23300e);
            p1 p1Var = this.f23396g;
            Context context = this.f23397h;
            FlutterPageStyle flutterPageStyle = this.f23398i;
            jf1.a aVar2 = a0.f23297i;
            Long l16 = this.f23399m;
            this.f23393d = 1;
            obj = p1Var.d(context, flutterPageStyle, BizAudioFlutterActivity.class, l16, bundle2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Intent intent = (Intent) obj;
        if (intent != null) {
            Context context2 = this.f23397h;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/audio/BizAudioRouter$showBizStyle$3", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/audio/BizAudioRouter$showBizStyle$3", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
