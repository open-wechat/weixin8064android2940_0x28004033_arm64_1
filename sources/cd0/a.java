package cd0;

import di5.l;
import io.flutter.Log;
import kotlin.Result;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes11.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f22929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22930e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, String str) {
        super(1);
        this.f22929d = cVar;
        this.f22930e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Result) obj).getValue();
        this.f22929d.getClass();
        Log.i("MicroMsg.FlutterNavigatorPlugin", "onNewRoute: " + this.f22930e + " end");
        return f0.f319900a;
    }
}
