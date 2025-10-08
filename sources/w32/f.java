package w32;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.m;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import d05.u;
import di5.p;
import dz0.qa;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ld2.t2;
import md2.j4;
import oe2.m1;
import oe2.o1;
import oe2.p1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.f0;
import oh5.n;
import pp2.f5;
import sf2.f1;
import v52.d5;
import wq4.jp1;
import wq4.q04;
import wq4.ug1;
import wq4.vh1;

/* loaded from: classes2.dex */
public abstract class f extends r {

    /* renamed from: e */
    public final float f388794e;

    /* renamed from: f */
    public final boolean f388795f;

    /* renamed from: g */
    public final boolean f388796g;

    /* renamed from: h */
    public final float f388797h;

    /* renamed from: i */
    public final p f388798i;

    public f(float f16, boolean z16, boolean z17, float f17, p jumProfileCallback) {
        o.g(jumProfileCallback, "jumProfileCallback");
        this.f388794e = f16;
        this.f388795f = z16;
        this.f388796g = z17;
        this.f388797h = f17;
        this.f388798i = jumProfileCallback;
    }

    @Override // c75.r
    public int e() {
        return this.f388796g ? R.layout.c61 : this.f388795f ? R.layout.c62 : R.layout.c60;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        h12.f fVar = h12.f.f257991a;
        View viewN = holder.n(R.id.e_e);
        o.f(viewN, "getView(...)");
        h12.f.n(fVar, viewN, false, false, false, 7, null);
        View viewN2 = holder.n(R.id.fuv);
        o.f(viewN2, "getView(...)");
        h12.f.n(fVar, viewN2, false, false, false, 7, null);
        View viewN3 = holder.n(R.id.a85);
        o.f(viewN3, "getView(...)");
        h12.f.n(fVar, viewN3, false, false, false, 7, null);
        View viewN4 = holder.n(R.id.pg0);
        o.f(viewN4, "getView(...)");
        h12.f.n(fVar, viewN4, false, false, false, 7, null);
    }

