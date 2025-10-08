package bs0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.bb2;

/* loaded from: classes6.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f17679d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d0 d0Var) {
        super(0);
        this.f17679d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra = this.f17679d.getIntent().getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO");
        bb2 bb2Var = new bb2();
        if (byteArrayExtra != null) {
            try {
                bb2Var.parseFrom(byteArrayExtra);
                return bb2Var;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        return null;
    }
}
