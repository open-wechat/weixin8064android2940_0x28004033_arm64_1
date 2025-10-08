package pm;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.MMActivity;
import nt0.w1;

/* loaded from: classes7.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f328687d;

    public g(n nVar) {
        this.f328687d = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        n nVar = this.f328687d;
        MMActivity mMActivity = nVar.f328694a;
        String str = nVar.f328695b;
        if (mMActivity == null) {
            nVar.getClass();
            return;
        }
        if (nVar.f()) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", nVar.d(R.string.b00, k2.d()));
            intent.putExtra("geta8key_username", w1.s());
            intent.putExtra("showShare", false);
            oq4.l.j(mMActivity, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
        }
    }
}
