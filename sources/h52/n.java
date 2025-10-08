package h52;

import android.animation.ValueAnimator;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import h52.x;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import oh5.n;
import rg0.j1;
import v80.u2;
import w80.p2;
import wk5.n0;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a */
    public final FinderCommentImageFlowUI f259138a;

    /* renamed from: b */
    public final di5.a f259139b;

    /* renamed from: c */
    public final ConcurrentHashMap f259140c;

    /* renamed from: d */
    public final ConcurrentHashMap f259141d;

    /* renamed from: e */
    public final HashSet f259142e;

    /* renamed from: f */
    public boolean f259143f;

    /* renamed from: g */
    public final j f259144g;

    /* renamed from: h */
    public final l f259145h;

    /* renamed from: i */
    public final k f259146i;

    /* renamed from: j */
    public final oh5.g f259147j;

    public n(FinderCommentImageFlowUI activity, di5.a gallery) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(gallery, "gallery");
        this.f259138a = activity;
        this.f259139b = gallery;
        this.f259140c = new ConcurrentHashMap();
        this.f259141d = new ConcurrentHashMap();
        this.f259142e = new HashSet();
        this.f259144g = new j(this);
        this.f259145h = new l(this);
        this.f259146i = new k(this);
        this.f259147j = oh5.h.a(new m(this));
        activity.getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.finder.feed.ui.commentimage.menu.FinderCommentImageMenuData$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                o.g(owner, "owner");
                x xVar = (x) ((n) this.f104109d.f259147j).getValue();
                ValueAnimator valueAnimator = xVar.f259169m;
                valueAnimator.setRepeatMode(1);
                valueAnimator.setRepeatCount(0);
                valueAnimator.end();
                xVar.f259169m.removeAllUpdateListeners();
                xVar.f259170n.dead();
                xVar.b();
                j1.n().d(xVar.f259171o);
            }
        });
    }

    public final boolean a(String str) {
        boolean z16;
        Point point;
        if (!(str == null || n0.K(str))) {
            ConcurrentHashMap concurrentHashMap = this.f259141d;
            if (!concurrentHashMap.containsKey(str) && j1.n().f345592b.o() != 0 && com.tencent.mm.plugin.scanner.j1.e()) {
                if (str != null) {
                    try {
                        z16 = str.length() == 0;
                    } catch (Exception e16) {
                        m2.n("FinderCommentImageMenuData", e16, "", new Object[0]);
                    }
                }
                if (!z16 && w6.k(str)) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    com.tencent.mm.graphics.e.d(str, options);
                    point = new Point(options.outWidth, options.outHeight);
                } else {
                    point = null;
                }
                if (point != null) {
                    bv4.m mVarC = bv4.n0.c(p2.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    if (((u2) ((p2) mVarC)).aa(point.x, point.y)) {
                        m2.j("FinderCommentImageMenuData", "doWordDetectImage image overRatioLimit: " + point + " , imagePath:" + str, null);
                        Boolean bool = Boolean.TRUE;
                        concurrentHashMap.put(str, bool);
                        this.f259140c.put(str, bool);
                        this.f259142e.add(str);
                        return true;
                    }
                }
                ((x) ((oh5.n) this.f259147j).getValue()).d(str);
                m2.j("FinderCommentImageMenuData", "photoTransLogic.scan :".concat(str), null);
                return true;
            }
        }
        return false;
    }
}
