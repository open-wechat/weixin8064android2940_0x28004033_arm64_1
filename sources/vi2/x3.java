package vi2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f382442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f382443f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(PostMainUIC postMainUIC, FinderJumpInfo finderJumpInfo, AppCompatActivity appCompatActivity) {
        super(0);
        this.f382441d = postMainUIC;
        this.f382442e = finderJumpInfo;
        this.f382443f = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        PostMainUIC postMainUIC = this.f382441d;
        hp2.o oVarN3 = postMainUIC.N3();
        FinderJumpInfo finderJumpInfo = this.f382442e;
        oVarN3.I = finderJumpInfo;
        postMainUIC.getIntent().putExtra("JUMP_INFO", finderJumpInfo.toByteArray());
        AppCompatActivity activity = this.f382443f;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((h1) d05.z.f207384a.a(activity).a(h1.class)).D3(finderJumpInfo, true);
        return oh5.f0.f319900a;
    }
}