    public final void n(s0 s0Var, q04 q04Var, BaseFinderFeed baseFinderFeed) {
        String str;
        Class cls;
        Class cls2;
        boolean z16;
        p1 p1Var;
        vh1 vh1Var;
        String string;
        vh1 vh1Var2;
        int i16;
        ImageView imageView = (ImageView) s0Var.n(R.id.o70);
        View viewN = s0Var.n(R.id.icp);
        TextView textView = (TextView) s0Var.n(R.id.e_l);
        if (imageView == null) {
            m2.s("Finder.Loader", "bindCover return for thumbIv is null.", null);
            return;
        }
        b bVar = new b(imageView, baseFinderFeed, this, q04Var, viewN);
        if (oj.Q()) {
            s0Var.itemView.getViewTreeObserver().addOnPreDrawListener(new a(s0Var, bVar));
        } else {
            pg pgVarA = qg.a(a3.f181960a);
            System.nanoTime();
            boolean z17 = oj.y() || oj.Q() || oj.A();
            String str2 = z.f182616a;
            int i17 = pgVarA.f196354a;
            if (!z17 && i17 > (i16 = pgVarA.f196355b)) {
                i17 = i16;
            }
            bVar.invoke(Integer.valueOf((i17 - ((int) this.f388794e)) / 2));
        }
        String strY = j4.f304079a.y(q04Var, 1);
        String str3 = "";
        if (!(strY.length() > 0)) {
            String string2 = q04Var.getString(16);
            boolean z18 = x8.f182599a;
            if (string2 == null) {
                string2 = "";
            }
            String string3 = q04Var.getString(20);
            if (string3 == null) {
                string3 = "";
            }
            strY = string2.concat(string3);
        }
        if (x8.K0(strY)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string4 = q04Var.getString(19);
            if (string4 == null) {
                string4 = "";
            }
            sb6.append(string4);
            strY = sb6.toString();
        }
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        boolean z19 = liveInfo != null && liveInfo.getInteger(2) == 1;
        u uVar = u.f207372a;
        p1 p1Var2 = p1.f319052a;
        boolean z26 = this.f388795f;
        if (z19) {
            new m1((ij0.e) ((n) ((p3) ((r4) uVar.e(f5.class).c(r4.class))).H).getValue()).c(new z3(strY, f40.f119621e), imageView, z26 ? p1Var2.h(o1.f319041w) : p1Var2.h(o1.f319025d));
            str = "getService(...)";
            cls = f5.class;
            cls2 = r4.class;
            z16 = z26;
            p1Var = p1Var2;
        } else {
            m mVarC = n0.c(qa.class);
            o.f(mVarC, "getService(...)");
            str = "getService(...)";
            cls = f5.class;
            cls2 = r4.class;
            z16 = z26;
            p1Var = p1Var2;
            qa.ye((qa) mVarC, imageView, strY, 0, 4, null);
        }
        FinderObject finderObject = baseFinderFeed.getFeedObject().getFinderObject();
        jp1 liveInfo2 = baseFinderFeed.getFeedObject().getLiveInfo();
        if (!(liveInfo2 != null && liveInfo2.getInteger(2) == 1)) {
            m mVarC2 = n0.c(qa.class);
            o.f(mVarC2, str);
            qa.ye((qa) mVarC2, imageView, strY, 0, 4, null);
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        jp1 liveInfo3 = finderObject.getLiveInfo();
        if (!((liveInfo3 == null || (vh1Var2 = (vh1) liveInfo3.getCustom(43)) == null || vh1Var2.getInteger(0) != 1) ? false : true)) {
            new m1((ij0.e) ((n) ((p3) ((r4) uVar.e(cls).c(cls2))).H).getValue()).c(new z3(strY, f40.f119621e), imageView, z16 ? p1Var.h(o1.f319041w) : p1Var.h(o1.f319025d));
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        m mVarC3 = n0.c(d5.class);
        o.f(mVarC3, str);
        d5.U7((d5) mVarC3, strY, imageView, null, 4, null);
        if (textView != null) {
            jp1 liveInfo4 = finderObject.getLiveInfo();
            if (liveInfo4 != null && (vh1Var = (vh1) liveInfo4.getCustom(43)) != null && (string = vh1Var.getString(1)) != null) {
                str3 = string;
            }
            textView.setText(str3);
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public final void o(s0 holder, BaseFinderFeed item) {
        o.g(holder, "holder");
        o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ebv);
        if (x8.K0(item.getFeedObject().getDescription())) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(item.getFeedObject().getDescriptionSpan());
        }
    }

    public final void p(s0 s0Var, f1 f1Var) {
        Object obj;
        ug1 ug1Var = f1Var.f355336d;
        if (ug1Var == null) {
            obj = null;
        } else if (ug1Var.getBoolean(5)) {
            ((ViewGroup) s0Var.n(R.id.f4p)).setVisibility(8);
            obj = f0.f319900a;
        } else {
            ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.f4p);
            viewGroup.setVisibility(0);
            t2 t2Var = t2.f297801a;
            t2Var.a(viewGroup, ug1Var);
            TextView textView = (TextView) s0Var.n(R.id.f4q);
            textView.setText(ug1Var.getString(0));
            LinkedList list = ug1Var.getList(1);
            o.f(list, "getWording_color(...)");
            t2.e(t2Var, textView, list, null, null, 6, null);
            Object objN = s0Var.n(R.id.r6b);
            ImageView imageView = (ImageView) objN;
            o.d(imageView);
            t2Var.b(imageView, ug1Var);
            obj = objN;
        }
        if (obj == null) {
            ((ViewGroup) s0Var.n(R.id.f4p)).setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x045f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(c75.s0 r21, com.tencent.mm.plugin.finder.model.BaseFinderFeed r22, int r23, int r24, boolean r25, java.util.List r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w32.f.q(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, int, boolean, java.util.List):void");
    }
}
