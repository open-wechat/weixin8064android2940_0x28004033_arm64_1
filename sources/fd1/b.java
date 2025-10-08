package fd1;

import android.content.Context;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dd1.b0;
import gd1.f;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import m71.d0;

/* loaded from: classes8.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f227863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f227864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Handler handler, b0 b0Var) {
        super(0);
        this.f227863d = handler;
        this.f227864e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.AppBrandSysExoCompositeMediaPlayerProvider", "provide, AppBrandThumbMediaPlayer", null);
        f fVar = gd1.q.N;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        gd1.q qVarB = f.b(fVar, context, this.f227863d.getLooper(), false, this.f227864e, 4, null);
        if (qVarB != null) {
            return qVarB;
        }
        m2.j("MicroMsg.AppBrandSysExoCompositeMediaPlayerProvider", "provide, SystemMediaPlayer", null);
        return new d0();
    }
}
