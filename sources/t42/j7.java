package t42;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.kc;
import pp2.ia;
import xm2.o9;

/* loaded from: classes2.dex */
public final class j7 extends a7 implements pp2.f6 {
    public static final c7 G = new c7(null);
    public static final Map H = ph5.c1.j(new oh5.l(1, Integer.valueOf(R.id.ef9)), new oh5.l(2, Integer.valueOf(R.id.ef_)), new oh5.l(3, Integer.valueOf(R.id.efc)), new oh5.l(4, Integer.valueOf(R.id.egi)), new oh5.l(5, Integer.valueOf(R.id.ef6)), new oh5.l(17, Integer.valueOf(R.id.ef7)), new oh5.l(6, Integer.valueOf(R.id.ef3)), new oh5.l(30, Integer.valueOf(R.id.sxh)), new oh5.l(7, Integer.valueOf(R.id.ef1)), new oh5.l(9, Integer.valueOf(R.id.eds)), new oh5.l(10, Integer.valueOf(R.id.eg6)), new oh5.l(11, Integer.valueOf(R.id.aum)), new oh5.l(12, Integer.valueOf(R.id.ef2)), new oh5.l(14, Integer.valueOf(R.id.eep)), new oh5.l(15, Integer.valueOf(R.id.efa)), new oh5.l(20, Integer.valueOf(R.id.qvt)), new oh5.l(21, Integer.valueOf(R.id.maa)), new oh5.l(23, Integer.valueOf(R.id.iho)), new oh5.l(29, Integer.valueOf(R.id.su6)), new oh5.l(24, Integer.valueOf(R.id.sx1)), new oh5.l(19, Integer.valueOf(R.id.sx6)), new oh5.l(27, Integer.valueOf(R.id.syb)));
    public static final Map I = ph5.c1.j(new oh5.l(0, Integer.valueOf(R.layout.b2_)), new oh5.l(1, Integer.valueOf(R.layout.b2_)), new oh5.l(2, Integer.valueOf(R.layout.ah0)), new oh5.l(3, Integer.valueOf(R.layout.ae1)), new oh5.l(4, Integer.valueOf(R.layout.aim)), new oh5.l(7, Integer.valueOf(R.layout.aht)), new oh5.l(5, Integer.valueOf(R.layout.aht)), new oh5.l(6, Integer.valueOf(R.layout.aht)), new oh5.l(12, Integer.valueOf(R.layout.ahq)), new oh5.l(11, Integer.valueOf(R.layout.ahr)), new oh5.l(13, Integer.valueOf(R.layout.ahq)), new oh5.l(15, Integer.valueOf(R.layout.ahs)), new oh5.l(14, Integer.valueOf(R.layout.ahx)), new oh5.l(37, Integer.valueOf(R.layout.e3a)), new oh5.l(16, Integer.valueOf(R.layout.ai1)), new oh5.l(18, Integer.valueOf(R.layout.ahf)), new oh5.l(19, Integer.valueOf(R.layout.ahu)), new oh5.l(20, Integer.valueOf(R.layout.ahn)), new oh5.l(21, Integer.valueOf(R.layout.ahp)), new oh5.l(24, Integer.valueOf(R.layout.dgx)), new oh5.l(29, Integer.valueOf(R.layout.dii)), new oh5.l(30, Integer.valueOf(R.layout.dg5)), new oh5.l(31, Integer.valueOf(R.layout.e3_)), new oh5.l(32, Integer.valueOf(R.layout.cfp)), new oh5.l(33, Integer.valueOf(R.layout.e2z)), new oh5.l(34, Integer.valueOf(R.layout.e2y)), new oh5.l(35, Integer.valueOf(R.layout.e38)), new oh5.l(36, Integer.valueOf(R.layout.e38)), new oh5.l(28, Integer.valueOf(R.layout.e33)), new oh5.l(42, Integer.valueOf(R.layout.e39)));

