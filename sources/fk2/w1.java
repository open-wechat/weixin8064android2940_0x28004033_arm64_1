package fk2;

import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class w1 extends r4 {

    /* renamed from: w, reason: collision with root package name */
    public int f230674w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230674w = -1;
        this.f230523p = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c A[Catch: JSONException -> 0x0136, TryCatch #0 {JSONException -> 0x0136, blocks: (B:12:0x0036, B:14:0x0054, B:15:0x005a, B:19:0x007e, B:21:0x0084, B:23:0x008a, B:26:0x0091, B:31:0x009c, B:71:0x012d, B:33:0x00ab, B:35:0x00b1, B:37:0x00b7, B:40:0x00bf, B:41:0x00cc, B:43:0x00d0, B:46:0x00d7, B:48:0x00dd, B:50:0x00e4, B:52:0x00ef, B:54:0x00fd, B:56:0x0103, B:58:0x0109, B:60:0x010f, B:62:0x0113, B:70:0x0122), top: B:76:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0122 A[Catch: JSONException -> 0x0136, TryCatch #0 {JSONException -> 0x0136, blocks: (B:12:0x0036, B:14:0x0054, B:15:0x005a, B:19:0x007e, B:21:0x0084, B:23:0x008a, B:26:0x0091, B:31:0x009c, B:71:0x012d, B:33:0x00ab, B:35:0x00b1, B:37:0x00b7, B:40:0x00bf, B:41:0x00cc, B:43:0x00d0, B:46:0x00d7, B:48:0x00dd, B:50:0x00e4, B:52:0x00ef, B:54:0x00fd, B:56:0x0103, B:58:0x0109, B:60:0x010f, B:62:0x0113, B:70:0x0122), top: B:76:0x0036 }] */
    @Override // fk2.r4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject C0(fk2.t4 r15) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.w1.C0(fk2.t4):org.json.JSONObject");
    }

    @Override // fk2.r4
    public void D0(String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (kotlin.jvm.internal.o.b(invokeSource, "onRelease")) {
            return;
        }
        super.D0(invokeSource);
    }

    @Override // fk2.r4, fk2.o0, h42.d
    public void o0() {
        super.o0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderMusicTopicTwoFeedFlowReporter", "onRelease", null);
    }

    @Override // fk2.r4, fk2.o0
    public void x0() {
        if (this.f230523p) {
            super.x0();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMusicTopicTwoFeedFlowReporter", "onInvisible", null);
        }
    }
}
