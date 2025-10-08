package us0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import js0.g8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.g5;
import zj0.o0;

/* loaded from: classes4.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f375340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375341e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, Continuation continuation) {
        super(2, continuation);
        this.f375341e = maasFakeVideoPlayUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f375341e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f375340d;
        MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = this.f375341e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity context = maasFakeVideoPlayUIC.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((f0) zVar.a((AppCompatActivity) context).a(f0.class)).f375288f) {
                o0 o0Var = (o0) n0.c(o0.class);
                String str = maasFakeVideoPlayUIC.f65716h;
                this.f375340d = 1;
                if (((g8) o0Var).aa(str, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        g5.x(g5.f299614a, false, false, 3, null);
        y0.e(maasFakeVideoPlayUIC.f65714f, null, 1, null);
        return oh5.f0.f319900a;
    }
}
