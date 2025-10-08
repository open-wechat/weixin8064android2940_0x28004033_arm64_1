package x02;

import com.tencent.mm.plugin.fav.ui.b3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f419156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f419157e;

    public c(int i16, Runnable runnable) {
        this.f419156d = i16;
        this.f419157e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b3 b3VarA = b3.f94946c.a();
        int i16 = this.f419156d;
        if (b3VarA.a(i16)) {
            m2.j("MicroMsg.FavFinderStorage", "[remove] use pos remove item in favIdList & favItemList, currentThread = " + Thread.currentThread().getName(), null);
            b3VarA.f94949b.remove(i16);
            b3VarA.f94948a.remove(i16);
            m2.j("MicroMsg.FavFinderStorage", "[remove] remove success, position = " + i16, null);
        } else {
            m2.e("MicroMsg.FavFinderStorage", "[remove] position invalid return", null);
        }
        this.f419157e.run();
    }
}
