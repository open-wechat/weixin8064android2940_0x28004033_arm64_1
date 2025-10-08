package vj2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import pp2.f5;
import wq4.nl2;
import wq4.sw0;
import zo.q0;

/* loaded from: classes2.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f383477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f383478e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f383479f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f383478e = str;
        this.f383479f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f383478e, this.f383479f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        sw0 sw0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f383477d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                f5 f5Var = (f5) n0.c(f5.class);
                String finderNickName = this.f383478e;
                String eventName = this.f383479f;
                ((w6) f5Var).getClass();
                kotlin.jvm.internal.o.g(finderNickName, "finderNickName");
                kotlin.jvm.internal.o.g(eventName, "eventName");
                q0 q0Var = new q0(null, finderNickName, eventName);
                this.f383477d = 1;
                obj = ch0.h.a(q0Var, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LinkedList list = ((nl2) obj).getList(2);
            if (list == null || (sw0Var = (sw0) ph5.n0.X(list)) == null) {
                return null;
            }
            if (sw0Var.getInteger(12) != 1) {
                return sw0Var;
            }
            return null;
        } catch (ch0.j e16) {
            m2.e("MicroMsg.TemplateEventInfoReqCgi", "getEventTopicInfo error >> " + e16, null);
            return null;
        }
    }
}
