package l74;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class a implements n74.a {

    /* renamed from: a */
    public final /* synthetic */ f f296452a;

    public a(f fVar) {
        this.f296452a = fVar;
    }

    @Override // n74.a
    public void a(int i16) {
        m2.j("MicroMsg.TingCommentController", "onFooterShowEnd", null);
        f fVar = this.f296452a;
        fVar.f296466c = true;
        n74.a aVar = fVar.f296474k;
        if (aVar != null) {
            aVar.a(i16);
        }
    }

    @Override // n74.a
    public void b() {
        m2.j("MicroMsg.TingCommentController", "onFooterHideStart", null);
        n74.a aVar = this.f296452a.f296474k;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // n74.a
    public void c() {
        m2.j("MicroMsg.TingCommentController", "onEmoticonBoardHide", null);
        f fVar = this.f296452a;
        fVar.f296466c = false;
        n74.a aVar = fVar.f296474k;
        if (aVar != null) {
            aVar.c();
        }
        fVar.g();
    }

    @Override // n74.a
    public void d() {
        m2.j("MicroMsg.TingCommentController", "onEmoticonBoardShow", null);
        f fVar = this.f296452a;
        fVar.f296466c = true;
        n74.a aVar = fVar.f296474k;
        if (aVar != null) {
            aVar.d();
        }
        FrameLayout frameLayout = fVar.f296468e;
        if (frameLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        }
        frameLayout.setLayoutParams(layoutParams);
    }

    @Override // n74.a
    public void e(int i16) {
        m2.j("MicroMsg.TingCommentController", "onKeyBoardShow height: " + i16, null);
        n74.a aVar = this.f296452a.f296474k;
        if (aVar != null) {
            aVar.e(i16);
        }
    }

    @Override // n74.a
    public void f() {
        m2.j("MicroMsg.TingCommentController", "onKeyBoardHide", null);
        n74.a aVar = this.f296452a.f296474k;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // n74.a
    public void g() {
        m2.j("MicroMsg.TingCommentController", "onFooterHideEnd", null);
        f fVar = this.f296452a;
        fVar.f296466c = false;
        n74.a aVar = fVar.f296474k;
        if (aVar != null) {
            aVar.g();
        }
        fVar.g();
    }

    @Override // n74.a
    public void h(int i16) {
        m2.j("MicroMsg.TingCommentController", "onFooterShowStart footerHeight: " + i16, null);
        f fVar = this.f296452a;
        n74.a aVar = fVar.f296474k;
        if (aVar != null) {
            aVar.h(i16);
        }
        FrameLayout frameLayout = fVar.f296468e;
        if (frameLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        }
        frameLayout.setLayoutParams(layoutParams);
    }
}