    /* renamed from: J */
    public static final Map f361024J = ph5.c1.j(new oh5.l(0, Integer.valueOf(R.id.r2n)), new oh5.l(1, Integer.valueOf(R.id.r2n)), new oh5.l(2, Integer.valueOf(R.id.ef5)), new oh5.l(3, Integer.valueOf(R.id.e9w)), new oh5.l(4, Integer.valueOf(R.id.nq4)), new oh5.l(7, Integer.valueOf(R.id.efb)), new oh5.l(5, Integer.valueOf(R.id.efb)), new oh5.l(6, Integer.valueOf(R.id.efb)), new oh5.l(12, Integer.valueOf(R.id.eey)), new oh5.l(11, Integer.valueOf(R.id.ead)), new oh5.l(13, Integer.valueOf(R.id.eey)), new oh5.l(15, Integer.valueOf(R.id.ef0)), new oh5.l(14, Integer.valueOf(R.id.efi)), new oh5.l(16, Integer.valueOf(R.id.efk)), new oh5.l(18, Integer.valueOf(R.id.ege)), new oh5.l(19, Integer.valueOf(R.id.efg)), new oh5.l(20, Integer.valueOf(R.id.sxc)), new oh5.l(24, Integer.valueOf(R.id.ltg)), new oh5.l(29, Integer.valueOf(R.id.qjf)), new oh5.l(30, Integer.valueOf(R.id.qmc)), new oh5.l(31, Integer.valueOf(R.id.sxl)), new oh5.l(32, Integer.valueOf(R.id.nrw)), new oh5.l(33, Integer.valueOf(R.id.swa)), new oh5.l(34, Integer.valueOf(R.id.sw9)), new oh5.l(35, Integer.valueOf(R.id.sx2)), new oh5.l(36, Integer.valueOf(R.id.sx2)), new oh5.l(28, Integer.valueOf(R.id.spw)), new oh5.l(42, Integer.valueOf(R.id.sxk)));
    public long A;
    public c75.s0 B;
    public final List C;
    public boolean D;
    public final oq4.j E;
    public final List F;

    /* renamed from: y */
    public final long f361025y;

