package f74;

import com.tencent.pigeon.ting.TingMusicCommentCallBack;

/* loaded from: classes.dex */
public final class y0 implements n74.a {

    /* renamed from: a */
    public final /* synthetic */ a1 f227105a;

    public y0(a1 a1Var) {
        this.f227105a = a1Var;
    }

    @Override // n74.a
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterTingCommentPlugin", "onFooterShowEnd footerHeight: " + i16, null);
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f227105a.f226586d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(2L, i16, w0.f227070d);
        }
    }

    @Override // n74.a
    public void b() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f227105a.f226586d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(3L, 0L, v0.f227042d);
        }
    }

    @Override // n74.a
    public void c() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f227105a.f226586d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(6L, 0L, s0.f226957d);
        }
    }

    @Override // n74.a
    public void d() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f227105a.f226586d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(5L, 0L, t0.f226975d);
        }
    }

    @Override // n74.a
    public void e(int i16) {
    }

    @Override // n74.a
    public void f() {
    }

    @Override // n74.a
    public void g() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f227105a.f226586d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(4L, 0L, u0.f227008d);
        }
    }

    @Override // n74.a
    public void h(int i16) {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f227105a.f226586d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(1L, i16, x0.f227081d);
        }
    }
}
