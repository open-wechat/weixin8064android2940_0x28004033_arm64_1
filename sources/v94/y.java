package v94;

import android.os.Message;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;

@cv4.b
/* loaded from: classes9.dex */
public final class y extends bv4.w implements h94.y {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f380482d = oh5.h.a(v.f380479d);

    public final q3 aa() {
        return (q3) ((oh5.n) this.f380482d).getValue();
    }

    public void da(int i16, int i17, boolean z16, boolean z17) {
        m2.j("MicroMsg.TopStorySdkReportService", "fromTab: " + i16 + " isNewLife = " + z16 + " toTab: " + i17 + " isNewLife: " + z17, null);
        q3 q3VarAa = aa();
        Message messageObtainMessage = aa().obtainMessage();
        messageObtainMessage.what = 1006;
        messageObtainMessage.obj = h65.j.e(Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), Boolean.valueOf(z17));
        q3VarAa.sendMessage(messageObtainMessage);
    }

    public void fa(BaseMvvmActivity baseMvvmActivity, String str, int i16, boolean z16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(baseMvvmActivity != null ? baseMvvmActivity.getClass().getName() : null);
        sb6.append(' ');
        sb6.append(str);
        sb6.append(" curTab : ");
        sb6.append(i16);
        sb6.append(" isInNewLife ");
        sb6.append(z16);
        m2.j("MicroMsg.TopStorySdkReportService", sb6.toString(), null);
        q3 q3VarAa = aa();
        Message messageObtainMessage = aa().obtainMessage();
        messageObtainMessage.obj = h65.j.e(new WeakReference(baseMvvmActivity), str, Integer.valueOf(i16), Boolean.valueOf(z16));
        q3VarAa.sendMessage(messageObtainMessage);
    }
}
