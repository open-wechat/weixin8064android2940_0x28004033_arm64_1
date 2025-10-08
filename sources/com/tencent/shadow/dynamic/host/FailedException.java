package com.tencent.shadow.dynamic.host;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* loaded from: classes11.dex */
public class FailedException extends Exception implements Parcelable {
    public static final Parcelable.Creator<FailedException> CREATOR = new Parcelable.Creator<FailedException>() { // from class: com.tencent.shadow.dynamic.host.FailedException.1
        @Override // android.os.Parcelable.Creator
        public FailedException createFromParcel(Parcel parcel) {
            return new FailedException(parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public FailedException[] newArray(int i16) {
            return new FailedException[i16];
        }
    };
    public static final int ERROR_CODE_FILE_NOT_FOUND_EXCEPTION = 3003;
    public static final int ERROR_CODE_RELOAD_LOADER_EXCEPTION = 3008;
    public static final int ERROR_CODE_RELOAD_RUNTIME_EXCEPTION = 3007;
    public static final int ERROR_CODE_REMOTE_EXCEPTION = 3001;
    public static final int ERROR_CODE_RESET_UUID_EXCEPTION = 3006;
    public static final int ERROR_CODE_RUNTIME_EXCEPTION = 3002;
    public static final int ERROR_CODE_UUID_MANAGER_DEAD_EXCEPTION = 3005;
    public static final int ERROR_CODE_UUID_MANAGER_NULL_EXCEPTION = 3004;
    public static final int ERROR_PLUGIN_PROCESS_LOADER_NOT_LOADED = 3010;
    public static final int FRAMEWORK_MANAGER_LOAD_ERROR = 1008;
    public final int errorCode;
    public final String errorMessage;

    /* renamed from: com.tencent.shadow.dynamic.host.FailedException$1 */
    public class AnonymousClass1 implements Parcelable.Creator<FailedException> {
        @Override // android.os.Parcelable.Creator
        public FailedException createFromParcel(Parcel parcel) {
            return new FailedException(parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public FailedException[] newArray(int i16) {
            return new FailedException[i16];
        }
    }

    public FailedException(RemoteException remoteException) {
        super("3001:" + remoteException.getClass().getSimpleName() + ":" + remoteException.getMessage());
        this.errorCode = 3001;
        this.errorMessage = getMessage();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.errorMessage);
        parcel.writeInt(this.errorCode);
    }

    public FailedException(RuntimeException runtimeException) {
        super("3002:" + runtimeException.getClass().getSimpleName() + ":" + runtimeException.getMessage());
        this.errorCode = 3002;
        this.errorMessage = getMessage();
    }

    public FailedException(int i16, String str) {
        super(i16 + ":" + str);
        this.errorCode = i16;
        this.errorMessage = str;
    }

    public FailedException(ErrorInfo errorInfo) {
        super(errorInfo.errno + ":" + errorInfo.errMsg);
        this.errorCode = errorInfo.errno;
        this.errorMessage = errorInfo.errMsg;
    }
}
