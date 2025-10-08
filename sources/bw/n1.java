package bw;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class n1 implements p1 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f18510d;

    public n1(IBinder iBinder) {
        this.f18510d = iBinder;
    }

    @Override // bw.p1
    public void Yf(String str, long j16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.feature.chatbot.IPCChattingUICallback");
            parcelObtain.writeString(str);
            parcelObtain.writeLong(j16);
            this.f18510d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f18510d;
    }

    @Override // bw.p1
    public void onCancel() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.feature.chatbot.IPCChattingUICallback");
            this.f18510d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
