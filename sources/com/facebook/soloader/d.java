package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import java.io.File;

/* loaded from: classes11.dex */
public class d extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public Context f25645a;

    /* renamed from: b, reason: collision with root package name */
    public int f25646b;

    /* renamed from: c, reason: collision with root package name */
    public f f25647c;

    public d(Context context, int i16) {
        Context applicationContext = context.getApplicationContext();
        this.f25645a = applicationContext;
        if (applicationContext == null) {
            String str = context.getApplicationInfo().nativeLibraryDir;
            this.f25645a = context;
        }
        this.f25646b = i16;
        this.f25647c = new f(new File(this.f25645a.getApplicationInfo().nativeLibraryDir), i16);
    }

    @Override // com.facebook.soloader.d0
    public int a(String str, int i16, StrictMode.ThreadPolicy threadPolicy) {
        return this.f25647c.a(str, i16, threadPolicy);
    }

    @Override // com.facebook.soloader.d0
    public void b(int i16) {
        this.f25647c.b(i16);
    }

    public boolean c() throws PackageManager.NameNotFoundException {
        File file = this.f25647c.f25651a;
        try {
            Context context = this.f25645a;
            Context contextCreatePackageContext = context.createPackageContext(context.getPackageName(), 0);
            File file2 = new File(contextCreatePackageContext.getApplicationInfo().nativeLibraryDir);
            if (file.equals(file2)) {
                return false;
            }
            file.toString();
            file2.toString();
            int i16 = this.f25646b | 1;
            this.f25646b = i16;
            this.f25647c = new f(file2, i16);
            this.f25645a = contextCreatePackageContext;
            return true;
        } catch (PackageManager.NameNotFoundException e16) {
            throw new RuntimeException(e16);
        }
    }

    @Override // com.facebook.soloader.d0
    public String toString() {
        return this.f25647c.toString();
    }
}
