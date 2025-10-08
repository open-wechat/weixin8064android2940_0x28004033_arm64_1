package fk;

import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;
import com.tencent.mm.plugin.appbrand.n9;
import com.tencent.mm.plugin.appbrand.p9;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes8.dex */
public class a3 implements JavaVoidCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f229945a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f229946b;

    public a3(l3 l3Var, int i16) {
        this.f229946b = l3Var;
        this.f229945a = i16;
    }

    @Override // com.eclipsesource.mmv8.JavaVoidCallback
    public void invoke(V8Object v8Object, V8Array v8Array) {
        t8 t8Var;
        if (v8Array.length() < 1 || v8Array.getType(0) != 4) {
            return;
        }
        m3 m3Var = this.f229946b.f230035c;
        String string = v8Array.getString(0);
        n9 n9Var = ((p9) m3Var).f81276a;
        if (n9Var.f81079j.get()) {
            t8Var = null;
        } else {
            t8Var = n9Var.f81070a;
            Objects.requireNonNull(t8Var);
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = t8Var != null ? t8Var.getF139120e() : null;
        int i16 = this.f229945a;
        if (f139120e == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandWorkerContainer", "onWorkerMessage(appId:%s, id:%d, msg:%s), mService.getJsRuntime() is null", n9Var.f81074e, Integer.valueOf(i16), string);
        } else {
            f139120e.evaluateJavascript(String.format(Locale.ENGLISH, "typeof WeixinWorker.workerMsgHandler !== 'undefined' && WeixinWorker.workerMsgHandler(%d, %s);", Integer.valueOf(i16), string), null);
        }
    }
}
