package vi2;

import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382318d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(PostMainUIC postMainUIC) {
        super(0);
        this.f382318d = postMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f382318d.getIntent().getStringExtra("vst_id");
        return stringExtra == null ? "" : stringExtra;
    }
}
