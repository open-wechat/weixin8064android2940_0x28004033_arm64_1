package xy;

import android.content.Context;
import com.tencent.mm.storage.d3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f428264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f428265e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f428266f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f428267g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, i iVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f428265e = context;
        this.f428266f = iVar;
        this.f428267g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f428265e, this.f428266f, this.f428267g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f428264d;
        i iVar = this.f428266f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yy.n nVar = yy.n.f440374a;
            Context context = this.f428265e;
            g gVar = iVar.f428268d;
            String str = gVar.f428263b;
            if (str == null) {
                str = "";
            }
            String str2 = gVar.f428262a;
            String str3 = str2 == null ? "" : str2;
            String str4 = this.f428267g;
            this.f428264d = 1;
            obj = nVar.a(context, str, str3, str4, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        String str5 = (String) lVar.f319908e;
        if (zBooleanValue) {
            iVar.c(d3.A4(str5));
        } else {
            iVar.a();
        }
        return f0.f319900a;
    }
}
