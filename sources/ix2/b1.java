package ix2;

import android.content.Context;
import android.os.Message;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Context f274890d;

    /* renamed from: e, reason: collision with root package name */
    public final u0 f274891e;

    /* renamed from: f, reason: collision with root package name */
    public final q3 f274892f;

    /* renamed from: g, reason: collision with root package name */
    public String f274893g;

    /* renamed from: h, reason: collision with root package name */
    public String f274894h;

    public b1(Context context, q3 q3Var, u0 u0Var) {
        this.f274890d = context;
        this.f274892f = q3Var;
        this.f274891e = u0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        try {
            Pair pairJ = ((cx2.e) bv4.n0.c(cx2.e.class)).aa().j(this.f274893g, 1, this.f274894h);
            int iIntValue = ((Integer) pairJ.first).intValue();
            int iW = gx2.g.w();
            q3 q3Var = this.f274892f;
            if (iIntValue > iW) {
                q3Var.sendEmptyMessage(20002);
                return;
            }
            int iIntValue2 = ((Integer) pairJ.first).intValue();
            u0 u0Var = this.f274891e;
            if (iIntValue2 < 1 && ((obj = pairJ.second) == null || ((hx2.a) obj).Q < 1)) {
                if (!gx2.g.B(this.f274890d, this.f274893g)) {
                    q3Var.sendEmptyMessage(20002);
                    return;
                }
                ((f1) u0Var).f274914l = null;
                Message message = new Message();
                message.what = 20001;
                message.arg1 = 1;
                ((f1) u0Var).f274915m = this.f274893g.trim();
                q3Var.sendMessage(message);
                return;
            }
            Object obj2 = pairJ.second;
            ((f1) u0Var).f274914l = (hx2.a) obj2;
            if (!gx2.g.C((hx2.a) obj2)) {
                q3Var.sendEmptyMessage(20002);
                return;
            }
            Message message2 = new Message();
            message2.what = 20001;
            message2.obj = gx2.g.o((hx2.a) pairJ.second);
            q3Var.sendMessage(message2);
        } catch (Exception e16) {
            m2.e("MicroMsg.groupsolitaire.SuggestSolitatireTips", "CheckRunnable run() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
