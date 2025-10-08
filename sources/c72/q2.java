package c72;

import android.graphics.Point;
import android.util.Size;
import android.view.View;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.plugin.finder.live.view.kc;
import java.util.LinkedList;
import wq4.qe0;
import wq4.se0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class q2 {

    /* renamed from: a */
    public final x f20141a;

    /* renamed from: b */
    public final String f20142b;

    /* renamed from: c */
    public final oh5.g f20143c;

    /* renamed from: d */
    public n2 f20144d;

    public q2(x controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f20141a = controller;
        this.f20142b = controller.f20174m + "_Touch";
        this.f20143c = oh5.h.a(new p2(this));
    }

    public static final r2 c(q2 q2Var, float f16, float f17, int i16, int i17, float f18) {
        float width = f16 * q2Var.f20141a.f20182u.f20154b.getWidth();
        float height = f17 * r1.f20182u.f20154b.getHeight();
        float f19 = i16 * f18;
        float f26 = i17 * f18;
        Point point = q2Var.f20141a.f20182u.f20153a;
        float f27 = point.x + width;
        float f28 = 2;
        return new r2(new Point((int) (f27 - (f19 / f28)), (int) ((point.y + height) - (f26 / f28))), new Size((int) f19, (int) f26));
    }

    public final void a() {
        s9 s9Var;
        LivePreviewView livePreviewView;
        StringBuilder sb6 = new StringBuilder("addTouchListener ");
        oh5.g gVar = this.f20143c;
        sb6.append((o2) ((oh5.n) gVar).getValue());
        com.tencent.mm.sdk.platformtools.m2.j(this.f20142b, sb6.toString(), null);
        kc kcVar = this.f20141a.f208501e;
        if (kcVar == null || (s9Var = (s9) kcVar.getPlugin(s9.class)) == null || (livePreviewView = s9Var.f108232r) == null) {
            return;
        }
        livePreviewView.b((o2) ((oh5.n) gVar).getValue(), true);
    }

    public final LinkedList b(View view) {
        LinkedList linkedList = new LinkedList();
        x xVar = this.f20141a;
        qe0 qe0Var = xVar.f20178q;
        if (qe0Var != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            String str = "calculateStickerLocationInfo new anchorLocationInfo:" + new r2(new Point(iArr[0], iArr[1]), new Size(view.getWidth(), view.getHeight())) + ", cache anchorLocationInfo:" + xVar.f20182u;
            String str2 = this.f20142b;
            com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
            LinkedList<ve0> textItemRestoreDataList = qe0Var.f408220d;
            kotlin.jvm.internal.o.f(textItemRestoreDataList, "textItemRestoreDataList");
            for (ve0 ve0Var : textItemRestoreDataList) {
                r2 r2VarC = c(this, ve0Var.f412432d, ve0Var.f412433e, ve0Var.f412440o, ve0Var.f412441p, ve0Var.f412437i);
                linkedList.add(new m2(1, r2VarC));
                com.tencent.mm.sdk.platformtools.m2.j(str2, "calculateStickerLocationInfo textLocation:" + r2VarC, null);
            }
            LinkedList<se0> picItemRestoreDataList = qe0Var.f408221e;
            kotlin.jvm.internal.o.f(picItemRestoreDataList, "picItemRestoreDataList");
            for (se0 se0Var : picItemRestoreDataList) {
                r2 r2VarC2 = c(this, se0Var.f409825d, se0Var.f409826e, se0Var.f409831m, se0Var.f409832n, se0Var.f409827f);
                linkedList.add(new m2(2, r2VarC2));
                com.tencent.mm.sdk.platformtools.m2.j(str2, "calculateStickerLocationInfo picLocation:" + r2VarC2, null);
            }
        }
        return linkedList;
    }

    public final void d() {
        s9 s9Var;
        LivePreviewView livePreviewView;
        StringBuilder sb6 = new StringBuilder("removeTouchListener ");
        oh5.g gVar = this.f20143c;
        sb6.append((o2) ((oh5.n) gVar).getValue());
        com.tencent.mm.sdk.platformtools.m2.j(this.f20142b, sb6.toString(), null);
        kc kcVar = this.f20141a.f208501e;
        if (kcVar == null || (s9Var = (s9) kcVar.getPlugin(s9.class)) == null || (livePreviewView = s9Var.f108232r) == null) {
            return;
        }
        livePreviewView.e((o2) ((oh5.n) gVar).getValue());
    }

    public final boolean e(float f16, float f17, m2 m2Var) {
        if (f16 >= m2Var.f20110b.f20153a.x && f16 <= r1 + r0.f20154b.getWidth()) {
            if (f17 >= m2Var.f20110b.f20153a.y && f17 <= r6 + r4.f20154b.getHeight()) {
                return true;
            }
        }
        return false;
    }
}
