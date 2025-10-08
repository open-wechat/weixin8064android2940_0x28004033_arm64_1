package qz0;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class w4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditText f341162d;

    /* renamed from: e */
    public final /* synthetic */ f5 f341163e;

    public w4(f5 f5Var, EditText editText) {
        this.f341163e = f5Var;
        this.f341162d = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        f5 f5Var = this.f341163e;
        f5Var.getClass();
        String strTrim = this.f341162d.getText().toString().trim();
        rg0.j1.d().a(384, f5Var);
        f5Var.f341012h = strTrim;
        Context context = f5Var.f341008d;
        f5Var.f341010f = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.iin), true, true, new y4(f5Var));
        rg0.j1.d().g(new com.tencent.mm.modelsimple.m1(5, f5Var.f341012h, "", "", "", false, 1));
    }
}
