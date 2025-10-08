package o51;

import com.tencent.live2.jsplugin.V2TXJSAdapterError;
import java.util.Map;

/* loaded from: classes10.dex */
public class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f316580a;

    /* renamed from: b, reason: collision with root package name */
    public final String f316581b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f316582c;

    public k1() {
        this.f316580a = 0;
        this.f316581b = "Success";
        this.f316582c = null;
    }

    public k1(int i16, String str) {
        this.f316580a = 0;
        this.f316581b = "Success";
        this.f316582c = null;
        this.f316580a = i16;
        this.f316581b = str;
    }

    public k1(V2TXJSAdapterError v2TXJSAdapterError) {
        this.f316580a = 0;
        this.f316581b = "Success";
        this.f316582c = null;
        this.f316580a = v2TXJSAdapterError.errorCode;
        this.f316581b = v2TXJSAdapterError.errorInfo;
        this.f316582c = v2TXJSAdapterError.resultMap;
    }
}
