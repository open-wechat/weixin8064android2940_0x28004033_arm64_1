package ls0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f299518e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(f2 f2Var, boolean z16) {
        super(1);
        this.f299517d = f2Var;
        this.f299518e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.p it = (di5.p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f299517d.f299566d.Y(this.f299518e, new com.tencent.maas.camstudio.h0(it) { // from class: ls0.j1

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.p f299711a;

            {
                kotlin.jvm.internal.o.g(it, "function");
                this.f299711a = it;
            }

            @Override // com.tencent.maas.camstudio.h0
            public final /* synthetic */ void a(MJRecordingFinishInfo mJRecordingFinishInfo, MJError mJError) {
                this.f299711a.invoke(mJRecordingFinishInfo, mJError);
            }
        });
        return oh5.f0.f319900a;
    }
}
