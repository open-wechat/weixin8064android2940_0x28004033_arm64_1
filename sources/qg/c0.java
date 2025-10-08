package qg;

import android.content.Context;
import android.os.Process;
import java.util.HashSet;

/* loaded from: classes11.dex */
public final class c0 {

    /* renamed from: a */
    public final Context f336603a;

    /* renamed from: b */
    public final HashSet f336604b;

    /* renamed from: c */
    public d0 f336605c;

    /* renamed from: d */
    public boolean f336606d;

    /* renamed from: e */
    public boolean f336607e;

    /* renamed from: f */
    public final boolean f336608f;

    /* renamed from: g */
    public final boolean f336609g;

    /* renamed from: h */
    public final boolean f336610h;

    /* renamed from: i */
    public final f0 f336611i;

    /* renamed from: j */
    public final long f336612j;

    /* renamed from: k */
    public boolean f336613k;

    /* renamed from: l */
    public boolean f336614l;

    /* renamed from: m */
    public String f336615m;

    /* renamed from: n */
    public boolean f336616n;

    /* renamed from: o */
    public final g0 f336617o;

    public c0(Context context, g0 g0Var) {
        String str;
        HashSet hashSet = new HashSet();
        this.f336604b = hashSet;
        this.f336605c = d0.Quicken;
        this.f336606d = false;
        this.f336607e = false;
        this.f336608f = true;
        this.f336609g = false;
        this.f336610h = true;
        this.f336611i = f0.WhileScreenOff;
        this.f336612j = 3000L;
        this.f336613k = false;
        this.f336614l = false;
        this.f336615m = null;
        this.f336616n = false;
        this.f336603a = context;
        this.f336617o = g0Var;
        hashSet.add(context.getApplicationInfo().nativeLibraryDir);
        hashSet.add(g0.b());
        hashSet.add(g0.a(context));
        synchronized (a.class) {
            if (a.f336597a == null) {
                a.f336597a = a.a(context, Process.myPid());
            }
            str = a.f336597a;
        }
        this.f336609g = context.getPackageName().equalsIgnoreCase(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qg.c0.a():void");
    }

    public String toString() {
        return "\nWeChat backtrace configurations: \n>>> Backtrace Mode: " + this.f336605c + "\n>>> Quicken always on: " + this.f336607e + "\n>>> Saving Path: " + a0.b(this) + "\n>>> Custom Library Loader: false\n>>> Directories to Warm-up: " + this.f336604b.toString() + "\n>>> Is Warm-up Process: " + this.f336609g + "\n>>> Warm-up Timing: " + this.f336611i + "\n>>> Warm-up Delay: " + this.f336612j + "ms\n>>> Warm-up in isolate process: " + this.f336610h + "\n>>> Enable logger: " + this.f336613k + "\n>>> Enable Isolate Process logger: " + this.f336614l + "\n>>> Path of XLog: " + this.f336615m + "\n>>> Cool-down: " + this.f336606d + "\n>>> Cool-down if Apk Updated: " + this.f336608f + "\n";
    }
}
