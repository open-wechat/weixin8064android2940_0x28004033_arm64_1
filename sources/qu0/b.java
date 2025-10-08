package qu0;

import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class b extends ContentObserver {

    /* renamed from: b */
    public static Intent f340157b;

    /* renamed from: c */
    public static final q3 f340158c = new a(Looper.getMainLooper());

    /* renamed from: a */
    public final Context f340159a;

    public b(Context context) {
        super(q3.createFreeHandler(Looper.myLooper()));
        this.f340159a = context;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        super.onChange(z16);
        m2.j("MicroMsg.AddrBookObserver", "address book changed, start sync after 20 second", null);
        q3 q3Var = f340158c;
        q3Var.removeMessages(0);
        Message messageObtainMessage = q3Var.obtainMessage();
        messageObtainMessage.obj = this.f340159a;
        messageObtainMessage.what = 0;
        q3Var.sendMessageDelayed(messageObtainMessage, 10000L);
    }
}
