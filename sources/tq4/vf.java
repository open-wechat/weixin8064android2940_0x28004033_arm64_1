package tq4;

import android.os.Binder;
import android.os.IBinder;

/* loaded from: classes11.dex */
public abstract class vf extends Binder implements wf {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f366681d = 0;

    public vf() {
        attachInterface(this, "com.tencent.mm.protocal.IMMBaseReq_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0112  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTransact(int r11, android.os.Parcel r12, android.os.Parcel r13, int r14) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tq4.vf.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }
}
