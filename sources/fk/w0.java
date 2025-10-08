package fk;

import android.webkit.ValueCallback;
import com.eclipsesource.mmv8.V8;
import com.eclipsesource.mmv8.V8Value;

/* loaded from: classes8.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f230158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f230159f;

    public w0(q0 q0Var, String str, ValueCallback valueCallback) {
        this.f230159f = q0Var;
        this.f230157d = str;
        this.f230158e = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        V8Value object = this.f230159f.e().getObject(this.f230157d);
        if (object == null) {
            object = V8.getUndefined();
        }
        this.f230158e.onReceiveValue(object);
    }
}
