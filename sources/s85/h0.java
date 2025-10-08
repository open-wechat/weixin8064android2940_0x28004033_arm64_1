package s85;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes13.dex */
public final class h0 implements x85.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f353898a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f353899b;

    public h0(p0 p0Var, boolean z16) {
        this.f353898a = p0Var;
        this.f353899b = z16;
    }

    public void a(x85.b op5) {
        boolean z16;
        kotlin.jvm.internal.o.g(op5, "op");
        int iOrdinal = op5.ordinal();
        de4.t tVar = de4.t.MP_ROOM_TYPE_VIDEO;
        p0 p0Var = this.f353898a;
        boolean z17 = this.f353899b;
        if (iOrdinal == 0) {
            de4.t tVar2 = p0Var.f353942b;
            m2.j("MicroMsg.VoIPMP.CoreV2", "onBannerOperationDone:SlideUpward :isSubCall: " + z17, null);
            if (!z17) {
                kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new f0(p0Var, null), 3, null);
                return;
            }
            de4.t roomType = p0Var.f353942b;
            kotlin.jvm.internal.o.g(roomType, "roomType");
            z16 = roomType == tVar;
            Context context = a3.f181960a;
            u7.m(context, is4.a.r(context, z16 ? R.string.kbn : R.string.kbp));
            return;
        }
        if (iOrdinal == 1) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new c0(z17, p0Var, null), 3, null);
            return;
        }
        if (iOrdinal == 2) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new e0(p0Var, z17, null), 3, null);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        de4.t roomType2 = p0Var.f353942b;
        if (!z17) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new g0(p0Var, null), 3, null);
            return;
        }
        kotlin.jvm.internal.o.g(roomType2, "roomType");
        z16 = roomType2 == tVar;
        Context context2 = a3.f181960a;
        u7.m(context2, is4.a.r(context2, z16 ? R.string.kbm : R.string.kbo));
    }
}
