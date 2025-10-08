package a15;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class u0 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f662a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f663b;

    public u0(Context context, a1 a1Var) {
        this.f662a = context;
        this.f663b = a1Var;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        m2.j(a1.f577r, "save, success, srcPath: " + srcPath + ", destPath: " + destPath, null);
        Context context = this.f662a;
        co.a.makeText(context, context.getString(R.string.f48145g00, destPath), 1).show();
        a1 a1Var = this.f663b;
        p35.h hVar = a1Var.f580e;
        if (hVar != null) {
            hVar.t();
        }
        a1Var.f580e = null;
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        m2.j(a1.f577r, "save, failed, srcPath: " + srcPath + ", destPath: " + destPath, null);
        Context context = this.f662a;
        co.a.makeText(context, context.getString(R.string.i87), 1).show();
    }
}
