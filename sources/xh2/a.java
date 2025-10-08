package xh2;

import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.g;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import di5.p;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import ph5.n0;
import qb2.fe;
import rg2.j;
import ug2.i0;
import vg2.b;
import wq4.jp1;
import wq4.xg1;

/* loaded from: classes2.dex */
public final class a extends q2 {

    /* renamed from: o, reason: collision with root package name */
    public final ci2.a f423812o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, float f16, j jVar, ci2.a convertOutsideOperator, p jumProfileCallback) {
        super(true, i16, f16, jVar, jumProfileCallback);
        o.g(convertOutsideOperator, "convertOutsideOperator");
        o.g(jumProfileCallback, "jumProfileCallback");
        this.f423812o = convertOutsideOperator;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2, c75.r
    public int e() {
        return R.layout.f45350c65;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2
    public boolean p(b item, s0 holder, List list) {
        Object objY;
        xg1 xg1Var;
        o.g(item, "item");
        o.g(holder, "holder");
        boolean zP = super.p(item, holder, list);
        if (list != null && (objY = n0.Y(list, 0)) != null && (objY instanceof fe) && (xg1Var = ((fe) objY).f334369b) != null) {
            item.f381530n.set(14, xg1Var);
            Object tag = holder.itemView.getTag(R.id.f41166ew1);
            l lVar = tag instanceof l ? (l) tag : null;
            zP = true;
            if (lVar != null) {
                w(lVar, item, holder, true);
            }
        }
        return zP;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2
    public void s(b item, s0 holder, boolean z16) {
        List data;
        o.g(item, "item");
        o.g(holder, "holder");
        super.s(item, holder, z16);
        Object tag = holder.itemView.getTag(R.id.f41166ew1);
        l lVar = tag instanceof l ? (l) tag : null;
        if (lVar != null) {
            c2 adapter = lVar.f115142l.getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
                return;
            }
            Iterator it = data.iterator();
            while (it.hasNext()) {
                ((i0) it.next()).f372854f = z16;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2, c75.r
    /* renamed from: t */
    public void h(s0 holder, b item, int i16, int i17, boolean z16, List list) throws NumberFormatException {
        o.g(holder, "holder");
        o.g(item, "item");
        l lVar = new l(holder, this.f423812o);
        if (lVar.f115133c == null) {
            lVar.f115133c = item;
            jp1 liveInfo = item.getFeedObject().getLiveInfo();
            lVar.f115134d = liveInfo != null ? liveInfo.getLong(0) : 0L;
            lVar.f115135e = item.getFeedObject().getFeedObject().getId();
            String username = item.getFeedObject().getFeedObject().getUsername();
            if (username == null) {
                username = "";
            }
            lVar.f115136f = username;
            lVar.f115137g.clear();
            x0 x0Var = lVar.f115131a.f20430d;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, p1.f293216c, null, new g(lVar, null), 2, null);
            }
        }
        holder.itemView.setTag(R.id.f41166ew1, lVar);
        super.h(holder, item, i16, i17, z16, list);
        if (list == null || list.isEmpty()) {
            ViewGroup viewGroup = (ViewGroup) holder.n(R.id.k68);
            ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
            int i18 = this.f114953f;
            if (layoutParams != null) {
                layoutParams.width = i18;
            }
            ViewGroup viewGroup2 = (ViewGroup) holder.n(R.id.k68);
            ViewGroup.LayoutParams layoutParams2 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.height = (int) (this.f114954g * i18);
            }
            w(lVar, item, holder, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l r9, vg2.b r10, c75.s0 r11, boolean r12) {
        /*
            r8 = this;
            java.lang.String r0 = "shoppingWidget"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r11, r0)
            r11 = 14
            wq4.o22 r0 = r10.f381530n
            com.tencent.mm.protobuf.f r11 = r0.getCustom(r11)
            wq4.xg1 r11 = (wq4.xg1) r11
            if (r11 == 0) goto L6b
            r0 = 0
            java.util.LinkedList r11 = r11.getList(r0)
            java.lang.String r1 = "getProduct(...)"
            kotlin.jvm.internal.o.f(r11, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = ph5.d0.q(r11, r2)
            r1.<init>(r2)
            java.util.Iterator r11 = r11.iterator()
        L34:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r11.next()
            wq4.cu2 r2 = (wq4.cu2) r2
            ug2.i0 r3 = new ug2.i0
            long r4 = r2.getLong(r0)
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r10.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r6 = r6.getFeedObject()
            wq4.jp1 r6 = r6.getLiveInfo()
            if (r6 == 0) goto L5d
            r7 = 2
            int r6 = r6.getInteger(r7)
            r7 = 1
            if (r6 != r7) goto L5d
            goto L5e
        L5d:
            r7 = r0
        L5e:
            r3.<init>(r4, r2, r7)
            r1.add(r3)
            goto L34
        L65:
            r9.b(r1, r12)
            oh5.f0 r10 = oh5.f0.f319900a
            goto L6c
        L6b:
            r10 = 0
        L6c:
            if (r10 != 0) goto L76
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r9.b(r10, r12)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xh2.a.w(com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l, vg2.b, c75.s0, boolean):void");
    }
}
