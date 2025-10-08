package xs0;

import wq4.ky5;

/* loaded from: classes4.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f427477d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(v2 v2Var) {
        super(0);
        this.f427477d = v2Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra = this.f427477d.getIntent().getByteArrayExtra("key_video_template_info");
        if (byteArrayExtra == null) {
            return null;
        }
        ky5 ky5Var = new ky5();
        try {
            ky5Var.parseFrom(byteArrayExtra);
            return ky5Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            return ky5Var;
        }
    }
}
