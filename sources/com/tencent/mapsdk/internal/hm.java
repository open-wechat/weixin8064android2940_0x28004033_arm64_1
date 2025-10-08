package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import com.tencent.tencentmap.mapsdk.maps.exception.InvalidLibraryExceptions;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class hm {

    /* renamed from: b, reason: collision with root package name */
    private static final String f31216b = "hm";

    /* renamed from: c, reason: collision with root package name */
    private static hm f31217c;

    /* renamed from: a, reason: collision with root package name */
    public final Map<b, a> f31218a = new ConcurrentHashMap();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f31219a;

        /* renamed from: b, reason: collision with root package name */
        public b f31220b;

        /* renamed from: c, reason: collision with root package name */
        public String f31221c;

        /* renamed from: d, reason: collision with root package name */
        public String f31222d;

        /* renamed from: e, reason: collision with root package name */
        public String f31223e;

        /* renamed from: f, reason: collision with root package name */
        public c f31224f = c.IDLE;

        public a(b bVar, String str, String str2, String str3) {
            this.f31220b = bVar;
            this.f31221c = str;
            this.f31223e = str2;
            this.f31222d = str3;
        }

        public final String toString() {
            return "DynamicLibrary{md5='" + this.f31219a + "', libName=" + this.f31220b + ", path='" + this.f31221c + "', abi='" + this.f31222d + "', version='" + this.f31223e + "', status=" + this.f31224f + '}';
        }
    }

    public enum b {
        MAP_ENGINE,
        MAP_VIS
    }

    public enum c {
        IDLE,
        TRY_LOAD,
        SUCCESS,
        NOT_FOUND,
        ERROR
    }

    private hm() {
    }

    public static hm a() {
        if (f31217c == null) {
            f31217c = new hm();
        }
        return f31217c;
    }

    private a b(b bVar) {
        return this.f31218a.get(bVar);
    }

    public final void a(b bVar, String path, String str, String str2) throws InvalidLibraryExceptions {
        a aVar = new a(bVar, path, str, str2);
        this.f31218a.put(bVar, aVar);
        File file = new File(path);
        if (!TextUtils.isEmpty(path) && file.exists() && file.canRead()) {
            aVar.f31224f = c.TRY_LOAD;
            try {
                aVar.f31219a = lh.a(file);
                CsoLoader csoLoader = CsoLoader.f27464a;
                kotlin.jvm.internal.o.g(path, "path");
                CsoLoader.h(path);
                Objects.toString(bVar);
                aVar.toString();
                aVar.f31224f = c.SUCCESS;
                return;
            } catch (Throwable th6) {
                aVar.f31224f = c.ERROR;
                throw new InvalidLibraryExceptions("\u9884\u52a0\u8f7d[" + bVar + "] \u8def\u5f84\u4e3a " + path + "\uff0c\u52a0\u8f7d\u5931\u8d25\uff01Lib: " + aVar, th6);
            }
        }
        aVar.f31224f = c.NOT_FOUND;
        throw new InvalidLibraryExceptions("\u9884\u52a0\u8f7d[" + bVar + "] \u8def\u5f84\u4e0d\u5408\u6cd5\uff1a" + path);
    }

    private boolean a(b bVar) {
        a aVar = this.f31218a.get(bVar);
        return aVar != null && aVar.f31224f == c.SUCCESS;
    }
}
