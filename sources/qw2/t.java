package qw2;

import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveResult;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f340644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(0);
        this.f340644d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f340644d.finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
        return oh5.f0.f319900a;
    }
}
