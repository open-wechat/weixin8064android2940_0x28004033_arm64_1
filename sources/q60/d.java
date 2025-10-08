package q60;

import android.content.Context;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import o60.f0;
import ox0.e0;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class d implements o60.a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f333460a;

    /* renamed from: b, reason: collision with root package name */
    public final int f333461b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f333462c;

    /* renamed from: d, reason: collision with root package name */
    public final String f333463d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f333464e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f333465f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f333466g;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f333467h;

    public d(Context context, int i16, byte[] bArr, String str, boolean z16, f0 f0Var) {
        o.g(context, "context");
        this.f333460a = context;
        this.f333461b = i16;
        this.f333462c = bArr;
        this.f333463d = str;
        this.f333464e = z16;
        this.f333465f = f0Var;
    }

    public void a() {
        u0 u0Var;
        e0 e0Var;
        WeakReference weakReference = this.f333466g;
        if (weakReference != null && (e0Var = (e0) weakReference.get()) != null) {
            j1.d().d(e0Var);
        }
        WeakReference weakReference2 = this.f333467h;
        if (weakReference2 == null || (u0Var = (u0) weakReference2.get()) == null) {
            return;
        }
        j1.d().s(r41.e.CTRL_INDEX, u0Var);
    }

    public abstract e0 b();

    public final void c(boolean z16, String str, String str2) {
        m2.j("MicroMsg.OpenIMJumpToProfile", "doCallback() called with: isSucceed = " + z16 + ", errMsg = " + str + ", errTips = " + str2, null);
        f0 f0Var = this.f333465f;
        if (f0Var != null) {
            f0Var.onResult(z16, str, str2);
        }
    }

    public final void d() {
        e0 e0VarB = b();
        if (e0VarB == null) {
            return;
        }
        c cVar = new c(e0VarB, this);
        j1.d().a(r41.e.CTRL_INDEX, cVar);
        j1.d().g(e0VarB);
        this.f333466g = new WeakReference(e0VarB);
        this.f333467h = new WeakReference(cVar);
    }
}
