package fk;

import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class a2 implements JavaVoidCallback {

    /* renamed from: a */
    public final /* synthetic */ c2 f229944a;

    public a2(c2 c2Var) {
        this.f229944a = c2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaVoidCallback
    public void invoke(V8Object v8Object, V8Array v8Array) {
        String string = v8Array.toString();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.J2V8_Console", string, null);
        c2 c2Var = this.f229944a;
        c2Var.e(6, "MicroMsg.J2V8_Console", string);
        c2Var.getClass();
    }
}
