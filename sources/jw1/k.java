package jw1;

import android.telephony.PhoneStateListener;
import com.tencent.mm.autogen.events.TelePmEvent;
import dl.py;

/* loaded from: classes11.dex */
public final class k implements ie0.b {
    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
        TelePmEvent telePmEvent = new TelePmEvent();
        telePmEvent.f52226g.f213884c = 1;
        telePmEvent.e();
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            return;
        }
        TelePmEvent telePmEvent = new TelePmEvent();
        Object obj2 = objArr[0];
        PhoneStateListener phoneStateListener = obj2 instanceof PhoneStateListener ? (PhoneStateListener) obj2 : null;
        if (phoneStateListener == null) {
            phoneStateListener = null;
        }
        py pyVar = telePmEvent.f52226g;
        pyVar.f213882a = phoneStateListener;
        Object obj3 = objArr[1];
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        pyVar.f213883b = num != null ? num.intValue() : -1;
        pyVar.f213884c = 0;
        telePmEvent.e();
    }
}
