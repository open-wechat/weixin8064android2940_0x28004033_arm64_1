package bw;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public abstract class o1 extends Binder implements p1 {

    /* renamed from: d */
    public static final /* synthetic */ int f18512d = 0;

    public o1() {
        attachInterface(this, "com.tencent.mm.feature.chatbot.IPCChattingUICallback");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.feature.chatbot.IPCChattingUICallback");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.feature.chatbot.IPCChattingUICallback");
            return true;
        }
        if (i16 == 1) {
            ((r) this).Yf(parcel.readString(), parcel.readLong());
            parcel2.writeNoException();
        } else {
            if (i16 != 2) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            ((r) this).onCancel();
            parcel2.writeNoException();
        }
        return true;
    }
}
