package xm2;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.mmpostprocessing.MMPostProcessing;
import java.util.HashMap;
import java.util.Stack;

/* loaded from: classes14.dex */
public final class s5 {

    /* renamed from: g */
    public static final h5 f425165g = new h5(null);

    /* renamed from: h */
    public static s5 f425166h;

    /* renamed from: i */
    public static int f425167i;

    /* renamed from: a */
    public final HandlerThread f425168a;

    /* renamed from: b */
    public final Handler f425169b;

    /* renamed from: c */
    public final MMPostProcessing f425170c;

    /* renamed from: d */
    public final HashMap f425171d;

    /* renamed from: e */
    public final Stack f425172e;

    /* renamed from: f */
    public final Stack f425173f;

    public s5(kotlin.jvm.internal.i iVar) {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("FinderThumbPlayerPostProcessor", 5);
        handlerThreadA.start();
        this.f425168a = handlerThreadA;
        this.f425169b = new Handler(handlerThreadA.getLooper());
        this.f425170c = new MMPostProcessing();
        this.f425171d = new HashMap();
        this.f425172e = new Stack();
        this.f425173f = new Stack();
    }
}
