package vu;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes12.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final m f386165d = new m();

    @Override // java.lang.Runnable
    public final void run() {
        List list = p.f386170a;
        m2.j("BrandEcsNotifyTimerMgr", "[BRS BSNotifyTimerMgr] Timer triggered", null);
        m2.j("BrandEcsNotifyTimerMgr", "[BRS BSNotifyTimerMgr]performUpdate onUpdateMainSession...", null);
        ku.h.f294039a.a();
    }
}
