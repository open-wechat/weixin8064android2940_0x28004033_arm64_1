package od2;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import qb2.fd;
import qb2.nc;
import x52.nl;

/* loaded from: classes3.dex */
public final class d2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ i2 f318069d;

    /* renamed from: e */
    public final /* synthetic */ b2 f318070e;

    /* renamed from: f */
    public final /* synthetic */ fd f318071f;

    /* renamed from: g */
    public final /* synthetic */ int f318072g;

    public d2(i2 i2Var, b2 b2Var, fd fdVar, int i16) {
        this.f318069d = i2Var;
        this.f318070e = b2Var;
        this.f318071f = fdVar;
        this.f318072g = i16;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z16;
        boolean z17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        i2 i2Var = this.f318069d;
        if (action == 0) {
            z16 = false;
            i2Var.f318262r = false;
            i2Var.f318261q = new oh5.l(Integer.valueOf((int) motionEvent.getRawX()), Integer.valueOf((int) motionEvent.getRawY()));
            com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "touch down", null);
        } else {
            if (action == 1) {
                if (i2Var.f318262r) {
                    com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "touch up, but longClickHandled", null);
                    ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return false;
                }
                i2Var.f318261q = new oh5.l(Integer.valueOf((int) motionEvent.getRawX()), Integer.valueOf((int) motionEvent.getRawY()));
                nc ncVar = nc.f334681a;
                zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                i2Var.f318263s = ah0.v.y(v0Var != null ? v0Var.W1 : 0, 8);
                nl nlVar = nl.f420402a;
                int iIntValue = ((Number) nl.f420417b6.p()).intValue();
                int i16 = this.f318072g;
                b2 b2Var = this.f318070e;
                fd fdVar = this.f318071f;
                if (iIntValue == 1) {
                    boolean zContains = ah0.v.q(b2Var.f318003f).contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    if (fdVar == null || !zContains) {
                        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
                        if (v0Var2 != null) {
                            String str = i2Var.f318256i;
                            StringBuilder sb6 = new StringBuilder("onSingleTapConfirmed: OnClick IndexOutOfBounds! liveMsg-null:");
                            sb6.append(fdVar == null);
                            sb6.append(", isContains:");
                            sb6.append(zContains);
                            sb6.append(", position:");
                            sb6.append(i16);
                            sb6.append(" commentList.size:");
                            sb6.append(i2Var.f318257m.size());
                            sb6.append(" view:");
                            sb6.append(b2Var.itemView);
                            sb6.append(", isInInputState:");
                            sb6.append(i2Var.f318263s);
                            com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
                            if (!i2Var.f318263s && !md2.k4.f304092a.A1()) {
                                v0Var2.D1 = true;
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) v0Var2.business(zd2.v0.class)).D1);
                                com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                                if (k0Var != null) {
                                    k0Var.statusChange(aj0.b.S2, bundle);
                                }
                            }
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "onSingleTapConfirmed: topComment,content:" + fdVar.j() + ",position:" + i16, null);
                        di5.q qVar = i2Var.f318258n;
                        if (qVar != null) {
                            View itemView = b2Var.itemView;
                            kotlin.jvm.internal.o.f(itemView, "itemView");
                            qVar.invoke(fdVar, itemView, b2Var);
                        }
                    }
                    z17 = zContains;
                } else {
                    if (fdVar != null) {
                        com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "onSingleTapConfirmed: topComment,content:" + fdVar.j() + ",position:" + i16, null);
                        di5.q qVar2 = i2Var.f318258n;
                        if (qVar2 != null) {
                            View itemView2 = b2Var.itemView;
                            kotlin.jvm.internal.o.f(itemView2, "itemView");
                            qVar2.invoke(fdVar, itemView2, b2Var);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s(i2Var.f318256i, "onSingleTapConfirmed: OnClick IndexOutOfBounds! position:" + i16 + " commentList.size:" + i2Var.f318257m.size() + " view:" + b2Var.itemView, null);
                    }
                    z17 = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "onTouchEvent-result = " + z17 + ", isInInputState:" + i2Var.f318263s, null);
                ie0.a.i(z17, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return z17;
            }
            if (action == 2) {
                i2Var.f318261q = new oh5.l(Integer.valueOf((int) motionEvent.getRawX()), Integer.valueOf((int) motionEvent.getRawY()));
            }
            z16 = false;
        }
        z17 = z16;
        ie0.a.i(z17, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z17;
    }
}
