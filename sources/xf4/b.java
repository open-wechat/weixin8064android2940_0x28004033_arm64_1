package xf4;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.a1 f423018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f423019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f423020f;

    public b(tw4.a1 a1Var, EditText editText, Context context) {
        this.f423018d = a1Var;
        this.f423019e = editText;
        this.f423020f = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        tw4.a1 a1Var = this.f423018d;
        if (a1Var != null ? a1Var.onFinish(this.f423019e.getText().toString().trim()) : true) {
            dialogInterface.dismiss();
            if (this.f423020f instanceof MMActivity) {
                x3.h(new a(this));
            }
        }
    }
}
