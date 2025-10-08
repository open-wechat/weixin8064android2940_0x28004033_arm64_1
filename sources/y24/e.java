package y24;

import com.tencent.mm.plugin.subapp.ui.voicereminder.RemindDialog;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemindDialog f428823d;

    public e(RemindDialog remindDialog) {
        this.f428823d = remindDialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuffer stringBuffer = new StringBuffer();
        RemindDialog remindDialog = this.f428823d;
        Iterator it = ((ArrayList) remindDialog.f162540e).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (x8.K0(str)) {
                stringBuffer.append("\n\n");
            } else {
                stringBuffer.append(str + "\n\n");
            }
        }
        g0 g0Var = remindDialog.f162542g;
        if (g0Var != null) {
            g0Var.s(stringBuffer);
        }
    }
}
