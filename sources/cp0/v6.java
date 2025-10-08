package cp0;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class v6 extends androidx.recyclerview.widget.d1 {

    /* renamed from: e, reason: collision with root package name */
    public final u6 f205080e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f205081f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(int i16, int i17, u6 itemTouchListener, di5.l canDrag) {
        super(i16, i17);
        kotlin.jvm.internal.o.g(itemTouchListener, "itemTouchListener");
        kotlin.jvm.internal.o.g(canDrag, "canDrag");
        this.f205080e = itemTouchListener;
        this.f205081f = canDrag;
    }

    @Override // androidx.recyclerview.widget.z0
    public void h(Canvas c16, RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder, float f16, float f17, int i16, boolean z16) {
        View view;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        super.h(c16, recyclerView, viewHolder, f16, f17, i16, z16);
        viewHolder.itemView.getX();
        viewHolder.itemView.getY();
        ((hp0.l) this.f205080e).getClass();
        dp0.i iVar = viewHolder instanceof dp0.i ? (dp0.i) viewHolder : null;
        if (iVar == null || (view = iVar.itemView) == null) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(new int[2]);
        int i17 = width / 2;
        int i18 = height / 2;
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder, androidx.recyclerview.widget.h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(target, "target");
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void j(RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder, int i16, androidx.recyclerview.widget.h3 target, int i17, int i18, int i19) {
        gp0.n nVar;
        gp0.n nVar2;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(target, "target");
        super.j(recyclerView, viewHolder, i16, target, i17, i18, i19);
        hp0.l lVar = (hp0.l) this.f205080e;
        lVar.getClass();
        lVar.f263846a = i17;
        hp0.q qVar = lVar.f263848c;
        gp0.n nVar3 = (gp0.n) ph5.n0.Y(qVar.getSortAdapter().f347609d, i16);
        if (i17 > i16) {
            nVar2 = (gp0.n) ph5.n0.Y(qVar.getSortAdapter().f347609d, i17);
            nVar = nVar3;
        } else {
            nVar = (gp0.n) ph5.n0.Y(qVar.getSortAdapter().f347609d, i17);
            nVar2 = nVar3;
        }
        if (nVar != null && nVar2 != null && nVar3 != null) {
            lVar.f263847b = nVar3.f255126a;
            di5.p onSegmentSwitch = qVar.getOnSegmentSwitch();
            if (onSegmentSwitch != null) {
                onSegmentSwitch.invoke(nVar2, nVar);
            }
        }
        hp0.q.L(qVar, i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // androidx.recyclerview.widget.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(androidx.recyclerview.widget.h3 r18, int r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            cp0.u6 r3 = r0.f205080e
            r4 = 0
            r5 = 2
            r6 = r19
            if (r6 != r5) goto L6b
            if (r1 == 0) goto L1f
            di5.l r6 = r0.f205081f
            java.lang.Object r6 = r6.invoke(r1)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r7 = 1
            if (r6 != r7) goto L1f
            goto L20
        L1f:
            r7 = r4
        L20:
            if (r7 == 0) goto L6b
            hp0.l r3 = (hp0.l) r3
            if (r1 == 0) goto L2e
            r3.getClass()
            int r6 = r18.getAdapterPosition()
            goto L30
        L2e:
            int r6 = r3.f263846a
        L30:
            r3.f263846a = r6
            hp0.q r6 = r3.f263848c
            dp0.j r7 = hp0.q.K(r6)
            r7.unselectAll()
            dp0.j r7 = hp0.q.K(r6)
            int r8 = r3.f263846a
            r7.x(r8, r2)
            if (r1 == 0) goto L4d
            android.view.View r1 = r1.itemView
            if (r1 == 0) goto L4d
            r1.performHapticFeedback(r4, r5)
        L4d:
            dp0.j r1 = hp0.q.K(r6)
            java.util.ArrayList r1 = r1.f347609d
            int r2 = r3.f263846a
            java.lang.Object r1 = ph5.n0.Y(r1, r2)
            gp0.n r1 = (gp0.n) r1
            if (r1 == 0) goto Lc4
            com.tencent.maas.base.MJID r1 = r1.f255126a
            if (r1 == 0) goto Lc4
            di5.l r2 = r6.getOnItemGrabbed()
            if (r2 == 0) goto Lc4
            r2.invoke(r1)
            goto Lc4
        L6b:
            hp0.l r3 = (hp0.l) r3
            hp0.q r1 = r3.f263848c
            dp0.j r5 = hp0.q.K(r1)
            int r6 = r3.f263846a
            r5.notifyItemChanged(r6)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            dp0.j r6 = hp0.q.K(r1)
            java.util.ArrayList r6 = r6.f347609d
            int r6 = r6.size()
        L87:
            if (r4 >= r6) goto Lae
            dp0.j r7 = hp0.q.K(r1)
            java.util.ArrayList r7 = r7.f347609d
            java.lang.Object r7 = r7.get(r4)
            java.lang.String r8 = "get(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            r9 = r7
            gp0.n r9 = (gp0.n) r9
            r10 = 0
            r11 = 0
            int r4 = r4 + 1
            r13 = 0
            r14 = 0
            r15 = 27
            r16 = 0
            r12 = r4
            gp0.n r7 = gp0.n.a(r9, r10, r11, r12, r13, r14, r15, r16)
            r5.add(r7)
            goto L87
        Lae:
            dp0.j r4 = hp0.q.K(r1)
            r4.w(r5)
            com.tencent.maas.base.MJID r4 = r3.f263847b
            if (r4 == 0) goto Lc2
            di5.l r1 = r1.getOnItemReleased()
            if (r1 == 0) goto Lc2
            r1.invoke(r4)
        Lc2:
            r3.f263847b = r2
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.v6.k(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(androidx.recyclerview.widget.h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
    }
}
