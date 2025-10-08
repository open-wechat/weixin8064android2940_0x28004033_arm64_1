package l83;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f296607d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var) {
        super(0);
        this.f296607d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.MT.MultiTalkAvatarView", "refreshVideoState: on video view first frame", null);
        i0 i0Var = this.f296607d;
        ah0.v.V(new d0(i0Var));
        i0Var.getVideoView().setOnFrame(e0.f296605d);
        return oh5.f0.f319900a;
    }
}
