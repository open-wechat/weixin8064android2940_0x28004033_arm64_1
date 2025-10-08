package androidx.appcompat.app;

import android.os.Message;
import android.view.View;

/* loaded from: classes12.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f4936d;

    public d(k kVar) {
        this.f4936d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        k kVar = this.f4936d;
        Message messageObtain = (view != kVar.f5021k || (message3 = kVar.f5023m) == null) ? (view != kVar.f5025o || (message2 = kVar.f5027q) == null) ? (view != kVar.f5029s || (message = kVar.f5031u) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
        if (messageObtain != null) {
            messageObtain.sendToTarget();
        }
        kVar.L.obtainMessage(1, kVar.f5012b).sendToTarget();
    }
}
