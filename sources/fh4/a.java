package fh4;

import android.content.pm.PackageManager;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f229380d;

    public a(b bVar, byte[] bArr) {
        this.f229380d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() throws PackageManager.NameNotFoundException {
        com.tencent.mm.plugin.wear.model.g.fa().e(this.f229380d);
    }
}
