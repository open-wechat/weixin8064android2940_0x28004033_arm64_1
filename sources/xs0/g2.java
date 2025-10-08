package xs0;

import wq4.bb2;

/* loaded from: classes6.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f427376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(l2 l2Var) {
        super(0);
        this.f427376d = l2Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra;
        l2 l2Var = this.f427376d;
        if (l2Var.getIntent().hasExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO") && (byteArrayExtra = l2Var.getIntent().getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO")) != null) {
            bb2 bb2Var = new bb2();
            try {
                bb2Var.parseFrom(byteArrayExtra);
                return bb2Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        return null;
    }
}
