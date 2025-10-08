package s61;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class k implements a {

    /* renamed from: d, reason: collision with root package name */
    public final k6 f352167d;

    /* renamed from: e, reason: collision with root package name */
    public l f352168e;

    /* renamed from: f, reason: collision with root package name */
    public ne1.h f352169f;

    public k(k6 runtime) {
        o.g(runtime, "runtime");
        this.f352167d = runtime;
    }

    public final int a(int i16, int i17) {
        if (i16 == i17) {
            return 0;
        }
        if (i16 < i17) {
            m2.s("MicroMsg.SnapshotWebViewService", "scrollContentTo warning, currentY:" + i16 + " scrollToY:" + i17, null);
            return i17 - i16;
        }
        m2.s("MicroMsg.SnapshotWebViewService", "scrollContentTo error, currentY:" + i16 + " scrollToY:" + i17, null);
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(int r28, int r29, int r30, int r31, int r32, int r33, long r34, kotlin.coroutines.Continuation r36) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 811
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s61.k.b(int, int, int, int, int, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
