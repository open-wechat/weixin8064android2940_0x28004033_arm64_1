package r34;

import android.os.IBinder;
import android.os.Parcel;
import com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL;

/* loaded from: classes11.dex */
public class d implements ILiveConEngineCallback_AIDL {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f341796d;

    public d(IBinder iBinder) {
        this.f341796d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f341796d;
    }

    @Override // com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL
    public void keep_OnError(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL");
            parcelObtain.writeInt(i16);
            this.f341796d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL
    public void keep_OnOpenSuccess() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL");
            this.f341796d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
