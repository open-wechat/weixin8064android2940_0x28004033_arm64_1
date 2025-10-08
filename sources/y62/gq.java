package y62;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class gq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f430758e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.h f430759f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq(er erVar, ViewGroup viewGroup, qb2.h hVar) {
        super(0);
        this.f430757d = erVar;
        this.f430758e = viewGroup;
        this.f430759f = hVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        Context context = this.f430758e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        er.N3(this.f430757d, context, this.f430759f);
        return oh5.f0.f319900a;
    }
}
