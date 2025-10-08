package xf1;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import bv4.m;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.a0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.r3;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rt.b0;
import wf1.p;
import wf1.w;

/* loaded from: classes13.dex */
public final class e extends BitmapDrawable implements a0, w {

    /* renamed from: d, reason: collision with root package name */
    public LifecycleScope f422976d;

    /* renamed from: e, reason: collision with root package name */
    public String f422977e;

    /* renamed from: f, reason: collision with root package name */
    public float f422978f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f422979g;

    /* renamed from: h, reason: collision with root package name */
    public String f422980h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f422981i;

    /* renamed from: m, reason: collision with root package name */
    public final b0 f422982m;

    /* renamed from: n, reason: collision with root package name */
    public final Bitmap f422983n;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f422984o;

    /* renamed from: p, reason: collision with root package name */
    public final g f422985p;

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f422986q;

    public e(LifecycleScope workerScope, String username, float f16, boolean z16, String str, int i16, i iVar) {
        f16 = (i16 & 4) != 0 ? 0.1f : f16;
        z16 = (i16 & 8) != 0 ? false : z16;
        str = (i16 & 16) != 0 ? null : str;
        o.g(workerScope, "workerScope");
        o.g(username, "username");
        this.f422976d = workerScope;
        this.f422977e = username;
        this.f422978f = f16;
        this.f422979g = z16;
        this.f422980h = str;
        Paint paint = new Paint();
        this.f422981i = paint;
        m mVarC = n0.c(b0.class);
        o.d(mVarC);
        b0 b0Var = (b0) mVarC;
        this.f422982m = b0Var;
        this.f422983n = ((p) b0Var).sa(this.f422978f);
        this.f422985p = h.a(c.f422974d);
        this.f422986q = new d(this);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
    }

    public static void c(e eVar, LifecycleScope workerScope, String username, float f16, boolean z16, String str, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            f16 = 0.1f;
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        if ((i16 & 16) != 0) {
            str = null;
        }
        eVar.getClass();
        o.g(workerScope, "workerScope");
        o.g(username, "username");
        eVar.f422976d = workerScope;
        eVar.f422977e = username;
        eVar.f422978f = f16;
        eVar.f422979g = z16;
        eVar.f422980h = str;
    }

    @Override // wf1.w
    public void a(String imageKey, Bitmap bitmap, String username) {
        o.g(imageKey, "imageKey");
        o.g(username, "username");
        String strCa = ((p) this.f422982m).Ca(this.f422977e, this.f422978f);
        if (o.b(this.f422984o, bitmap) || !o.b(strCa, imageKey)) {
            return;
        }
        g gVar = this.f422985p;
        r3 r3Var = (r3) ((n) gVar).getValue();
        Runnable runnable = this.f422986q;
        r3Var.removeCallbacks(runnable);
        ((r3) ((n) gVar).getValue()).e(runnable, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xf1.e.draw(android.graphics.Canvas):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.a0
    public void onScrollStateChanged(boolean z16) {
    }
}
