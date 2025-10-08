package o72;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.plugin.finder.live.widget.d8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import ld2.u;
import oh5.f0;
import qb2.h4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f317064d;

    /* renamed from: e, reason: collision with root package name */
    public int f317065e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f317066f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f317066f = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f317066f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objN3;
        Integer num;
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        sa saVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317065e;
        c cVar = this.f317066f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h4 h4Var = ((d4) cVar.business(d4.class)).Y;
            Integer num2 = h4Var != null ? new Integer(h4Var.f334438e) : null;
            m2.j("FinderLiveScreenShotEventSubscribeController", "#executeWork battleStatus=" + num2, null);
            this.f317064d = num2;
            this.f317065e = 1;
            objN3 = c.N3(cVar, this);
            if (objN3 == aVar) {
                return aVar;
            }
            num = num2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) this.f317064d;
            ResultKt.throwOnFailure(obj);
            objN3 = obj;
        }
        Bitmap bitmap2 = (Bitmap) objN3;
        if (bitmap2 != null) {
            boolean z16 = false;
            if (num != null && num.intValue() == 2) {
                kc kcVar = cVar.f208501e;
                if (kcVar == null || (saVar = (sa) kcVar.getPlugin(sa.class)) == null) {
                    bitmapCreateBitmap = null;
                } else {
                    d8 d8Var = saVar.f108243q;
                    d8Var.a().g().setDrawingCacheEnabled(true);
                    d8Var.a().g().buildDrawingCache();
                    Bitmap drawingCache = d8Var.a().g().getDrawingCache();
                    if (drawingCache != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(drawingCache);
                        Object obj2 = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBattleInfoPlugin", "getFrameShot", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
                        bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0));
                        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBattleInfoPlugin", "getFrameShot", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
                    } else {
                        bitmapCreateBitmap = null;
                    }
                    d8Var.a().g().setDrawingCacheEnabled(false);
                }
                m2.j("FinderLiveScreenShotEventSubscribeController", "#getPkFrame b=" + bitmapCreateBitmap, null);
                bitmap = bitmapCreateBitmap;
            } else {
                bitmap = null;
            }
            cVar.getClass();
            m2.j("FinderLiveScreenShotEventSubscribeController", "#callEntranceShow", null);
            q qVar = (q) cVar.controller(q.class);
            if (qVar != null) {
                m2.j("FinderLiveScreenShotShareEntranceController", "#showEntrance bitmap.width=" + bitmap2.getWidth() + " height=" + bitmap2.getHeight(), null);
                q2 q2Var = qVar.f317106s;
                if (q2Var != null && q2Var.a()) {
                    z16 = true;
                }
                if (z16) {
                    m2.j("FinderLiveScreenShotShareEntranceController", "#showEntrance clickJob?.isActive, return.", null);
                } else {
                    qVar.f317101n = null;
                    qVar.f317102o = null;
                    q2 q2Var2 = qVar.f317105r;
                    if (q2Var2 != null) {
                        o2.a(q2Var2, null, 1, null);
                    }
                    qVar.f317105r = u.d(qVar, null, null, new p(qVar, bitmap, null, bitmap2, null), 3, null);
                }
            }
        }
        return f0.f319900a;
    }
}
