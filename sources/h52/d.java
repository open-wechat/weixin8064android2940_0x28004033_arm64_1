package h52;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.plugin.scanner.y;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.vfs.w6;
import dl.bt;
import gl.s9;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import rg0.j1;
import tw4.e1;
import tw4.t4;
import tw4.u7;
import wk5.n0;

/* loaded from: classes3.dex */
public final class d implements t4 {

    /* renamed from: d */
    public final /* synthetic */ i f259119d;

    public d(i iVar) {
        this.f259119d = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        i iVar = this.f259119d;
        if (itemId == 2) {
            MMActivity mMActivity = iVar.f259125a;
            BaseMvvmActivity baseMvvmActivityA = lb3.a.a(mMActivity);
            String str = iVar.f259126b;
            if (n0.K(str) || baseMvvmActivityA == null) {
                return;
            }
            if (!j1.u().l()) {
                u7.k(baseMvvmActivityA, null);
                return;
            }
            bv4.m mVarC = bv4.n0.c(j70.o.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            g7.a(str, mMActivity);
            return;
        }
        if (itemId != 4) {
            if (itemId != 12) {
                return;
            }
            x xVar = iVar.f259128d;
            MMGestureGallery mMGestureGallery = iVar.f259127c;
            View selectedView = mMGestureGallery.getSelectedView();
            if (xVar.f259172p == null) {
                bv4.m mVarC2 = bv4.n0.c(xm3.j.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                xVar.f259172p = ((bo3.p) ((xm3.j) mVarC2)).aa(xVar.f259157a, 1);
            }
            ym3.c cVar = xVar.f259172p;
            if (cVar == null) {
                kotlin.jvm.internal.o.o("imageOCRHelper");
                throw null;
            }
            ((qn3.l) cVar).f338239e = mMGestureGallery;
            xm3.o oVar = new xm3.o();
            oVar.f425346g = 12;
            oVar.f425340a = System.currentTimeMillis();
            oVar.f425341b = 3;
            oVar.f425351l = false;
            oVar.f425352m = true;
            oVar.f425353n = 204;
            oVar.f425344e = iVar.f259126b;
            ImageView imageView = xVar.f259166j;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("scanLine");
                throw null;
            }
            imageView.setVisibility(0);
            ImageView imageView2 = xVar.f259167k;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("scanTransLayer");
                throw null;
            }
            imageView2.setVisibility(0);
            ImageView imageView3 = xVar.f259168l;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("cancelTranslationBtn");
                throw null;
            }
            imageView3.setVisibility(0);
            ValueAnimator valueAnimator = xVar.f259169m;
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.start();
            ym3.c cVar2 = xVar.f259172p;
            if (cVar2 == null) {
                kotlin.jvm.internal.o.o("imageOCRHelper");
                throw null;
            }
            ((qn3.l) cVar2).a(selectedView);
            xm3.l lVar = new xm3.l();
            lVar.f425338b = true;
            ym3.c cVar3 = xVar.f259172p;
            if (cVar3 != null) {
                xVar.f259173q = ((qn3.l) cVar3).i(oVar, lVar, xVar.f259174r);
                return;
            } else {
                kotlin.jvm.internal.o.o("imageOCRHelper");
                throw null;
            }
        }
        if (i9.ContextTranslate.k(iVar.f259125a, null)) {
            x xVar2 = iVar.f259128d;
            FinderCommentImageGalleryView finderCommentImageGalleryView = (FinderCommentImageGalleryView) ((l) xVar2.f259158b).f259136a.f259139b.invoke();
            String localImagePath = finderCommentImageGalleryView != null ? finderCommentImageGalleryView.getLocalImagePath() : null;
            int i17 = xVar2.f259165i;
            if (i17 == 0 || i17 == 2) {
                if (localImagePath == null || n0.K(localImagePath)) {
                    return;
                }
                xVar2.f259164h = localImagePath;
                int i18 = xVar2.f259161e ? 6 : 5;
                bv4.m mVarC3 = bv4.n0.c(y.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                s9 s9VarIa = ((p0) ((y) mVarC3)).Ia(localImagePath);
                MMActivity mMActivity2 = xVar2.f259157a;
                if (s9VarIa != null && w6.k(s9VarIa.field_resultFile)) {
                    Intent intent = new Intent();
                    intent.putExtra("original_file_path", localImagePath);
                    intent.putExtra("translate_source", i18);
                    intent.setClassName(mMActivity2, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                    MMActivity mMActivity3 = xVar2.f259157a;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(mMActivity3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/menu/FinderCommentImageTransAndOcrLogic", "doTransPhoto", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mMActivity3.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(mMActivity3, "com/tencent/mm/plugin/finder/feed/ui/commentimage/menu/FinderCommentImageTransAndOcrLogic", "doTransPhoto", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                xVar2.f259163g = (int) (w1.s().hashCode() + System.currentTimeMillis());
                int iO = j1.d().o();
                if (iO == 6 || iO == 4) {
                    xVar2.f259165i = 1;
                    ImageView imageView4 = xVar2.f259166j;
                    if (imageView4 == null) {
                        kotlin.jvm.internal.o.o("scanLine");
                        throw null;
                    }
                    imageView4.setVisibility(0);
                    ImageView imageView5 = xVar2.f259167k;
                    if (imageView5 == null) {
                        kotlin.jvm.internal.o.o("scanTransLayer");
                        throw null;
                    }
                    imageView5.setVisibility(0);
                    ImageView imageView6 = xVar2.f259168l;
                    if (imageView6 == null) {
                        kotlin.jvm.internal.o.o("cancelTranslationBtn");
                        throw null;
                    }
                    imageView6.setVisibility(0);
                    ValueAnimator valueAnimator2 = xVar2.f259169m;
                    valueAnimator2.setRepeatMode(1);
                    valueAnimator2.setRepeatCount(-1);
                    valueAnimator2.start();
                } else {
                    e1.r(mMActivity2, mMActivity2.getString(R.string.wu), "");
                    xVar2.c();
                }
                m2.j("FinderCommentImageTransAndOcrLogic", "try to translate img " + localImagePath + ", sessionId " + xVar2.f259163g, null);
                ScanTranslationEvent scanTranslationEvent = new ScanTranslationEvent();
                bt btVar = scanTranslationEvent.f52084g;
                btVar.f212438a = i18;
                btVar.f212440c = localImagePath;
                btVar.f212439b = xVar2.f259163g;
                scanTranslationEvent.e();
            }
        }
    }
}