    /* renamed from: z */
    public boolean f361026z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f361025y = kc.c();
        this.C = ph5.c0.i(52, 1, 58);
        this.E = new i7(this);
        this.F = ph5.c0.i(11, 13, 35, 36);
    }

    @Override // t42.a7
    public boolean F3() {
        return (this.f361026z || ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) ? false : true;
    }

    @Override // t42.a7
    public y42.z0 K3(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        if (finderJumpInfo.getBusiness_type() == 2) {
            return (finderJumpInfo.getExt_type() == 3 || finderJumpInfo.getRed_packet_type() == 1) ? new y42.w0() : new y42.c();
        }
        return null;
    }

    @Override // t42.a7
    public Map L3() {
        return H;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00bc  */
    @Override // t42.a7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y42.u2 M3(y42.l0 r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "infoEx"
            kotlin.jvm.internal.o.g(r6, r0)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = r6.f429607a
            int r1 = r0.getBusiness_type()
            r2 = 1
            if (r1 == r2) goto Lc2
            r3 = 2
            r4 = 3
            if (r1 == r3) goto L91
            if (r1 == r4) goto L8b
            r0 = 57
            if (r1 == r0) goto L85
            r0 = 58
            if (r1 == r0) goto L85
            switch(r1) {
                case 13: goto L7f;
                case 21: goto L79;
                case 25: goto L73;
                case 29: goto L6d;
                case 35: goto L67;
                case 39: goto L56;
                case 49: goto L4f;
                case 76: goto L48;
                case 87: goto L41;
                case 107: goto L2d;
                case 110: goto L26;
                default: goto L1f;
            }
        L1f:
            y42.o r6 = new y42.o
            r6.<init>()
            goto Lc7
        L26:
            y42.p0 r6 = new y42.p0
            r6.<init>()
            goto Lc7
        L2d:
            int r6 = r6.f429628r
            r0 = 29
            if (r6 != r0) goto L3a
            y42.s0 r6 = new y42.s0
            r6.<init>()
            goto Lc7
        L3a:
            y42.x0 r6 = new y42.x0
            r6.<init>()
            goto Lc7
        L41:
            z42.a r6 = new z42.a
            r6.<init>()
            goto Lc7
        L48:
            z42.b r6 = new z42.b
            r6.<init>()
            goto Lc7
        L4f:
            com.tencent.mm.plugin.finder.feed.r2 r6 = new com.tencent.mm.plugin.finder.feed.r2
            r6.<init>()
            goto Lc7
        L56:
            r6 = 20
            if (r7 != r6) goto L61
            z42.c r6 = new z42.c
            r6.<init>()
            goto Lc7
        L61:
            z42.d r6 = new z42.d
            r6.<init>()
            goto Lc7
        L67:
            com.tencent.mm.plugin.finder.feed.mr r6 = new com.tencent.mm.plugin.finder.feed.mr
            r6.<init>()
            goto Lc7
        L6d:
            y42.y2 r6 = new y42.y2
            r6.<init>()
            goto Lc7
        L73:
            y42.u0 r6 = new y42.u0
            r6.<init>()
            goto Lc7
        L79:
            y42.v2 r6 = new y42.v2
            r6.<init>()
            goto Lc7
        L7f:
            y42.v0 r6 = new y42.v0
            r6.<init>()
            goto Lc7
        L85:
            z42.e r6 = new z42.e
            r6.<init>()
            goto Lc7
        L8b:
            y42.x0 r6 = new y42.x0
            r6.<init>()
            goto Lc7
        L91:
            int r0 = r0.getExt_type()
            if (r0 == r2) goto Lbc
            if (r0 == r4) goto La2
            r6 = 4
            if (r0 == r6) goto Lbc
            y42.r r6 = new y42.r
            r6.<init>()
            goto Lc7
        La2:
            int r6 = r6.f429629s
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.util.List r0 = r5.F
            boolean r6 = r0.contains(r6)
            if (r6 == 0) goto Lb6
            y42.r r6 = new y42.r
            r6.<init>()
            goto Lc7
        Lb6:
            y42.b r6 = new y42.b
            r6.<init>()
            goto Lc7
        Lbc:
            y42.e r6 = new y42.e
            r6.<init>()
            goto Lc7
        Lc2:
            y42.f r6 = new y42.f
            r6.<init>()
        Lc7:
            r6.f429588c = r7
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.j7.M3(y42.l0, int):y42.u2");
    }

    @Override // t42.a7
    public void O3(BaseFinderFeed feed, c75.s0 holder, View view, y42.l0 infoEx, String source, b52.h observer) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(observer, "observer");
        super.O3(feed, holder, view, infoEx, source, observer);
        Object tag = holder.itemView.getTag(R.id.eid);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean z16 = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (kotlin.jvm.internal.o.b(this.B, holder)) {
            z7 z7Var = infoEx.f429606J;
            if (z7Var != null && z7Var.f361404a) {
                z16 = true;
            }
            if (z16 || zBooleanValue || infoEx.A) {
                return;
            }
            S3(holder, "onAfterBindView");
        }
    }

    @Override // t42.a7
    public Map U3() {
        return ph5.c1.j(new oh5.l(2, new d7(2)), new oh5.l(1, new d7(1)), new oh5.l(3, new d7(3)), new oh5.l(4, new d7(4)), new oh5.l(5, new d7(5)), new oh5.l(17, new d7(17)), new oh5.l(6, new d7(6)), new oh5.l(30, new d7(30)), new oh5.l(7, new b7()), new oh5.l(9, new d7(9)), new oh5.l(10, new d7(10)), new oh5.l(11, new d7(11)), new oh5.l(12, new d7(12)), new oh5.l(14, new d7(14)), new oh5.l(15, new d7(15)), new oh5.l(20, new d7(20)), new oh5.l(21, new d7(21)), new oh5.l(23, new d7(23)), new oh5.l(29, new d7(29)), new oh5.l(24, new d7(24)), new oh5.l(19, new d7(19)), new oh5.l(27, new d7(27)));
    }

    public final void a4(int i16, boolean z16) {
        c75.s0 s0Var;
        if ((z16 || !this.C.contains(Integer.valueOf(i16))) && (s0Var = this.B) != null) {
            G3(s0Var, new e7(s0Var, i16));
        }
    }

    public final void b4() {
        jz jzVar;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        boolean z16 = false;
        if (jzVar != null && jzVar.d4()) {
            z16 = true;
        }
        if (z16) {
            a4(58, true);
        } else if (getContext() instanceof FinderHomeUI) {
            a4(5, true);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        b4();
    }

    @Override // t42.a7, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        boolean z16 = (getContext().isFinishing() || this.D) ? false : true;
        this.D = false;
        if (z16) {
            a4(52, true);
        }
        c75.s0 s0Var = this.B;
        if (s0Var != null) {
            Object obj = s0Var.f20435i;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed != null && j42.i0.y(baseFinderFeed.getFeedObject().getFeedObject(), false)) {
                G3(s0Var, new h7(s0Var, baseFinderFeed));
            }
        }
        super.onPause();
        this.A = 0L;
        c75.s0 s0Var2 = this.B;
        if (s0Var2 != null) {
            X3(s0Var2);
        }
        this.B = null;
        oq4.j jVar = this.E;
        if (jVar == null) {
            List list = oq4.l.f321457a;
        } else {
            ((CopyOnWriteArrayList) oq4.l.f321458b).remove(jVar);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        oq4.j jVar = this.E;
        if (jVar == null) {
            List list = oq4.l.f321457a;
        } else {
            ((CopyOnWriteArrayList) oq4.l.f321458b).add(jVar);
        }
        c75.s0 s0Var = this.B;
        if (s0Var != null) {
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
            o9 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
            FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
            G3(s0Var, new f7(finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getCurrentPlaySecond() : 0, s0Var));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        super.onStartActivityForResult(intent, i16, bundle);
        this.D = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f361025y = kc.c();
        this.C = ph5.c0.i(52, 1, 58);
        this.E = new i7(this);
        this.F = ph5.c0.i(11, 13, 35, 36);
    }
}
