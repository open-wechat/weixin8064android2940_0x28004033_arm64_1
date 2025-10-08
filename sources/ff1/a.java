package ff1;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class a implements hf1.a {

    /* renamed from: a */
    public final /* synthetic */ f f228638a;

    public a(f fVar) {
        this.f228638a = fVar;
    }

    @Override // hf1.a
    public void a(int i16) {
        m2.j("MicroMsg.BizCommentController", "onFooterShowEnd", null);
        f fVar = this.f228638a;
        fVar.f228652c = true;
        hf1.a aVar = fVar.f228660k;
        if (aVar != null) {
            aVar.a(i16);
        }
    }

    @Override // hf1.a
    public void b() {
        m2.j("MicroMsg.BizCommentController", "onFooterHideStart", null);
        hf1.a aVar = this.f228638a.f228660k;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // hf1.a
    public void c() {
        m2.j("MicroMsg.BizCommentController", "onEmoticonBoardHide", null);
        f fVar = this.f228638a;
        fVar.f228652c = false;
        hf1.a aVar = fVar.f228660k;
        if (aVar != null) {
            aVar.c();
        }
        fVar.g();
    }

    @Override // hf1.a
    public void d() {
        m2.j("MicroMsg.BizCommentController", "onEmoticonBoardShow", null);
        f fVar = this.f228638a;
        fVar.f228652c = true;
        hf1.a aVar = fVar.f228660k;
        if (aVar != null) {
            aVar.d();
        }
        FrameLayout frameLayout = fVar.f228654e;
        if (frameLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        }
        frameLayout.setLayoutParams(layoutParams);
    }

    @Override // hf1.a
    public void e(int i16) {
        m2.j("MicroMsg.BizCommentController", "onKeyBoardShow height: " + i16, null);
        hf1.a aVar = this.f228638a.f228660k;
        if (aVar != null) {
            aVar.e(i16);
        }
    }

    @Override // hf1.a
    public void f() {
        m2.j("MicroMsg.BizCommentController", "onKeyBoardHide", null);
        hf1.a aVar = this.f228638a.f228660k;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // hf1.a
    public void g() {
        m2.j("MicroMsg.BizCommentController", "onFooterHideEnd", null);
        f fVar = this.f228638a;
        fVar.f228652c = false;
        hf1.a aVar = fVar.f228660k;
        if (aVar != null) {
            aVar.g();
        }
        fVar.g();
    }

    @Override // hf1.a
    public void h(int i16) {
        m2.j("MicroMsg.BizCommentController", "onFooterShowStart footerHeight: " + i16, null);
        f fVar = this.f228638a;
        hf1.a aVar = fVar.f228660k;
        if (aVar != null) {
            aVar.h(i16);
        }
        FrameLayout frameLayout = fVar.f228654e;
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
