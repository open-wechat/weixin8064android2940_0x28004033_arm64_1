package r34;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL;

/* loaded from: classes11.dex */
public abstract class e extends Binder implements ILiveConEngineCallback_AIDL {
    public e() {
        attachInterface(this, "com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL
    public abstract /* synthetic */ void keep_OnError(int i16);

    @Override // com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL
    public abstract /* synthetic */ void keep_OnOpenSuccess();

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL");
            return true;
        }
        if (i16 == 1) {
            keep_OnOpenSuccess();
            parcel2.writeNoException();
        } else {
            if (i16 != 2) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            keep_OnError(parcel.readInt());
            parcel2.writeNoException();
        }
        return true;
    }
}
