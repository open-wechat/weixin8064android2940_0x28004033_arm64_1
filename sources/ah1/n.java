package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3427e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3428f;

    public n(v vVar, ArrayList arrayList, long j16) {
        this.f3426d = vVar;
        this.f3427e = arrayList;
        this.f3428f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f3426d;
        kh1.g gVar = vVar.f3508c;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mUDiskChannel");
            throw null;
        }
        ArrayList arrayListL = gVar.l(this.f3427e);
        boolean zIsEmpty = arrayListL.isEmpty();
        long j16 = this.f3428f;
        if (zIsEmpty) {
            m2.e(vVar.f3506a, "Get dir sizes failed!", null);
            com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
            if (w0Var != null) {
                w0Var.B(j16, -2, new ArrayList());
                return;
            }
            return;
        }
        m2.j(vVar.f3506a, "Get dir sizes count: " + arrayListL.size(), null);
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.B(j16, 0, arrayListL);
        }
    }
}
