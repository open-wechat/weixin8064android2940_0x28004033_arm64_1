package pl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f328153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d0 d0Var) {
        super(0);
        this.f328153d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("BlockDetect");
        r6 r6Var = new r6(r6VarI0, "BlockDetectSingle_" + System.currentTimeMillis() + ".txt");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        if (r6Var.m()) {
            r6Var.l();
        }
        d0 d0Var = this.f328153d;
        String stringExtra = d0Var.getIntent().getStringExtra("TraceInfo");
        String strO = r6Var.o();
        byte[] bytes = String.valueOf(stringExtra).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        w6.T(strO, bytes, 0, bytes.length);
        ll3.b bVar = ll3.b.f298699a;
        AppCompatActivity activity = d0Var.getActivity();
        String strO2 = r6Var.o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        bVar.a(activity, strO2);
        return oh5.f0.f319900a;
    }
}
