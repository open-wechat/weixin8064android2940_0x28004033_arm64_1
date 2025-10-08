package tw4;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes9.dex */
public class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f367829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f367830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f367831f;

    public v0(a1 a1Var, MMEditText mMEditText, Context context) {
        this.f367829d = a1Var;
        this.f367830e = mMEditText;
        this.f367831f = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a1 a1Var = this.f367829d;
        if (a1Var != null ? a1Var.onFinish(this.f367830e.getText().toString().trim()) : true) {
            dialogInterface.dismiss();
            if (this.f367831f instanceof MMActivity) {
                com.tencent.mm.sdk.platformtools.x3.h(new u0(this));
            }
        }
    }
}
