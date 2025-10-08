package qb2;

import android.content.Context;
import com.tencent.mm.R;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes3.dex */
public final class i4 implements pp2.xa {

    /* renamed from: d */
    public final Context f334470d;

    /* renamed from: e */
    public final tb2.e f334471e;

    /* renamed from: f */
    public String f334472f;

    /* renamed from: g */
    public boolean f334473g;

    public i4(Context context, tb2.e buContext) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f334470d = context;
        this.f334471e = buContext;
        this.f334472f = "";
        this.f334473g = true;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBlackResultCa", "onModifyResult black: " + this.f334473g + " userName: " + this.f334472f + " :" + ret.getInteger(1), null);
        int integer = ret.getInteger(1);
        Context context = this.f334470d;
        if (integer != 0) {
            String string = this.f334473g ? context.getResources().getString(R.string.e7h) : context.getResources().getString(R.string.e7w);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.g(context, string);
        } else {
            ((zd2.v0) this.f334471e.a(zd2.v0.class)).G5.put(this.f334472f, Boolean.valueOf(this.f334473g));
            String string2 = this.f334473g ? context.getResources().getString(R.string.e7g) : context.getResources().getString(R.string.e7v);
            kotlin.jvm.internal.o.d(string2);
            tw4.u7.h(context, string2);
        }
    }
}
