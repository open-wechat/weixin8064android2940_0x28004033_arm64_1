package l91;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;

/* loaded from: classes8.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f296782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f296783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, String str) {
        super(0);
        this.f296782d = cVar;
        this.f296783e = str;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f296783e;
        c cVar = this.f296782d;
        try {
            Intent intent = new Intent(cVar.f296785a, Class.forName(str));
            Context context = cVar.f296785a;
            oh5.g gVar = cVar.f296791g;
            boolean zBindService = context.bindService(intent, (e) ((n) gVar).getValue(), 64);
            m2.j("MicroMsg.AppBrand.AppBrandPreLoadingLogic", "startAppBrandProgress: bind " + str + " ret = " + zBindService, null);
            c.f296784h = !zBindService ? null : (e) ((n) gVar).getValue();
        } catch (SecurityException e16) {
            m2.e("MicroMsg.AppBrand.AppBrandPreLoadingLogic", "startAppBrandProgress: ", e16);
            c.f296784h = null;
            h.f296797a.a(cVar.f296790f);
        }
        return f0.f319900a;
    }
}
