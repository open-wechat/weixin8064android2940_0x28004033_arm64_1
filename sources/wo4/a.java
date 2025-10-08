package wo4;

import com.tencent.mm.autogen.events.MStorageNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import ht4.o0;
import ht4.q0;
import ht4.u0;

/* loaded from: classes9.dex */
public abstract class a implements o0 {

    /* renamed from: d */
    public int f394124d = 0;

    public abstract IEvent a(String str);

    public abstract q0 b();

    public void c() {
        q0 q0VarB;
        if (this.f394124d == 0 && (q0VarB = b()) != null) {
            q0VarB.add(this);
        }
        this.f394124d++;
    }

    public void d() {
        q0 q0VarB;
        int i16 = this.f394124d;
        if (i16 == 0) {
            return;
        }
        int i17 = i16 - 1;
        this.f394124d = i17;
        if (i17 != 0 || (q0VarB = b()) == null) {
            return;
        }
        q0VarB.remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        MStorageNotifyEvent mStorageNotifyEvent = new MStorageNotifyEvent();
        mStorageNotifyEvent.f51836g.f213673a = a(str);
        mStorageNotifyEvent.e();
    }
}
