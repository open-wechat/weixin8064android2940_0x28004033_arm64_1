package n23;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f308367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f308368e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, String str) {
        super(1);
        this.f308367d = tVar;
        this.f308368e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String stackTraceStr = (String) obj;
        kotlin.jvm.internal.o.g(stackTraceStr, "stackTraceStr");
        m2.e("MagicBrushServerMgr", "clientMgr lost: ".concat(stackTraceStr), null);
        y33.i.Lb(y33.j.f429387e, "magicbrush", "remoteException-IMBClientMgr", stackTraceStr, null, 0.0f, 24, null);
        this.f308367d.d(this.f308368e);
        return f0.f319900a;
    }
}
