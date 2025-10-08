package ff3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f228693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228694e;

    public a(i8 i8Var, boolean z16) {
        this.f228693d = i8Var;
        this.f228694e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f228694e;
        i8 i8Var = this.f228693d;
        bf3.i.f(i8Var, z16);
        m2.j("MicroMsg.C2CPreDownloadPLC", "c2c pre download: image msg open, msgId:" + i8Var.getMsgId(), null);
    }
}
