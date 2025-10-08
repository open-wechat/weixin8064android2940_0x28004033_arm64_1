package fn2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f232140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f232142f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(g gVar, String str, e eVar) {
        super(0);
        this.f232140d = gVar;
        this.f232141e = str;
        this.f232142f = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f232140d;
        if (gVar.f232100a) {
            StringBuilder sb6 = new StringBuilder("PLAY_onPlayerPrepare#onDownloaderStart ");
            sb6.append(this.f232141e);
            sb6.append(' ');
            e eVar = this.f232142f;
            sb6.append(eVar);
            m2.j("FinderNetworkFlowReport", sb6.toString(), null);
            eVar.B = true;
            eVar.C = false;
            e.V.c(eVar, gVar.f232101b);
        }
        return oh5.f0.f319900a;
    }
}
