package com.tencent.mm.plugin.scanner.word;

import androidx.lifecycle.j0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import io3.a;
import io3.b;
import io3.d;
import io3.g;
import io3.h;
import io3.j;
import java.util.concurrent.ConcurrentHashMap;
import mf5.c;
import rd5.t0;

/* loaded from: classes4.dex */
public class ImageWordScanDetailEngine implements h, x {

    /* renamed from: d */
    public MMActivity f150645d;

    /* renamed from: e */
    public final j0 f150646e;

    /* renamed from: f */
    public final ConcurrentHashMap f150647f;

    /* renamed from: g */
    public final ConcurrentHashMap f150648g;

    /* renamed from: h */
    public boolean f150649h;

    /* renamed from: i */
    public final boolean f150650i;

    public ImageWordScanDetailEngine(MMActivity mMActivity, boolean z16) {
        this(mMActivity);
        this.f150650i = z16;
    }

    public static void a(ImageWordScanDetailEngine imageWordScanDetailEngine, String str, j jVar) {
        imageWordScanDetailEngine.getClass();
        m2.j("MicroMsg.ImageWordScanDetailEngine", "onScanEnd path = %s, result = %s", str, jVar.f271767a);
        ((t0) t0.f344539d).B(new d(imageWordScanDetailEngine, str, jVar));
    }

    @l0(m.ON_DESTROY)
    private void onActivityDestroy() {
        this.f150649h = true;
        this.f150647f.clear();
        this.f150645d.getLifecycle().c(this);
        ((t0) t0.f344539d).A("WordDetectThread");
        this.f150645d = null;
        this.f150648g.clear();
        if (this.f150650i) {
            ((t0) t0.f344539d).h(new c(), "WordDetectThread");
        }
    }

    public void b(Object obj, g gVar) {
        String str = (String) obj;
        if (x8.K0(str)) {
            m2.e("MicroMsg.ImageWordScanDetailEngine", "input is  nil", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.ImageWordScanDetailEngine", "image word scan called, session: %s, input: %s", Long.valueOf(jCurrentTimeMillis), str);
        if (!this.f150646e.hasObservers()) {
            MMActivity mMActivity = this.f150645d;
            if (mMActivity == null || mMActivity.isFinishing()) {
                m2.e("MicroMsg.ImageWordScanDetailEngine", "activity destroy called, just return", null);
                return;
            }
            this.f150646e.observe(this.f150645d, new a(this));
        }
        ((t0) t0.f344539d).A("WordDetectThread");
        ((t0) t0.f344539d).h(new b(this, str, gVar, jCurrentTimeMillis), "WordDetectThread");
    }

    public ImageWordScanDetailEngine(MMActivity mMActivity) {
        this.f150646e = new j0();
        this.f150647f = new ConcurrentHashMap();
        this.f150648g = new ConcurrentHashMap();
        this.f150649h = false;
        this.f150650i = true;
        mMActivity.getLifecycle().a(this);
        this.f150645d = mMActivity;
        this.f150649h = false;
    }
}
