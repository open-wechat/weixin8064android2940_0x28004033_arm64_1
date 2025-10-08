package cl3;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerShowMsgXmlUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class s4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerShowMsgXmlUI f24952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24953e;

    public s4(RepairerShowMsgXmlUI repairerShowMsgXmlUI, String str) {
        this.f24952d = repairerShowMsgXmlUI;
        this.f24953e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = this.f24953e;
        RepairerShowMsgXmlUI repairerShowMsgXmlUI = this.f24952d;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            com.tencent.mm.sdk.platformtools.b0.e(str);
            AppCompatActivity context = repairerShowMsgXmlUI.getContext();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = repairerShowMsgXmlUI.getString(R.string.f46332st);
            b4Var.c();
            return;
        }
        Intent intent = repairerShowMsgXmlUI.getIntent();
        boolean z16 = x8.f182599a;
        String str2 = String.format("msg_info_%s.txt", Arrays.copyOf(new Object[]{Long.valueOf(intent.getLongExtra("Chat_Msg_Id", System.currentTimeMillis()))}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        ((l80.h) b1Var).Fa(str2, bytes, true);
    }
}
