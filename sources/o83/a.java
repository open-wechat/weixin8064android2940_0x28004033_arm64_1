package o83;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;
import m83.b;
import m83.b0;
import r83.j;

/* loaded from: classes13.dex */
public final class a implements b {

    /* renamed from: d */
    public final Context f317319d;

    /* renamed from: e */
    public int f317320e;

    /* renamed from: f */
    public final b0 f317321f;

    /* renamed from: g */
    public final boolean f317322g;

    /* renamed from: h */
    public boolean f317323h;

    public a(Context context) {
        o.g(context, "context");
        this.f317319d = context;
        this.f317320e = -1;
        this.f317322g = j.h();
        this.f317321f = new b0(context, this);
    }

    @Override // m83.b
    public int a() {
        return 0;
    }

    @Override // m83.b
    public boolean b() {
        return false;
    }

    @Override // m83.b
    public boolean d() {
        return this.f317323h;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x003e  */
    @Override // m83.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(m83.a r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r4, r0)
            int r4 = r4.ordinal()
            r0 = 7
            r1 = 0
            if (r4 == r0) goto L16
            r5 = 8
            if (r4 == r5) goto L13
            goto L54
        L13:
            r3.f317323h = r1
            goto L54
        L16:
            boolean r4 = r3.f317322g
            if (r4 != 0) goto L28
            com.tencent.mm.plugin.multitalk.model.v0 r4 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            com.tencent.mm.plugin.multitalk.model.j r4 = r4.m()
            boolean r4 = r4.j()
            if (r4 == 0) goto L54
        L28:
            m83.b0 r4 = r3.f317321f
            r0 = 1
            if (r4 == 0) goto L3e
            android.view.ViewGroup r2 = r4.f303375i
            if (r2 == 0) goto L39
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L39
            r2 = r0
            goto L3a
        L39:
            r2 = r1
        L3a:
            if (r2 != r0) goto L3e
            r2 = r0
            goto L3f
        L3e:
            r2 = r1
        L3f:
            if (r2 == 0) goto L54
            if (r5 == 0) goto L54
            java.lang.String r2 = "avatar_available_speaker"
            java.util.ArrayList r5 = r5.getStringArrayList(r2)
            if (r4 == 0) goto L52
            kotlin.jvm.internal.o.d(r5)
            r4.f(r5)
            r1 = r0
        L52:
            r3.f317323h = r1
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o83.a.e(m83.a, android.os.Bundle):void");
    }

    @Override // m83.b
    public int f() {
        return this.f317320e;
    }

    public final void g(ViewGroup rootView) {
        o.g(rootView, "rootView");
        rootView.removeAllViews();
        b0 b0Var = this.f317321f;
        if (b0Var != null) {
            b0Var.c(false);
        }
    }

    @Override // m83.b
    public boolean getCurrentStatus() {
        return false;
    }
}
