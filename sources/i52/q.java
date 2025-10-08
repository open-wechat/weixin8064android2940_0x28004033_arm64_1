package i52;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes.dex */
public final class q implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f267106a;

    public q(Context context) {
        this.f267106a = context;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        int i16 = c4.f198366n;
        b4 b4Var = new b4(this.f267106a);
        b4Var.d(R.string.mrk);
        b4Var.c();
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        int i16 = c4.f198366n;
        b4 b4Var = new b4(this.f267106a);
        b4Var.d(R.string.mrj);
        b4Var.c();
    }
}
