package uc2;

import android.content.res.Resources;
import md2.y4;
import oh5.f0;
import org.json.JSONException;
import zd2.k5;
import zd2.l5;
import zd2.q5;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f372099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f372100e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(k5 k5Var, r rVar) {
        super(3);
        this.f372099d = k5Var;
        this.f372100e = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException, Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String verifyId = (String) obj2;
        String url = (String) obj3;
        kotlin.jvm.internal.o.g(verifyId, "verifyId");
        kotlin.jvm.internal.o.g(url, "url");
        r rVar = this.f372100e;
        k5 k5Var = this.f372099d;
        if (zBooleanValue) {
            k5Var.getClass();
            k5Var.f443887c = verifyId;
            k5Var.f443888d = url;
            r.s1(rVar, k5Var);
        } else {
            y4.f304305a.e(k5Var.f443886b);
            ((q5) rVar.P0(q5.class)).f444026n.postValue(l5.f443934a);
        }
        return f0.f319900a;
    }
}
