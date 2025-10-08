package ek;

import com.tencent.mm.appbrand.commonjni.BatchRequestWxaFileDescriptorsResponse;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes8.dex */
public interface a {
    void a();

    void c(String str);

    boolean d();

    void f(int i16, int i17, int i18);

    String g(int i16, long j16, long j17, long j18);

    ByteBuffer h(String str);

    boolean j(String str, String str2);

    BatchRequestWxaFileDescriptorsResponse k(String[] strArr, Map map);

    String[] n();

    void o(int i16);

    void reportKV(int i16, String str);

    String u(String str, String str2, String str3, int i16, boolean z16, int i17, int i18);

    ByteBuffer w(String str);

    String x(String str);

    void z(int i16, String str);
}
