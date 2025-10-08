package nc1;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f309838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f309839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f309840f;

    public k(c0 c0Var, int i16, String str) {
        this.f309840f = c0Var;
        this.f309838d = i16;
        this.f309839e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("intent_err_code", x8.o1(Integer.valueOf(this.f309838d), 0));
        String str = this.f309839e;
        if (str == null) {
            str = "";
        }
        intent.putExtra("intent_err_msg", str);
        c0 c0Var = this.f309840f;
        c0Var.f309813a.setResult(1, intent);
        c0Var.f309813a.finish();
    }
}
