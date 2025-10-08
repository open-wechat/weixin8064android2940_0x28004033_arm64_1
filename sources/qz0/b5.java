package qz0;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f5 f340980d;

    public b5(f5 f5Var) {
        this.f340980d = f5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        f5 f5Var = this.f340980d;
        com.tencent.mm.modelsimple.m1 m1Var = new com.tencent.mm.modelsimple.m1(5, f5Var.f341012h, f5Var.f341011g.getSecImgSid(), f5Var.f341011g.getSecImgCode(), f5Var.f341011g.getSecImgEncryptKey(), true, 1);
        rg0.j1.d().a(384, f5Var);
        rg0.j1.d().g(m1Var);
        Context context = f5Var.f341008d;
        f5Var.f341010f = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.gic), true, true, new a5(this, m1Var));
    }
}
