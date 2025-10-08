package lw3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import s65.v2;
import ui3.z;
import vj.n9;
import vj.p9;
import vj.q9;

/* loaded from: classes13.dex */
public final class m extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f301205f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f301206g;

    /* renamed from: h, reason: collision with root package name */
    public qq4.q f301207h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f301208i;

    /* renamed from: m, reason: collision with root package name */
    public int f301209m;

    /* renamed from: n, reason: collision with root package name */
    public int f301210n;

    /* renamed from: o, reason: collision with root package name */
    public int f301211o;

    /* renamed from: p, reason: collision with root package name */
    public v65.f f301212p;

    /* renamed from: q, reason: collision with root package name */
    public Bitmap f301213q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        this.f301205f = oh5.h.a(new k(this));
        this.f301206g = oh5.h.a(l.f301204d);
        this.f301208i = oh5.h.a(new i(this));
    }

    public static final /* synthetic */ v65.f z(m mVar) {
        SnsMethodCalculate.markStartTimeMs("access$getBoardView$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        v65.f fVar = mVar.f301212p;
        SnsMethodCalculate.markEndTimeMs("access$getBoardView$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        return fVar;
    }

    public final FrameLayout A() {
        SnsMethodCalculate.markStartTimeMs("getParentLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f301205f).getValue();
        SnsMethodCalculate.markEndTimeMs("getParentLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        return frameLayout;
    }

    public final void B(Bitmap bitmap, Rect rect) {
        SnsMethodCalculate.markStartTimeMs("setup", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        if (bitmap == null) {
            SnsMethodCalculate.markEndTimeMs("setup", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getPhotoEditor", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        oh5.g gVar = this.f301206g;
        q9 q9Var = (q9) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getPhotoEditor", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        n9 n9Var = new n9();
        n9Var.f383233b = false;
        n9Var.f383234c = false;
        n9Var.f383237f = new Rect(A().getLeft(), A().getTop(), A().getRight(), A().getBottom());
        n9Var.f383232a = p9.PHOTO;
        n9Var.f383238g = false;
        n9Var.f383242k = bitmap;
        q9Var.d(n9Var);
        SnsMethodCalculate.markStartTimeMs("getPhotoEditor", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        q9 q9Var2 = (q9) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getPhotoEditor", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        Context context = (Context) ((oh5.n) this.f301208i).getValue();
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        vj.s sVarC = q9Var2.c(context);
        kotlin.jvm.internal.o.e(sVarC, "null cannot be cast to non-null type com.tencent.mm.view.PhotoDrawingView");
        v2 v2Var = (v2) sVarC;
        v65.f baseBoardView = v2Var.getBaseBoardView();
        this.f301212p = baseBoardView;
        baseBoardView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        baseBoardView.setValidImageRect(rect);
        x65.e eVar = (x65.e) v2Var.getBaseFooterView();
        if (eVar != null) {
            eVar.setHideFooter(true);
        }
        this.f301207h = v2Var.getPresenter();
        A().addView(v2Var, new FrameLayout.LayoutParams(-1, -1));
        SnsMethodCalculate.markEndTimeMs("setup", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
    }

    @Override // ki3.r2
    public void release() {
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
        qq4.q qVar = this.f301207h;
        if (qVar != null) {
            ((qq4.n) qVar).o();
        }
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0048  */
    @Override // ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lw3.m.s(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }
}
