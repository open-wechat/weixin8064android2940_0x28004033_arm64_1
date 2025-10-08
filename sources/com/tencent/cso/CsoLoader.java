package com.tencent.cso;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.p;
import di5.q;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zb.c;
import zb.g;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fJl\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\r\u001a\u00020\tH\u0082 \u00a2\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0082 J!\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0082 J\u0011\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082 J\t\u0010\u001b\u001a\u00020\u000eH\u0082 J\t\u0010\u001c\u001a\u00020\u0018H\u0082 \u00a8\u0006 "}, d2 = {"Lcom/tencent/cso/CsoLoader;", "", "", "applicationPackagePath", "basePath", ProviderConstants.API_COLNAME_FEATURE_VERSION, "cacheScope", "", "cacheScopeExcludePaths", "", "cleanable", "appLoadPaths", "systemLoadPaths", "extractNativeLibs", "Loh5/f0;", "nativeInitialize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z[Ljava/lang/String;[Ljava/lang/String;Z)V", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "skipLoad", "skipDependencies", "Lcom/tencent/cso/CsoLoader$ExecuteResult;", "executeByName", ConstantsKinda.INTENT_LITEAPP_PATH, "executeByPath", "", "nativePointer", "setLogEngineInternal", "preloadAllInternal", "approximateNeededSizeInternal", "zb/b", "ExecuteResult", "zb/c", "cso-loader_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class CsoLoader {

    /* renamed from: b */
    public static volatile boolean f27465b;

    /* renamed from: d */
    public static volatile di5.a f27467d;

    /* renamed from: e */
    public static volatile di5.a f27468e;

    /* renamed from: f */
    public static volatile di5.a f27469f;

    /* renamed from: g */
    public static volatile p f27470g;

    /* renamed from: h */
    public static volatile q f27471h;

    /* renamed from: i */
    public static volatile p f27472i;

    /* renamed from: j */
    public static volatile q f27473j;

    /* renamed from: a */
    public static final CsoLoader f27464a = new CsoLoader();

    /* renamed from: c */
    public static final Object f27466c = new Object();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/cso/CsoLoader$ExecuteResult;", "", "cso-loader_release"}, k = 1, mv = {1, 9, 0})
    public static final /* data */ class ExecuteResult {

        /* renamed from: a */
        public final zb.b f27474a;

        /* renamed from: b */
        public final String f27475b;

        public ExecuteResult(zb.b level, String path) {
            o.g(level, "level");
            o.g(path, "path");
            this.f27474a = level;
            this.f27475b = path;
        }

        public static final ExecuteResult builder(int i16, String path) {
            zb.b bVar;
            o.g(path, "path");
            if (i16 == 0) {
                bVar = zb.b.f443226d;
            } else if (i16 == 1) {
                bVar = zb.b.f443227e;
            } else if (i16 == 16) {
                bVar = zb.b.f443228f;
            } else if (i16 == 17) {
                bVar = zb.b.f443229g;
            } else {
                if (i16 != 32) {
                    throw new IllegalArgumentException("Unknown level code: " + i16);
                }
                bVar = zb.b.f443230h;
            }
            return new ExecuteResult(bVar, path);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) obj;
            return this.f27474a == executeResult.f27474a && o.b(this.f27475b, executeResult.f27475b);
        }

        public int hashCode() {
            return (this.f27474a.hashCode() * 31) + this.f27475b.hashCode();
        }

        public String toString() {
            return "ExecuteResult(level=" + this.f27474a + ", path=" + this.f27475b + ")";
        }
    }

    static {
        int i16 = b.f27477a;
        g gVar = g.f443246d;
        f27470g = gVar;
        a aVar = a.f27476d;
        f27471h = aVar;
        f27472i = gVar;
        f27473j = aVar;
    }

    private final native long approximateNeededSizeInternal();

    public static final void e(String name) {
        o.g(name, "name");
        p pVar = f27470g;
        c cVar = c.f443232d;
        if (((Boolean) pVar.invoke(cVar, name)).booleanValue()) {
            CsoLoader csoLoader = f27464a;
            csoLoader.c();
            String strMapLibraryName = System.mapLibraryName(name);
            o.f(strMapLibraryName, "mapLibraryName(...)");
            ExecuteResult executeResultExecuteByName = csoLoader.executeByName(strMapLibraryName, false, false);
            ((a) f27471h).invoke(cVar, name, executeResultExecuteByName);
            String str = executeResultExecuteByName.f27475b;
        }
    }

    private final native ExecuteResult executeByName(String str, boolean skipLoad, boolean skipDependencies);

    private final native ExecuteResult executeByPath(String str, boolean skipLoad, boolean skipDependencies);

    public static final void f(Runtime runtime, String path) {
        o.g(runtime, "runtime");
        o.g(path, "path");
        h(path);
    }

    public static final void g(String path) {
        o.g(path, "path");
        h(path);
    }

    public static final String h(String path) {
        o.g(path, "path");
        p pVar = f27472i;
        c cVar = c.f443232d;
        if (!((Boolean) pVar.invoke(cVar, path)).booleanValue()) {
            return "<skipped>";
        }
        CsoLoader csoLoader = f27464a;
        csoLoader.c();
        ExecuteResult executeResultExecuteByPath = csoLoader.executeByPath(path, false, false);
        ((a) f27473j).invoke(cVar, path, executeResultExecuteByPath);
        return executeResultExecuteByPath.f27475b;
    }

    public static final String i(String path) {
        o.g(path, "path");
        p pVar = f27472i;
        c cVar = c.f443233e;
        if (!((Boolean) pVar.invoke(cVar, path)).booleanValue()) {
            return "<skipped>";
        }
        CsoLoader csoLoader = f27464a;
        csoLoader.c();
        ExecuteResult executeResultExecuteByPath = csoLoader.executeByPath(path, true, false);
        ((a) f27473j).invoke(cVar, path, executeResultExecuteByPath);
        return executeResultExecuteByPath.f27475b;
    }

    private final native void nativeInitialize(String applicationPackagePath, String basePath, String str, String cacheScope, String[] cacheScopeExcludePaths, boolean cleanable, String[] appLoadPaths, String[] systemLoadPaths, boolean extractNativeLibs);

    public final native void preloadAllInternal();

    public final native void setLogEngineInternal(long j16);

    public final void c() {
        if (f27465b) {
            return;
        }
        synchronized (f27466c) {
            if (f27465b) {
                return;
            }
            di5.a aVar = f27467d;
            if (aVar == null) {
                throw new zb.a("Missing initialization before executing, please invoke CsoLoader.initialize first");
            }
            aVar.invoke();
        }
    }

    public final void d(String str, String str2, String str3, String str4, String[] strArr, boolean z16, String[] strArr2, String[] strArr3, boolean z17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cso");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/cso/CsoLoader", "initialize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z[Ljava/lang/String;[Ljava/lang/String;Z)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/cso/CsoLoader", "initialize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z[Ljava/lang/String;[Ljava/lang/String;Z)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        di5.a aVar = f27468e;
        if (aVar != null) {
            aVar.invoke();
        }
        nativeInitialize(str, str2, str3, str4, strArr, z16, strArr2, strArr3, z17);
        f27465b = true;
        di5.a aVar2 = f27469f;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }
}
