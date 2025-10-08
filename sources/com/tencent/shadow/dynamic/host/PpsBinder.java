package com.tencent.shadow.dynamic.host;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.dynamic.host.ISystemServiceManager;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes11.dex */
class PpsBinder extends Binder {
    static final String DESCRIPTOR = "com.tencent.shadow.dynamic.host.PpsBinder";
    static final int TRANSACTION_CODE_FAILED_EXCEPTION = 1;
    static final int TRANSACTION_CODE_NO_EXCEPTION = 0;
    static final int TRANSACTION_checkPpsId = 10;
    static final int TRANSACTION_exit = 4;
    static final int TRANSACTION_getPluginLoader = 6;
    static final int TRANSACTION_getPpsStatus = 5;
    static final int TRANSACTION_initCrashHandlerByFd = 9;
    static final int TRANSACTION_loadPluginLoader = 2;
    static final int TRANSACTION_loadPluginLoaderByApk = 8;
    static final int TRANSACTION_loadRuntime = 1;
    static final int TRANSACTION_setHostOpenedFds = 11;
    static final int TRANSACTION_setSystemService = 7;
    static final int TRANSACTION_setUuidManager = 3;
    private final PluginProcessService mPps;

    public PpsBinder(PluginProcessService pluginProcessService) {
        this.mPps = pluginProcessService;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) throws InterruptedException, IOException, RemoteException {
        if (i16 == 1598968902) {
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
        switch (i16) {
            case 1:
                parcel.enforceInterface(DESCRIPTOR);
                try {
                    this.mPps.loadRuntime(parcel.readString());
                    parcel2.writeInt(0);
                } catch (FailedException e16) {
                    parcel2.writeInt(1);
                    e16.writeToParcel(parcel2, 0);
                }
                return true;
            case 2:
                parcel.enforceInterface(DESCRIPTOR);
                try {
                    this.mPps.loadPluginLoader(parcel.readString());
                    parcel2.writeInt(0);
                } catch (FailedException e17) {
                    parcel2.writeInt(1);
                    e17.writeToParcel(parcel2, 0);
                }
                return true;
            case 3:
                parcel.enforceInterface(DESCRIPTOR);
                IBinder strongBinder = parcel.readStrongBinder();
                this.mPps.setUuidManager(strongBinder != null ? new BinderUuidManager(strongBinder) : null);
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface(DESCRIPTOR);
                this.mPps.exit();
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.enforceInterface(DESCRIPTOR);
                PpsStatus ppsStatus = this.mPps.getPpsStatus();
                parcel2.writeNoException();
                ppsStatus.writeToParcel(parcel2, 1);
                return true;
            case 6:
                parcel.enforceInterface(DESCRIPTOR);
                IBinder pluginLoader = this.mPps.getPluginLoader();
                parcel2.writeNoException();
                parcel2.writeStrongBinder(pluginLoader);
                return true;
            case 7:
                parcel.enforceInterface(DESCRIPTOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                this.mPps.setSystemService(strongBinder2 != null ? new ISystemServiceManager.Proxy(strongBinder2) : null);
                parcel2.writeNoException();
                return true;
            case 8:
                parcel.enforceInterface(DESCRIPTOR);
                try {
                    this.mPps.loadPluginLoaderByApk(parcel.readString(), parcel.readInt() != 0 ? InstalledApk.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeInt(0);
                } catch (FailedException e18) {
                    parcel2.writeInt(1);
                    e18.writeToParcel(parcel2, 0);
                }
                return true;
            case 9:
                parcel.enforceInterface(DESCRIPTOR);
                this.mPps.initCrashHandlerByFd(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 10:
                parcel.enforceInterface(DESCRIPTOR);
                PpsStatus ppsStatusCheckPpsId = this.mPps.checkPpsId(parcel.readString());
                parcel2.writeNoException();
                ppsStatusCheckPpsId.writeToParcel(parcel2, 1);
                return true;
            case 11:
                parcel.enforceInterface(DESCRIPTOR);
                int i18 = parcel.readInt();
                HashMap map = new HashMap();
                for (int i19 = 0; i19 < i18; i19++) {
                    map.put(parcel.readString(), (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel));
                }
                this.mPps.setHostOpenedFds(map);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
