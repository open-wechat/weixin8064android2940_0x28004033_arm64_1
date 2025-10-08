package sb5;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a */
    public final Object f354649a;

    /* renamed from: b */
    public String f354650b = "";

    /* renamed from: c */
    public final Bundle f354651c = new Bundle();

    /* renamed from: d */
    public String f354652d = "";

    public f(Object obj) {
        this.f354649a = obj;
        kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new e(this, new Throwable("DetectTrace"), null), 2, null);
    }

    public final String a(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder();
        for (byte b16 : bArr) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b16)}, 1));
            o.f(str, "format(...)");
            sb6.append(str);
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final String b() {
        StringBuilder sb6 = new StringBuilder();
        Object obj = this.f354649a;
        o.d(obj);
        sb6.append(i0.a(obj.getClass()).g());
        sb6.append('_');
        sb6.append(obj.hashCode());
        return sb6.toString();
    }

    public String toString() {
        return "eventName: " + b() + " currentKey:  \n traceString: " + this.f354650b + " traceId: " + this.f354652d;
    }
}
