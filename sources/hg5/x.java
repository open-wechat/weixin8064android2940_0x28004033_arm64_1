package hg5;

import android.webkit.ValueCallback;
import gg5.w3;

/* loaded from: classes6.dex */
public class x implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f261561a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f261562b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f261563c;

    public x(y yVar, String str, ValueCallback valueCallback) {
        this.f261563c = yVar;
        this.f261561a = str;
        this.f261562b = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        y yVar = this.f261563c;
        w3.f(yVar.m(), "readFile onReceiveValue: " + num);
        com.tencent.xweb.g.a(this.f261561a);
        y.v(yVar);
        yVar.G(this.f261562b, num.intValue());
    }
}
