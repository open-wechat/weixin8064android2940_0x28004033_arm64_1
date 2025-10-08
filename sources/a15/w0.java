package a15;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import yt4.e1;

/* loaded from: classes6.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f672f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p35.j f673g;

    public w0(Context context, String str, a1 a1Var, p35.j jVar) {
        this.f670d = context;
        this.f671e = str;
        this.f672f = a1Var;
        this.f673g = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.STORAGE;
        yt4.g0 g0Var = yt4.g0.L;
        a1 a1Var = this.f672f;
        p35.j jVar = this.f673g;
        Context context = this.f670d;
        String str = this.f671e;
        if (((e1) n0Var).ga(h0Var, g0Var, new v0(a1Var, jVar, context, str))) {
            m2.j(a1.f577r, "permission ungranted", null);
            return;
        }
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(context, str, new u0(context, a1Var));
    }
}
