package kf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingMusicCommentCallBack;

/* loaded from: classes.dex */
public final class h implements hf1.a {

    /* renamed from: a */
    public final /* synthetic */ i f289035a;

    public h(i iVar) {
        this.f289035a = iVar;
    }

    @Override // hf1.a
    public void a(int i16) {
        m2.j("MicroMsg.FlutterBizAudioCommentPlugin", "onFooterShowEnd footerHeight: " + i16, null);
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f289035a.f289037d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(2L, i16, f.f289029d);
        }
    }

    @Override // hf1.a
    public void b() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f289035a.f289037d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(3L, 0L, e.f289025d);
        }
    }

    @Override // hf1.a
    public void c() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f289035a.f289037d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(6L, 0L, b.f289006d);
        }
    }

    @Override // hf1.a
    public void d() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f289035a.f289037d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(5L, 0L, c.f289012d);
        }
    }

    @Override // hf1.a
    public void e(int i16) {
    }

    @Override // hf1.a
    public void f() {
    }

    @Override // hf1.a
    public void g() {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f289035a.f289037d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(4L, 0L, d.f289020d);
        }
    }

    @Override // hf1.a
    public void h(int i16) {
        TingMusicCommentCallBack tingMusicCommentCallBack = this.f289035a.f289037d;
        if (tingMusicCommentCallBack != null) {
            tingMusicCommentCallBack.onCommentInputViewShow(1L, i16, g.f289030d);
        }
    }
}
