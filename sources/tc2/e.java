package tc2;

import iq1.l;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import vh0.g;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class e extends l {

    /* renamed from: g, reason: collision with root package name */
    public final g f363593g;

    /* renamed from: h, reason: collision with root package name */
    public final long f363594h;

    /* renamed from: i, reason: collision with root package name */
    public final String f363595i;

    /* renamed from: j, reason: collision with root package name */
    public final jp1 f363596j;

    /* renamed from: k, reason: collision with root package name */
    public final String f363597k;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(g liveRoomInfo, long j16, String commentScene, jp1 jp1Var, o0 o0Var, int i16, i iVar) {
        commentScene = (i16 & 4) != 0 ? "" : commentScene;
        jp1Var = (i16 & 8) != 0 ? null : jp1Var;
        o0 coroutineDispatcher = (i16 & 16) != 0 ? p1.f293216c : o0Var;
        o.g(liveRoomInfo, "liveRoomInfo");
        o.g(commentScene, "commentScene");
        o.g(coroutineDispatcher, "coroutineDispatcher");
        super(new b(liveRoomInfo), null, null, coroutineDispatcher, 6, null);
        this.f363593g = liveRoomInfo;
        this.f363594h = j16;
        this.f363595i = commentScene;
        this.f363596j = jp1Var;
        this.f363597k = "LiveVisitorCoreLoadTask";
    }

    @Override // iq1.l
    public String f() {
        return this.f363597k;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tc2.e.m(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
