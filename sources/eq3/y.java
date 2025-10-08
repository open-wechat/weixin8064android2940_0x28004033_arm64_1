package eq3;

import android.os.Message;
import com.tencent.mm.plugin.shake.ui.ShakeReportUI;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes9.dex */
public class y implements n3 {

    /* renamed from: d */
    public final /* synthetic */ z f223184d;

    public y(z zVar) {
        this.f223184d = zVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 54158) {
            return false;
        }
        z zVar = this.f223184d;
        zVar.getClass();
        x xVar = zVar.f223185d;
        if (xVar == null) {
            return false;
        }
        ((ShakeReportUI) xVar).R6(null, 5L);
        return false;
    }
}
