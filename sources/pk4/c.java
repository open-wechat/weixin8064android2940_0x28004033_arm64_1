package pk4;

import android.os.FileObserver;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.utils.j4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.v0;
import com.tencent.mm.storage.x0;
import ht4.i0;
import java.io.File;
import vj.v6;

/* loaded from: classes6.dex */
public final class c extends FileObserver {

    /* renamed from: e, reason: collision with root package name */
    public static final b f328000e = new b(null);

    /* renamed from: a, reason: collision with root package name */
    public String f328001a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f328002b;

    /* renamed from: c, reason: collision with root package name */
    public final String f328003c;

    /* renamed from: d, reason: collision with root package name */
    public final a f328004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String dirPath, a listener) {
        super(dirPath, 200);
        kotlin.jvm.internal.o.g(dirPath, "dirPath");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f328003c = dirPath;
        this.f328004d = listener;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i16, String str) throws Exception {
        if (str == null) {
            return;
        }
        String path = this.f328003c + str;
        m2.j("MicroMsg.WebView.ScreenshotFileObserver", "onEvent, event: " + i16 + ", takenPath: " + path, null);
        a aVar = this.f328004d;
        if (i16 == 8) {
            if (kotlin.jvm.internal.o.b(this.f328001a, path)) {
                return;
            }
            ((k) aVar).getClass();
            kotlin.jvm.internal.o.g(path, "path");
            m2.j("WebviewScreenShotHelper", "onScreenshotTaken, path: ".concat(path), null);
            this.f328001a = path;
            return;
        }
        if (i16 == 64) {
            if (kotlin.jvm.internal.o.b(this.f328001a, path)) {
                this.f328002b = true;
                return;
            }
            return;
        }
        if (i16 == 128 && this.f328002b) {
            this.f328002b = false;
            String str2 = this.f328001a;
            if (str2 == null) {
                m2.e("MicroMsg.WebView.ScreenshotFileObserver", "onEvent, fromPath is null", null);
                return;
            }
            ((k) aVar).getClass();
            kotlin.jvm.internal.o.g(path, "toPath");
            m2.j("WebviewScreenShotHelper", "onScreenshotMove, fromPath: " + str2 + ", toPath: " + path, null);
            v6 v6Var = (v6) n0.c(v6.class);
            if (!(v6Var != null && ((xt.s) v6Var).aa())) {
                m2.j("WebviewScreenShotHelper", "onScreenshotMove, switch closed.", null);
                return;
            }
            x0 x0VarPa = x2.Pa();
            x0VarPa.getClass();
            i0 db6 = x0VarPa.f183883d;
            kotlin.jvm.internal.o.g(db6, "db");
            j4 j4Var = new j4(db6, db6.b(Thread.currentThread().getId()), null);
            try {
                v0 v0VarX0 = x0VarPa.x0(str2);
                if (v0VarX0 == null) {
                    m2.j("MicroMsg.BizScreenshotInfoStorage", "updateOnScreenshotMove, query for " + str2 + " fail", null);
                } else if (x0VarPa.delete(v0VarX0, new String[0])) {
                    v0VarX0.field_screenshotPath = path;
                    v0VarX0.field_screenshotTime = x8.i1();
                    boolean zInsert = x0VarPa.insert(v0VarX0);
                    StringBuilder sb6 = new StringBuilder("updateOnScreenshotMove, insert for ");
                    sb6.append(path);
                    sb6.append(' ');
                    sb6.append(zInsert ? oa.b.SUCCESS : "fail");
                    m2.j("MicroMsg.BizScreenshotInfoStorage", sb6.toString(), null);
                } else {
                    m2.j("MicroMsg.BizScreenshotInfoStorage", "updateOnScreenshotMove, delete for " + str2 + " fail", null);
                }
                bi5.a.a(j4Var, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    bi5.a.a(j4Var, th6);
                    throw th7;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(File file, a listener) {
        super(file, 200);
        kotlin.jvm.internal.o.g(file, "file");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f328003c = file.getAbsolutePath() + File.separator;
        this.f328004d = listener;
    }
}
