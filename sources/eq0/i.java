package eq0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import rq0.pb;
import wq4.a41;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f223090a;

    /* renamed from: b, reason: collision with root package name */
    public final pb f223091b;

    /* renamed from: c, reason: collision with root package name */
    public final a f223092c;

    /* renamed from: d, reason: collision with root package name */
    public String f223093d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f223094e;

    /* renamed from: f, reason: collision with root package name */
    public int f223095f;

    /* renamed from: g, reason: collision with root package name */
    public String f223096g;

    /* renamed from: h, reason: collision with root package name */
    public String f223097h;

    /* renamed from: i, reason: collision with root package name */
    public x0 f223098i;

    /* renamed from: j, reason: collision with root package name */
    public q2 f223099j;

    /* renamed from: k, reason: collision with root package name */
    public final a41 f223100k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f223101l;

    public i(Context context, pb timelineUIC, a callback) {
        o.g(context, "context");
        o.g(timelineUIC, "timelineUIC");
        o.g(callback, "callback");
        this.f223090a = context;
        this.f223091b = timelineUIC;
        this.f223092c = callback;
        this.f223096g = "";
        this.f223097h = "";
        a41 a41Var = new a41();
        a41Var.set(1, 1000L);
        a41Var.set(2, 1);
        this.f223100k = a41Var;
        this.f223101l = new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Long, java.lang.Number] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(eq0.i r16, java.lang.String r17, int r18, kotlin.coroutines.Continuation r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eq0.i.a(eq0.i, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        q2 q2Var = this.f223099j;
        if (q2Var == null || !q2Var.a()) {
            return;
        }
        m2.j("RecommendTitleService", "cancelJob: cancel Job ", null);
        o2.a(q2Var, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r19, java.lang.String r20, java.lang.String r21, kotlin.coroutines.Continuation r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eq0.i.c(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
