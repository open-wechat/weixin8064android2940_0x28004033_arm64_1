package fk;

import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Function;
import com.eclipsesource.mmv8.V8Object;
import com.eclipsesource.mmv8.utils.V8ObjectUtils;
import java.util.List;

/* loaded from: classes8.dex */
public class o2 implements JavaCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f230058a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w2 f230059b;

    public o2(w2 w2Var, q0 q0Var) {
        this.f230059b = w2Var;
        this.f230058a = q0Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) throws InterruptedException {
        V8Array v8ArrayNewV8Array;
        int iD = 0;
        if (v8Array.length() < 1 || v8Array.getType(0) != 7) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.J2V8.V8DirectApiTimer", "setTimeout parameters invalid length:%d type[0]:%d", Integer.valueOf(v8Array.length()), Integer.valueOf(v8Array.getType(0)));
            return null;
        }
        V8Function v8Function = (V8Function) v8Array.getObject(0);
        if (v8Array.length() > 1) {
            if (v8Array.getType(1) == 1) {
                iD = v8Array.getInteger(1);
            } else if (v8Array.getType(1) == 2) {
                iD = (int) v8Array.getDouble(1);
            } else {
                if (v8Array.getType(1) != 4) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.J2V8.V8DirectApiTimer", "setTimeout parameters[1] type:%d", Integer.valueOf(v8Array.getType(1)));
                    return null;
                }
                iD = w2.d(v8Array.getString(1), Integer.MIN_VALUE);
                if (iD == Integer.MIN_VALUE) {
                    return null;
                }
            }
        }
        int length = v8Array.length();
        q0 q0Var = this.f230058a;
        if (length > 2) {
            List<? super Object> list = V8ObjectUtils.toList(v8Array);
            v8ArrayNewV8Array = V8ObjectUtils.toV8Array(q0Var.e(), (List<? extends Object>) list.subList(1, list.size()));
        } else {
            v8ArrayNewV8Array = q0Var.e().newV8Array();
        }
        V8Array v8Array2 = v8ArrayNewV8Array;
        w2 w2Var = this.f230059b;
        int i16 = w2Var.f230160b + 1;
        w2Var.f230160b = i16;
        v2 v2Var = q0Var.f230072b instanceof h ? new v2(w2Var, q0Var, i16, v8Function, v8Array2, false, iD) : new t2(w2Var, q0Var, i16, v8Function, v8Array2, false, iD);
        v2Var.e();
        w2Var.f230161c.put(w2Var.f230160b, v2Var);
        return Integer.valueOf(w2Var.f230160b);
    }
}
