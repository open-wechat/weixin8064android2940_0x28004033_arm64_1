package xg;

import android.os.Message;

/* loaded from: classes11.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f423260d = 1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f423261e;

    public d0(f0 f0Var, b0 b0Var) {
        this.f423261e = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f423261e;
        if (f0Var.f423273p) {
            Message messageObtain = Message.obtain(f0Var.f423265e);
            messageObtain.what = this.f423260d;
            messageObtain.arg1 = 3;
            f0Var.f423265e.sendMessageAtFrontOfQueue(messageObtain);
            this.f423260d = this.f423260d == 2 ? 1 : 2;
            f0Var.f423265e.postDelayed(this, f0Var.f423276s);
        }
    }
}
