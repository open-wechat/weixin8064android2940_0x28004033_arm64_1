package h52;

import android.content.Context;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.plugin.scanner.j1;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.o;
import qo4.w1;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f259125a;

    /* renamed from: b, reason: collision with root package name */
    public final String f259126b;

    /* renamed from: c, reason: collision with root package name */
    public final MMGestureGallery f259127c;

    /* renamed from: d, reason: collision with root package name */
    public final x f259128d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f259129e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f259130f;

    /* renamed from: g, reason: collision with root package name */
    public i1 f259131g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f259132h;

    /* renamed from: i, reason: collision with root package name */
    public final w1 f259133i;

    public i(MMActivity context, String curFilename, MMGestureGallery gallery, x photoTransLogic, di5.a isCurrentImgCanShowTransEntrance, di5.a isCurrentImgCanShowOCREntrance) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(curFilename, "curFilename");
        kotlin.jvm.internal.o.g(gallery, "gallery");
        kotlin.jvm.internal.o.g(photoTransLogic, "photoTransLogic");
        kotlin.jvm.internal.o.g(isCurrentImgCanShowTransEntrance, "isCurrentImgCanShowTransEntrance");
        kotlin.jvm.internal.o.g(isCurrentImgCanShowOCREntrance, "isCurrentImgCanShowOCREntrance");
        this.f259125a = context;
        this.f259126b = curFilename;
        this.f259127c = gallery;
        this.f259128d = photoTransLogic;
        this.f259129e = isCurrentImgCanShowTransEntrance;
        this.f259130f = isCurrentImgCanShowOCREntrance;
        this.f259132h = j1.f149416c;
        bv4.m mVarC = n0.c(w1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f259133i = new com.tencent.mm.pluginsdk.forward.m();
        context.getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.finder.feed.ui.commentimage.menu.FinderCommentImageMenu$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onPause(y owner) {
                o.g(owner, "owner");
                this.f104108d.f259133i.getClass();
            }

            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onResume(y owner) {
                o.g(owner, "owner");
                this.f104108d.f259133i.getClass();
            }
        });
    }

    public final void a() {
        i1 i1Var = this.f259131g;
        MMActivity mMActivity = this.f259125a;
        if (i1Var == null) {
            i1 i1Var2 = new i1((Context) mMActivity, 0, false);
            this.f259131g = i1Var2;
            i1Var2.f198461i = new a(this);
            i1Var2.f198463m = new b(this);
            i1Var2.f198469q = new c(this);
            i1Var2.f198475t = new d(this);
            i1Var2.f198464n = new e(this);
            i1Var2.f198477u = new h(this);
        }
        if (this.f259128d.f259165i == 1 || mMActivity.isFinishing()) {
            return;
        }
        i1 i1Var3 = this.f259131g;
        if (i1Var3 != null) {
            i1Var3.u();
        } else {
            kotlin.jvm.internal.o.o("menu");
            throw null;
        }
    }
}
