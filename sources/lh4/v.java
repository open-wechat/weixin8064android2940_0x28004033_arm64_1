package lh4;

import android.webkit.ValueCallback;
import com.tencent.mapsdk.rastercore.tools.IO;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class v implements jh4.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f298235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298236e;

    public v(y yVar, String str) {
        this.f298235d = yVar;
        this.f298236e = str;
    }

    @Override // jh4.r
    public int J() {
        return com.tencent.mm.plugin.webview.webcompt.a.b(this.f298235d.N0());
    }

    @Override // jh4.r
    public void N(String func, String message) {
        kotlin.jvm.internal.o.g(func, "func");
        kotlin.jvm.internal.o.g(message, "message");
    }

    @Override // jh4.r
    public int R() throws IOException {
        u3 u3VarR0 = this.f298235d.R0(this.f298236e, false);
        int iB = com.tencent.mm.plugin.webview.webcompt.a.b(u3VarR0);
        IO.safeClose((Closeable) u3VarR0);
        return iB;
    }

    @Override // jh4.r
    public String getLocalData(String key) {
        y yVar = this.f298235d;
        kotlin.jvm.internal.o.g(key, "key");
        try {
            k kVar = y.I;
            String strS = y.K.s(this.f298236e + '-' + key, "");
            String str = yVar.C;
            return strS;
        } catch (Exception e16) {
            m2.n(yVar.C, e16, "getLocalData:".concat(key), new Object[0]);
            return null;
        }
    }

    @Override // jh4.r
    public gj4.h s() {
        return new u();
    }

    @Override // jh4.r
    public void setLocalData(String key, String data) {
        y yVar = this.f298235d;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(data, "data");
        try {
            k kVar = y.I;
            ((r4) y.K.i()).A(this.f298236e + '-' + key, data);
            String str = yVar.C;
        } catch (Exception e16) {
            m2.n(yVar.C, e16, "setLocalData:" + key + ", " + data, new Object[0]);
        }
    }

    @Override // jh4.c
    public void u(String eventType, String event, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(event, "event");
        this.f298235d.u(eventType, event, valueCallback);
    }

    @Override // jh4.r
    public boolean y(int i16, String cgiUrl) {
        kotlin.jvm.internal.o.g(cgiUrl, "cgiUrl");
        return false;
    }
}
