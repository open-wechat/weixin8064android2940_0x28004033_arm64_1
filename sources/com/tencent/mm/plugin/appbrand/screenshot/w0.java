package com.tencent.mm.plugin.appbrand.screenshot;

import android.os.FileObserver;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class w0 extends FileObserver {

    /* renamed from: a, reason: collision with root package name */
    public final String f83433a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f83434b;

    /* renamed from: c, reason: collision with root package name */
    public String f83435c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f83436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(String dirPath, i0 listener) {
        super(dirPath, 200);
        kotlin.jvm.internal.o.g(dirPath, "dirPath");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f83433a = dirPath;
        this.f83434b = listener;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i16, String str) {
        if (str == null) {
            return;
        }
        String path = this.f83433a + str;
        m2.j("MicroMsg.AppBrand.ScreenshotObserver", "onEvent, event: " + i16 + ", takenPath: " + path, null);
        i0 i0Var = this.f83434b;
        if (i16 == 8) {
            if (kotlin.jvm.internal.o.b(this.f83435c, path)) {
                return;
            }
            c cVar = (c) i0Var;
            cVar.getClass();
            kotlin.jvm.internal.o.g(path, "path");
            e eVar = cVar.f83375a;
            m2.j(e.a(eVar), "onScreenshotTaken, path: ".concat(path), null);
            eVar.f83379b.a(eVar.f83378a, path);
            this.f83435c = path;
            return;
        }
        if (i16 == 64) {
            if (kotlin.jvm.internal.o.b(this.f83435c, path)) {
                this.f83436d = true;
                return;
            }
            return;
        }
        if (i16 == 128 && this.f83436d) {
            this.f83436d = false;
            String str2 = this.f83435c;
            if (str2 == null) {
                m2.e("MicroMsg.AppBrand.ScreenshotObserver", "onEvent, fromPath is null", null);
                return;
            }
            c cVar2 = (c) i0Var;
            cVar2.getClass();
            kotlin.jvm.internal.o.g(path, "toPath");
            e eVar2 = cVar2.f83375a;
            m2.j(e.a(eVar2), "onScreenshotMove, fromPath: " + str2 + ", toPath: " + path, null);
            eVar2.f83379b.b(eVar2.f83378a, str2, path);
        }
    }
}
