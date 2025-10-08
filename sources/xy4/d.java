package xy4;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.i0;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yy4.h f428407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f428408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h3 f428409f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(yy4.h hVar, h0 h0Var, h3 h3Var, Continuation continuation) {
        super(2, continuation);
        this.f428407d = hVar;
        this.f428408e = h0Var;
        this.f428409f = h3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f428407d, this.f428408e, this.f428409f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yy4.h hVar = this.f428407d;
        String strSubstring = hVar.f440607g;
        if (strSubstring != null) {
            if (i0.m(strSubstring, "hd", false, 2, null)) {
                str = hVar.f440607g;
            } else {
                str = hVar.f440607g + "hd";
            }
            strSubstring = str;
            if (w6.l(strSubstring) == 0) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
        }
        h3 h3Var = this.f428409f;
        this.f428408e.f292782d = x.H(strSubstring, ((r) h3Var).f428445i.getWidth(), ((r) h3Var).f428445i.getHeight());
        return f0.f319900a;
    }
}
