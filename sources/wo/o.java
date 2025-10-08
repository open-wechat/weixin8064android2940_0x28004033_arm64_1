package wo;

import ah0.z;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.danmaku.render.NativeDanmakuView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h0;

/* loaded from: classes3.dex */
public abstract class o extends a {
    public o() {
        new SparseArray();
    }

    @Override // wo.a
    public boolean a(uo.a aVar) {
        return aVar instanceof uo.h;
    }

    @Override // wo.a
    public uo.b b(uo.a aVar) {
        uo.h hVar = (uo.h) aVar;
        int iG = g(hVar.f374547y);
        f fVar = f.f394063a;
        h0 h0Var = new h0();
        Object obj = fVar.a().get(iG);
        h0Var.f292782d = obj;
        if (obj == null) {
            h0Var.f292782d = new ArrayList();
            fVar.a().put(iG, h0Var.f292782d);
        }
        boolean zIsEmpty = ((ArrayList) h0Var.f292782d).isEmpty();
        n nVarJ = zIsEmpty ? j(iG) : (n) eo.l.a((List) h0Var.f292782d);
        m2.j("DanmakuHolderPool", "getViewHolder: itemType=" + iG + ", holder=" + nVarJ + ", cacheListSize=" + ((ArrayList) h0Var.f292782d).size() + ", isCacheEmpty=" + zIsEmpty, null);
        if (nVarJ == null) {
            m2.e("DanmakuHolderPool", "getViewHolder: remove from cache error!", null);
            z.a(np2.b.f313277b, "danmakuGetCacheError", false, null, null, false, false, new c(iG, h0Var, zIsEmpty), 60, null);
            nVarJ = j(iG);
        }
        kotlin.jvm.internal.o.d(nVarJ);
        return c(hVar, nVarJ);
    }

    @Override // wo.a
    public void d(Canvas canvas, uo.a aVar, vo.d dVar, float f16, float f17) {
        uo.h hVar = (uo.h) aVar;
        n nVar = hVar.E;
        if (nVar == null) {
            return;
        }
        boolean z16 = hVar.F;
        View view = nVar.f394078a;
        if (!z16) {
            nVar.e(View.MeasureSpec.makeMeasureSpec(nVar.b(), 1073741824), View.MeasureSpec.makeMeasureSpec(nVar.a(), 1073741824));
            view.layout(0, 0, nVar.b(), nVar.a());
            hVar.F = true;
        }
        canvas.save();
        canvas.translate(f16, f17);
        RectF rectF = nVar.f394079b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        Paint paint = nVar.f394080c;
        paint.setAlpha((int) (view.getAlpha() * 255.0f));
        int iSaveLayer = canvas.saveLayer(rectF, paint, 31);
        view.draw(canvas);
        canvas.restoreToCount(iSaveLayer);
        canvas.restore();
    }

    @Override // wo.a
    public void e(uo.a aVar, vo.d dVar, float f16, float f17, View view) {
        uo.h hVar = (uo.h) aVar;
        n nVar = hVar.E;
        if (nVar == null) {
            return;
        }
        boolean z16 = hVar.F;
        View view2 = nVar.f394078a;
        boolean z17 = false;
        if (!z16) {
            nVar.e(View.MeasureSpec.makeMeasureSpec(nVar.b(), 1073741824), View.MeasureSpec.makeMeasureSpec(nVar.a(), 1073741824));
            view2.layout(0, 0, nVar.b(), nVar.a());
            z17 = true;
            hVar.F = true;
        }
        if (!(view instanceof NativeDanmakuView)) {
            m2.s("ViewDanmakuRender", "onDrawNative: error, danmakuView=" + view, null);
            return;
        }
        if (view2.getParent() != view) {
            if (view2.getParent() instanceof ViewGroup) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            ((NativeDanmakuView) view).addView(view2, nVar.b(), nVar.a());
        }
        view2.setTranslationX(f16);
        view2.setTranslationY(f17);
        if (z17) {
            k(hVar, dVar);
        }
    }

    public abstract int g(Object obj);

    @Override // wo.a
    /* renamed from: h */
    public uo.b c(uo.h hVar, n nVar) {
        i(g(hVar.f374547y), nVar, hVar);
        nVar.e(View.MeasureSpec.makeMeasureSpec(hVar.b(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(vo.d.d().f385251k, Integer.MIN_VALUE));
        nVar.f394078a.layout(0, 0, nVar.b(), nVar.a());
        n nVar2 = hVar.E;
        if (nVar2 != null && nVar2 != nVar) {
            f(hVar);
        }
        hVar.E = nVar;
        hVar.f374543u = nVar.b();
        hVar.f374544v = nVar.a();
        m2.j("ViewDanmakuRender", "measureViewHolder: width = %d, height = %d", Integer.valueOf(nVar.b()), Integer.valueOf(nVar.a()));
        return new uo.b(nVar.b(), nVar.a());
    }

    public abstract void i(int i16, n nVar, uo.h hVar);

    public abstract n j(int i16);

    public void k(uo.h hVar, vo.d dVar) {
    }

    @Override // wo.a
    /* renamed from: l */
    public void f(uo.h hVar) {
        n nVar = hVar.E;
        if (nVar != null) {
            View view = nVar.f394078a;
            if (view != null && view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                nVar.f();
                ((ViewGroup) view.getParent()).removeView(view);
            }
            int iG = g(hVar.f374547y);
            f fVar = f.f394063a;
            ArrayList arrayList = (ArrayList) fVar.a().get(iG);
            if (arrayList == null) {
                arrayList = new ArrayList();
                fVar.a().put(iG, arrayList);
            }
            arrayList.add(nVar);
            m2.j("DanmakuHolderPool", "recycleDanamku: size=" + arrayList.size() + ", itemType=" + iG, null);
            hVar.E = null;
        }
    }
}
