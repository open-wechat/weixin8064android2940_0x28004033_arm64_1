package sb5;

import android.util.Log;
import di5.p;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes11.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f354647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f354648e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Throwable th6, Continuation continuation) {
        super(2, continuation);
        this.f354647d = fVar;
        this.f354648e = th6;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f354647d, this.f354648e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strA;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String stackTraceString = Log.getStackTraceString(this.f354648e);
        o.f(stackTraceString, "getStackTraceString(...)");
        f fVar = this.f354647d;
        fVar.getClass();
        fVar.f354650b = stackTraceString;
        String str = fVar.f354650b;
        fVar.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            Charset charsetForName = Charset.forName("iso-8859-1");
            o.f(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            o.f(bytes, "getBytes(...)");
            messageDigest.update(bytes, 0, str.length());
            byte[] bArrDigest = messageDigest.digest();
            o.f(bArrDigest, "digest(...)");
            strA = fVar.a(bArrDigest);
        } catch (Throwable unused) {
            strA = "";
        }
        fVar.getClass();
        fVar.f354652d = strA;
        return f0.f319900a;
    }
}
