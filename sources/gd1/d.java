package gd1;

import android.content.Context;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f237537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dd1.b0 f237538e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Handler handler, dd1.b0 b0Var) {
        super(0);
        this.f237537d = handler;
        this.f237538e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.AppBrandThumbExoCompositeMediaPlayerProvider", "provide, AppBrandThumbMediaPlayer", null);
        f fVar = q.N;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q qVarB = f.b(fVar, context, this.f237537d.getLooper(), false, this.f237538e, 4, null);
        if (qVarB != null) {
            return qVarB;
        }
        m2.j("MicroMsg.AppBrandThumbExoCompositeMediaPlayerProvider", "provide, SystemMediaPlayer", null);
        return new m71.d0();
    }
}
