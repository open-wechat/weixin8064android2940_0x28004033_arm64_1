package bh3;

import android.content.DialogInterface;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r6 f16162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f16163f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f16164g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16165h;

    public z(ComposeUI composeUI, int i16, r6 r6Var, String str, String str2) {
        this.f16165h = composeUI;
        this.f16161d = i16;
        this.f16162e = r6Var;
        this.f16163f = str;
        this.f16164g = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ComposeUI composeUI = this.f16165h;
        if (composeUI.f145641z.d() + this.f16161d > 52428800) {
            tw4.e1.m(composeUI, R.string.hkr, R.string.f46545yv, null);
            return;
        }
        if (composeUI.f145631r.getText().toString().trim().length() == 0) {
            String strTrim = this.f16162e.getName().trim();
            int iLastIndexOf = strTrim.lastIndexOf(".");
            EditText editText = composeUI.f145631r;
            if (iLastIndexOf <= 0) {
                iLastIndexOf = strTrim.length();
            }
            editText.setText(strTrim.substring(0, iLastIndexOf));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "in upload file mode = %d", Integer.valueOf(composeUI.N));
        s1 s1Var = composeUI.f145641z;
        s1Var.getClass();
        String str = this.f16163f;
        if (str == null || str.length() == 0) {
            return;
        }
        HashMap map = (HashMap) s1Var.f16109h;
        if (map.containsKey(str)) {
            return;
        }
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m() && r6Var.x()) {
            xg3.v0 v0Var = new xg3.v0();
            v0Var.f423523d = str;
            String str2 = this.f16164g;
            if (x8.K0(str2)) {
                v0Var.f423524e = r6Var.getName();
            } else {
                v0Var.f423524e = str2;
            }
            v0Var.f423525f = r6Var.z();
            v0Var.f423526g = 0;
            map.put(str, v0Var);
            s1Var.i(v0Var);
        }
    }
}
