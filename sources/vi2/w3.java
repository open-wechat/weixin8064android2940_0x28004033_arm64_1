package vi2;

import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382433d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(PostMainUIC postMainUIC) {
        super(0);
        this.f382433d = postMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f382433d.getIntent().getStringExtra("key_jump_id");
        return stringExtra != null ? wk5.i0.r(stringExtra, ",", ";", false) : "";
    }
}
