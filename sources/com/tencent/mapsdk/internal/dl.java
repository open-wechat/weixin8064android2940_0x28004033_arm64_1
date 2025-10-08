package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetMethod;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.components.protocol.service.net.annotation.NetFileResolver;
import com.tencent.mapsdk.core.components.protocol.service.net.annotation.NetHead;
import com.tencent.mapsdk.core.components.protocol.service.net.annotation.NetJceResolver;
import com.tencent.mapsdk.core.components.protocol.service.net.annotation.NetJsonResolver;
import com.tencent.mapsdk.core.components.protocol.service.net.annotation.NetRequest;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.cn;
import com.tencent.mapsdk.internal.cn.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class dl<R extends cn.a> implements cn<R> {

    /* renamed from: a */
    public boolean f30639a = false;

    /* renamed from: b */
    public boolean f30640b = true;

    /* renamed from: c */
    public boolean f30641c = true;

    /* renamed from: d */
    private volatile R f30642d;

    /* renamed from: e */
    private Map<String, String> f30643e;

    /* renamed from: com.tencent.mapsdk.internal.dl$1 */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f30644a;

        static {
            int[] iArr = new int[NetMethod.values().length];
            f30644a = iArr;
            try {
                iArr[NetMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30644a[NetMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class a {

        /* renamed from: a */
        String f30645a;

        /* renamed from: b */
        String f30646b;

        /* renamed from: c */
        String f30647c;

        /* renamed from: d */
        String f30648d;

        /* renamed from: e */
        String[] f30649e;

        /* renamed from: f */
        HashMap<String, String> f30650f;

        /* renamed from: g */
        String f30651g;

        /* renamed from: h */
        String f30652h;

        /* renamed from: i */
        int f30653i;

        /* renamed from: j */
        boolean f30654j;

        /* renamed from: k */
        NetMethod f30655k;

        /* renamed from: l */
        ed f30656l;

        /* renamed from: m */
        int[] f30657m;

        private a() {
        }

        public /* synthetic */ a(byte b16) {
            this();
        }

        public final String toString() {
            return "RequestEntity{service='" + this.f30645a + "', request='" + this.f30646b + "', method=" + this.f30655k + ", heads=" + this.f30650f + ", authority=" + this.f30648d + ", queryKeys=" + Arrays.toString(this.f30649e) + ", constQuery='" + this.f30651g + "', useAgent='" + this.f30652h + "', resolver='" + this.f30656l + "', retry=" + this.f30653i + ", useExtraQuery=" + this.f30654j + "\nurl='" + this.f30647c + "'}";
        }
    }

    public class b implements InvocationHandler {

        /* renamed from: b */
        private Class<? extends dl> f30659b;

        public b(Class<? extends dl> cls) {
            this.f30659b = cls;
        }

        private a a(Method method) {
            String string;
            a aVar = new a((byte) 0);
            NetJceResolver netJceResolver = (NetJceResolver) method.getAnnotation(NetJceResolver.class);
            NetFileResolver netFileResolver = (NetFileResolver) method.getAnnotation(NetFileResolver.class);
            NetJsonResolver netJsonResolver = (NetJsonResolver) method.getAnnotation(NetJsonResolver.class);
            NetRequest netRequest = (NetRequest) method.getAnnotation(NetRequest.class);
            if (netJceResolver != null) {
                aVar.f30656l = new eb(netJceResolver.inJce(), netJceResolver.outJce());
                aVar.f30657m = netJceResolver.queryRange();
            } else if (netFileResolver != null) {
                aVar.f30656l = new ea(netFileResolver.outFile());
                aVar.f30657m = netFileResolver.queryRange();
            } else if (netJsonResolver != null) {
                aVar.f30656l = new ec(netJsonResolver.outModel());
                aVar.f30657m = netJsonResolver.queryRange();
            }
            if (netRequest != null) {
                aVar.f30645a = this.f30659b.getSimpleName();
                aVar.f30655k = netRequest.method();
                aVar.f30646b = method.getName();
                aVar.f30648d = netRequest.authority();
                aVar.f30652h = netRequest.userAgent();
                aVar.f30649e = netRequest.queryKeys();
                aVar.f30653i = netRequest.retry();
                aVar.f30654j = netRequest.useExtraQuery();
                NetHead netHeadHead = netRequest.head();
                String[] strArrKeys = netHeadHead.keys();
                String[] strArrValues = netHeadHead.values();
                if (strArrKeys.length > 0 && strArrKeys.length == strArrValues.length) {
                    aVar.f30650f = new HashMap<>();
                    for (int i16 = 0; i16 < strArrKeys.length; i16++) {
                        aVar.f30650f.put(strArrKeys[i16], strArrValues[i16]);
                    }
                }
                StringBuilder sb6 = new StringBuilder();
                dl dlVar = dl.this;
                String strJ = aVar.f30648d;
                StringBuilder sb7 = new StringBuilder();
                if (hr.a(strJ)) {
                    strJ = dlVar.j();
                }
                if (TextUtils.isEmpty(strJ)) {
                    string = null;
                } else {
                    String strK = dlVar.k();
                    if (!TextUtils.isEmpty(strK)) {
                        sb7.append(strK);
                        sb7.append("://");
                    }
                    sb7.append(strJ);
                    string = sb7.toString();
                }
                if (!TextUtils.isEmpty(string)) {
                    sb6.append(string);
                }
                String strPath = netRequest.path();
                if (strPath.length() != 0) {
                    sb6.append("/");
                    sb6.append(strPath);
                }
                aVar.f30651g = netRequest.constQuery();
                aVar.f30647c = sb6.toString();
            }
            return aVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String string;
            a aVar = new a((byte) 0);
            NetJceResolver netJceResolver = (NetJceResolver) method.getAnnotation(NetJceResolver.class);
            NetFileResolver netFileResolver = (NetFileResolver) method.getAnnotation(NetFileResolver.class);
            NetJsonResolver netJsonResolver = (NetJsonResolver) method.getAnnotation(NetJsonResolver.class);
            NetRequest netRequest = (NetRequest) method.getAnnotation(NetRequest.class);
            if (netJceResolver != null) {
                aVar.f30656l = new eb(netJceResolver.inJce(), netJceResolver.outJce());
                aVar.f30657m = netJceResolver.queryRange();
            } else if (netFileResolver != null) {
                aVar.f30656l = new ea(netFileResolver.outFile());
                aVar.f30657m = netFileResolver.queryRange();
            } else if (netJsonResolver != null) {
                aVar.f30656l = new ec(netJsonResolver.outModel());
                aVar.f30657m = netJsonResolver.queryRange();
            }
            if (netRequest != null) {
                aVar.f30645a = this.f30659b.getSimpleName();
                aVar.f30655k = netRequest.method();
                aVar.f30646b = method.getName();
                aVar.f30648d = netRequest.authority();
                aVar.f30652h = netRequest.userAgent();
                aVar.f30649e = netRequest.queryKeys();
                aVar.f30653i = netRequest.retry();
                aVar.f30654j = netRequest.useExtraQuery();
                NetHead netHeadHead = netRequest.head();
                String[] strArrKeys = netHeadHead.keys();
                String[] strArrValues = netHeadHead.values();
                if (strArrKeys.length > 0 && strArrKeys.length == strArrValues.length) {
                    aVar.f30650f = new HashMap<>();
                    for (int i16 = 0; i16 < strArrKeys.length; i16++) {
                        aVar.f30650f.put(strArrKeys[i16], strArrValues[i16]);
                    }
                }
                StringBuilder sb6 = new StringBuilder();
                dl dlVar = dl.this;
                String strJ = aVar.f30648d;
                StringBuilder sb7 = new StringBuilder();
                if (hr.a(strJ)) {
                    strJ = dlVar.j();
                }
                if (TextUtils.isEmpty(strJ)) {
                    string = null;
                } else {
                    String strK = dlVar.k();
                    if (!TextUtils.isEmpty(strK)) {
                        sb7.append(strK);
                        sb7.append("://");
                    }
                    sb7.append(strJ);
                    string = sb7.toString();
                }
                if (!TextUtils.isEmpty(string)) {
                    sb6.append(string);
                }
                String strPath = netRequest.path();
                if (strPath.length() != 0) {
                    sb6.append("/");
                    sb6.append(strPath);
                }
                aVar.f30651g = netRequest.constQuery();
                aVar.f30647c = sb6.toString();
            }
            dl dlVar2 = dl.this;
            if (!dlVar2.f30641c) {
                LogUtil.d(kx.f31645h, "The Service[" + this.f30659b.getSimpleName() + "] is block!!  Please check the ServiceProtocol for corrected, or contact the Tencent MapSdk Office to enable it. ");
                if (aVar.f30655k == NetMethod.URL) {
                    return "";
                }
                return null;
            }
            if (aVar.f30655k != NetMethod.URL) {
                ed edVar = aVar.f30656l;
                if (edVar == null) {
                    return dlVar2.a(aVar, objArr);
                }
                return aVar.f30656l.a(dl.this.a(aVar, edVar.a(aVar.f30657m, objArr)));
            }
            String str = aVar.f30647c;
            String strB = dlVar2.b(aVar, objArr);
            if (strB.length() != 0) {
                str = str + "?" + strB;
            }
            aVar.f30647c = str;
            LogUtil.c(kx.f31645h, aVar.toString());
            return str;
        }
    }

    private R l() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            if (actualTypeArguments.length > 0) {
                Type type = actualTypeArguments[0];
                if (type instanceof Class) {
                    Class<?> cls = (Class) type;
                    ClassLoader classLoader = cls.getClassLoader();
                    Class<?>[] interfaces = new Class[1];
                    if (cls.isInterface()) {
                        interfaces[0] = cls;
                    } else {
                        interfaces = cls.getInterfaces();
                    }
                    return (R) Proxy.newProxyInstance(classLoader, interfaces, new b(getClass()));
                }
            }
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.cn
    public final boolean c() {
        return this.f30640b;
    }

    @Override // com.tencent.mapsdk.internal.cn
    public final boolean d() {
        return this.f30639a;
    }

    @Override // com.tencent.mapsdk.internal.cn
    public final boolean e() {
        return this.f30641c;
    }

    @Override // com.tencent.mapsdk.internal.cn
    public String g() {
        return null;
    }

    @Override // com.tencent.mapsdk.internal.cn
    public final String h() {
        return null;
    }

    @Override // com.tencent.mapsdk.internal.cn
    public final R i() {
        if (this.f30642d != null) {
            return this.f30642d;
        }
        this.f30642d = (R) l();
        return this.f30642d;
    }

    public final String j() {
        return this.f30639a ? g() : f();
    }

    public final String k() {
        return this.f30640b ? "https" : "http";
    }

    @Override // com.tencent.mapsdk.internal.cn
    public final void a(Map<String, String> map) {
        Map<String, String> map2 = this.f30643e;
        if (map2 != null) {
            map2.putAll(map);
        } else {
            this.f30643e = map;
        }
    }

    @Override // com.tencent.mapsdk.internal.cm.a
    public final void b(boolean z16) {
        this.f30639a = z16;
    }

    @Override // com.tencent.mapsdk.internal.cm.a
    public final void c(boolean z16) {
        this.f30640b = z16;
    }

    private String b() {
        StringBuilder sb6 = new StringBuilder();
        String strJ = j();
        if (TextUtils.isEmpty(strJ)) {
            return null;
        }
        String strK = k();
        if (!TextUtils.isEmpty(strK)) {
            sb6.append(strK);
            sb6.append("://");
        }
        sb6.append(strJ);
        return sb6.toString();
    }

    @Override // com.tencent.mapsdk.internal.cm.a
    public final void a(boolean z16) {
        this.f30641c = z16;
    }

    private String a(String str) {
        StringBuilder sb6 = new StringBuilder();
        if (hr.a(str)) {
            str = j();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strK = k();
        if (!TextUtils.isEmpty(strK)) {
            sb6.append(strK);
            sb6.append("://");
        }
        sb6.append(str);
        return sb6.toString();
    }

    public String b(a aVar, Object... objArr) {
        Map<String, String> map;
        String[] strArr = aVar.f30649e;
        StringBuilder sb6 = new StringBuilder();
        if (strArr != null && objArr != null && strArr.length <= objArr.length) {
            for (String str : strArr) {
                sb6.append(str);
                sb6.append("=%s&");
            }
        }
        String str2 = aVar.f30651g;
        if (!TextUtils.isEmpty(str2)) {
            for (String str3 : str2.split("&")) {
                String[] strArrSplit = str3.split("=");
                if (strArrSplit.length == 2) {
                    sb6.append(strArrSplit[0]);
                    sb6.append("=");
                    sb6.append(strArrSplit[1]);
                    sb6.append("&");
                }
            }
        }
        if (aVar.f30654j && (map = this.f30643e) != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : this.f30643e.entrySet()) {
                sb6.append(entry.getKey());
                sb6.append("=");
                sb6.append(entry.getValue());
                sb6.append("&");
            }
        }
        int iLastIndexOf = sb6.lastIndexOf("&");
        if (iLastIndexOf >= 0 && iLastIndexOf == sb6.length() - 1) {
            sb6.deleteCharAt(iLastIndexOf);
        }
        return String.format(sb6.toString(), objArr);
    }

    public final NetResponse a(a aVar, Object... objArr) {
        if (aVar == null) {
            return null;
        }
        String str = aVar.f30647c;
        try {
            String strB = b(aVar, objArr);
            if (!TextUtils.isEmpty(strB)) {
                str = str + "?" + strB;
            }
            aVar.f30647c = str;
            LogUtil.c(kx.f31645h, aVar.toString());
            int i16 = AnonymousClass1.f30644a[aVar.f30655k.ordinal()];
            if (i16 == 1) {
                return NetManager.getInstance().builder().forceHttps(false).userAgent(aVar.f30652h).url(str).retryNum(aVar.f30653i).header(aVar.f30650f).doGet();
            }
            if (i16 != 2) {
                return null;
            }
            byte[] bArr = new byte[0];
            if (objArr.length > 0) {
                int length = objArr.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length) {
                        break;
                    }
                    Object obj = objArr[i17];
                    if (obj instanceof byte[]) {
                        bArr = (byte[]) obj;
                        break;
                    }
                    i17++;
                }
            }
            return NetManager.getInstance().builder().userAgent(aVar.f30652h).forceHttps(false).url(str).retryNum(aVar.f30653i).header(aVar.f30650f).postData(bArr).doPost();
        } catch (Exception unused) {
            return null;
        }
    }

    private static /* synthetic */ String a(dl dlVar, String str) {
        StringBuilder sb6 = new StringBuilder();
        if (hr.a(str)) {
            str = dlVar.j();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strK = dlVar.k();
        if (!TextUtils.isEmpty(strK)) {
            sb6.append(strK);
            sb6.append("://");
        }
        sb6.append(str);
        return sb6.toString();
    }
}
