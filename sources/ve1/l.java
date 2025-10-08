package ve1;

import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import fk.j3;

/* loaded from: classes8.dex */
public class l extends j3 {

    /* renamed from: c, reason: collision with root package name */
    public final String f381265c;

    /* renamed from: d, reason: collision with root package name */
    public final String f381266d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f381267e;

    /* renamed from: f, reason: collision with root package name */
    public ICommLibReader f381268f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f381269g;

    public l(String str, V8ScriptEvaluateRequest v8ScriptEvaluateRequest, String str2, String str3, boolean z16) {
        super(str, v8ScriptEvaluateRequest);
        this.f381268f = null;
        this.f381265c = str2;
        this.f381266d = str3;
        this.f381267e = z16;
        this.f381269g = null;
    }

    @Override // fk.j3
    public boolean a() {
        if (this.f381269g != null) {
            return true;
        }
        return super.a();
    }

    public l(j3 j3Var, String str, String str2, boolean z16) {
        super(j3Var.f230016a, j3Var.f230017b);
        this.f381268f = null;
        this.f381265c = str;
        this.f381266d = str2;
        this.f381267e = z16;
        this.f381269g = null;
    }

    public l(String str, String str2, String str3, String str4, boolean z16) {
        super(str, str2);
        this.f381268f = null;
        this.f381265c = str3;
        this.f381266d = str4;
        this.f381267e = z16;
        this.f381269g = null;
    }

    public l(String str, Runnable runnable) {
        super(str, (String) null);
        this.f381268f = null;
        this.f381269g = runnable;
    }
}
