package fk;

import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Function;
import com.eclipsesource.mmv8.V8ScriptException;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f229995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f229997f;

    public g3(l3 l3Var, q0 q0Var, String str) {
        this.f229997f = l3Var;
        this.f229995d = q0Var;
        this.f229996e = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String str = this.f229996e;
        l3 l3Var = this.f229997f;
        l3Var.getClass();
        q0 q0Var = this.f229995d;
        if (q0Var.e().getType("onmessage") != 7) {
            return;
        }
        try {
            V8Function v8Function = (V8Function) q0Var.e().get("onmessage");
            V8Array v8ArrayNewV8Array = q0Var.e().newV8Array();
            v8ArrayNewV8Array.push(str);
            v8Function.call(q0Var.e().getGlobalObject(), v8ArrayNewV8Array);
            v8Function.release();
            v8ArrayNewV8Array.release();
        } catch (V8ScriptException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.V8EngineWorkerManager", e16, "hy: js exception in worker!", new Object[0]);
            l3Var.g(q0Var, e16.getMessage(), e16.getJSStackTrace());
        }
    }
}
