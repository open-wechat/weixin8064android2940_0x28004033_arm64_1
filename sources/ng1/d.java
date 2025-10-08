package ng1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ byte[] f311060d;

    /* renamed from: e */
    public final /* synthetic */ f f311061e;

    public d(f fVar, int i16, byte[] bArr) {
        this.f311061e = fVar;
        this.f311060d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f311061e;
        if (fVar.f311081a.booleanValue()) {
            m2.e("MicroMsg.BakOldJavaEngine", "engine has stop", null);
        } else {
            fVar.f311084d.post(new e(fVar, this.f311060d));
        }
    }
}
