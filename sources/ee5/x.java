package ee5;

import android.os.Message;

/* loaded from: classes11.dex */
public final class x extends o {

    /* renamed from: h, reason: collision with root package name */
    public final Object f220813h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b serial) {
        super(serial, null);
        kotlin.jvm.internal.o.g(serial, "serial");
        this.f220813h = new Object();
    }

    @Override // ee5.o
    public n a(Message message) {
        return new w(this, message);
    }
}
