package s23;

import com.tencent.mm.plugin.appbrand.jsruntime.s;
import di5.q;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f351496a;

    public c(q qVar) {
        this.f351496a = qVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public final void a(String str, String str2) {
        o.d(str);
        if (str2 == null) {
            str2 = "";
        }
        this.f351496a.invoke(str, str2, "JSEngine");
    }
}
