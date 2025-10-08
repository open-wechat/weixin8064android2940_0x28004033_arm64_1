package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public abstract class RemoteCreator<T> {
    private final String zzabo;
    private T zzabp;

    public static class RemoteCreatorException extends Exception {
        public RemoteCreatorException(String str) {
            super(str);
        }

        public RemoteCreatorException(String str, Throwable th6) {
            super(str, th6);
        }
    }

    public RemoteCreator(String str) {
        this.zzabo = str;
    }

    public abstract T getRemoteCreator(IBinder iBinder);

    public final T getRemoteCreatorInstance(Context context) throws RemoteCreatorException {
        if (this.zzabp == null) {
            Preconditions.checkNotNull(context);
            Context remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
            if (remoteContext == null) {
                throw new RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.zzabp = getRemoteCreator((IBinder) remoteContext.getClassLoader().loadClass(this.zzabo).newInstance());
            } catch (ClassNotFoundException e16) {
                throw new RemoteCreatorException("Could not load creator class.", e16);
            } catch (IllegalAccessException e17) {
                throw new RemoteCreatorException("Could not access creator.", e17);
            } catch (InstantiationException e18) {
                throw new RemoteCreatorException("Could not instantiate creator.", e18);
            }
        }
        return this.zzabp;
    }
}
