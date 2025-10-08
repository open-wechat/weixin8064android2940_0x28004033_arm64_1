package vb2;

import aa0.u;
import aa0.x;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import pk0.f0;
import z90.r;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a */
    public final String f380832a;

    /* renamed from: b */
    public boolean f380833b;

    /* renamed from: c */
    public f0 f380834c;

    public e() {
        ((x) n0.c(x.class)).getClass();
        this.f380832a = "wxe208ce76dfa39515";
    }

    public final void a(Context context, String finderUserName, long j16) {
        o.g(context, "context");
        o.g(finderUserName, "finderUserName");
        m2.j("Finder.FinderLiveFrameSetSurfaceMgr", "createFrameSetRoot now:" + this.f380834c, null);
        if (this.f380834c == null) {
            this.f380834c = ((r) ((x) n0.c(x.class))).aa(new Object(), context, new u(finderUserName, j16, null, null, null, null, null, null, 252, null));
            m2.j("Finder.FinderLiveFrameSetSurfaceMgr", "createFrameSetRoot done now:" + this.f380834c, null);
        }
    }

    public final void b() {
        String str;
        m2.j("Finder.FinderLiveFrameSetSurfaceMgr", "unMount", null);
        f0 f0Var = this.f380834c;
        if (f0Var != null && (str = f0Var.f327876e) != null) {
            ((r) ((x) n0.c(x.class))).fa(str);
        }
        this.f380834c = null;
    }
}
