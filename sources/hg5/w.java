package hg5;

import android.webkit.ValueCallback;
import gg5.w3;

/* loaded from: classes6.dex */
public class w implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f261558a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f261559b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f261560c;

    public w(y yVar, String str, ValueCallback valueCallback) {
        this.f261560c = yVar;
        this.f261558a = str;
        this.f261559b = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        y yVar = this.f261560c;
        w3.f(yVar.m(), "readFile onReceiveValue: " + num);
        com.tencent.xweb.g.a(this.f261558a);
        y.v(yVar);
        yVar.G(this.f261559b, num.intValue());
    }
}
