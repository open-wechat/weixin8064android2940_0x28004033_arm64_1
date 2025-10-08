package ii3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class j implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final c65.b f270367d;

    /* renamed from: e, reason: collision with root package name */
    public final AudioCacheInfo f270368e;

    /* renamed from: f, reason: collision with root package name */
    public final String f270369f;

    /* renamed from: g, reason: collision with root package name */
    public final dm.l f270370g;

    /* renamed from: h, reason: collision with root package name */
    public final String f270371h;

    /* renamed from: i, reason: collision with root package name */
    public final List f270372i;

    public j(c65.b bVar, AudioCacheInfo info) throws IOException {
        kotlin.jvm.internal.o.g(info, "info");
        this.f270367d = bVar;
        this.f270368e = info;
        this.f270369f = "MicroMsg.AudioDownloadTask";
        this.f270372i = Collections.synchronizedList(new ArrayList());
        String str = info.f146500i + "_temp";
        String str2 = info.f146500i;
        kk3.c0 c0Var = kk3.c0.f290904a;
        c0Var.g(str, true);
        if (str2 != null) {
            c0Var.g(str2, true);
        }
        String str3 = "downaudio_" + info.f146496e;
        this.f270371h = str3;
        dm.l lVar = new dm.l();
        this.f270370g = lVar;
        lVar.f214947d = "task_AudioDownloadTask";
        lVar.A = 60;
        lVar.B = 60;
        lVar.field_mediaId = str3;
        lVar.f214975z = info.f146497f;
        lVar.field_fileType = 40001;
        lVar.field_fullpath = str;
        lVar.field_aesKey = info.f146509u;
        lVar.f214949f = new i(this, str2, str);
    }

    public final void a(boolean z16, String str) {
        List callbacks = this.f270372i;
        kotlin.jvm.internal.o.f(callbacks, "callbacks");
        synchronized (callbacks) {
            Iterator it = callbacks.iterator();
            while (it.hasNext()) {
                ((di5.p) it.next()).invoke(Boolean.valueOf(z16), str);
            }
        }
        this.f270372i.clear();
    }

    @Override // c65.a
    public void dead() {
        h1 h1Var = h1.f270361b;
        h1.f270361b.f(this.f270368e);
    }
}
