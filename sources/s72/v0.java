package s72;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.convert.danmaku.FinderLiveFeedDanmakuNativeView;
import com.tencent.mm.plugin.finder.live.convert.danmaku.FinderLiveFeedDanmakuTextureView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.pa;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import pp2.k9;
import wq4.al2;
import wq4.an0;
import wq4.jp1;
import wq4.jp3;
import wq4.w36;
import x52.nl;

/* loaded from: classes3.dex */
public final class v0 extends u42.c implements u42.h, t72.l {

    /* renamed from: e, reason: collision with root package name */
    public final String f353392e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f353393f;

    /* renamed from: g, reason: collision with root package name */
    public t72.k f353394g;

    /* renamed from: h, reason: collision with root package name */
    public View f353395h;

    /* renamed from: i, reason: collision with root package name */
    public r62.i f353396i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f353397m;

    /* renamed from: n, reason: collision with root package name */
    public int f353398n;

    /* renamed from: o, reason: collision with root package name */
    public final int f353399o;

    /* renamed from: p, reason: collision with root package name */
    public Integer f353400p;

    /* renamed from: q, reason: collision with root package name */
    public final List f353401q;

    /* renamed from: r, reason: collision with root package name */
    public final ConcurrentLinkedQueue f353402r;

    /* renamed from: s, reason: collision with root package name */
    public kotlinx.coroutines.q2 f353403s;

    /* renamed from: t, reason: collision with root package name */
    public long f353404t;

    /* renamed from: u, reason: collision with root package name */
    public final double f353405u;

    /* renamed from: v, reason: collision with root package name */
    public final double f353406v;

    /* renamed from: w, reason: collision with root package name */
    public final double f353407w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353392e = "LiveConvertDanmakuController";
        this.f353399o = 3;
        this.f353401q = Collections.synchronizedList(new LinkedList());
        this.f353402r = new ConcurrentLinkedQueue();
        this.f353405u = 2.57309942E-4d;
        this.f353406v = 0.00140350877d;
        this.f353407w = 0.286549708d;
    }

    @Override // u42.c
    public void D3() {
        jp3 jp3Var;
        FinderItem feedObject;
        t72.k finderLiveFeedDanmakuTextureView;
        w36 w36Var;
        FinderItem feedObject2;
        FinderObject finderObject;
        an0 an0VarD;
        LinkedList list;
        Object next;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        FinderObject finderObject2 = null;
        if (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || (finderObject = feedObject2.getFinderObject()) == null || (an0VarD = FinderItem.Companion.d(finderObject)) == null || (list = an0VarD.getList(12)) == null) {
            jp3Var = null;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((jp3) next).getInteger(0) == 22) {
                        break;
                    }
                }
            }
            jp3Var = (jp3) next;
        }
        this.f353400p = (jp3Var == null || (w36Var = (w36) jp3Var.getCustom(13)) == null) ? null : Integer.valueOf(w36Var.getInteger(2));
        boolean zBooleanValue = ((Boolean) ((q32.a) ((oh5.n) nl.f420593x6).getValue()).p()).booleanValue();
        boolean z16 = jp3Var != null || zBooleanValue;
        Object objP = ((o32.g) ((oh5.n) nl.L6).getValue()).p();
        if (!(((Number) objP).intValue() > 0)) {
            objP = null;
        }
        Integer num = (Integer) objP;
        if (num != null) {
            this.f353400p = Integer.valueOf(num.intValue() * 1000);
        }
        StringBuilder sb6 = new StringBuilder("svr = ");
        sb6.append(jp3Var != null);
        sb6.append(", local = ");
        sb6.append(zBooleanValue);
        sb6.append(", rowCount=");
        int i16 = this.f353399o;
        sb6.append(i16);
        sb6.append(", danmakuDuration=");
        sb6.append(this.f353400p);
        String string = sb6.toString();
        String str = this.f353392e;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        this.f353397m = z16;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[isExptOn] = " + this.f353397m, null);
        if (this.f353397m && this.f353394g == null) {
            c75.s0 s0Var = gVar.f369890i;
            if (s0Var != null) {
                this.f353393f = (FrameLayout) s0Var.n(R.id.td_);
                this.f353395h = new View(s0Var.f20431e);
                FrameLayout frameLayout = this.f353393f;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                int i17 = t72.j.f362016a;
                View itemView = s0Var.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                if (t72.j.f362016a == 1) {
                    Context context = itemView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    finderLiveFeedDanmakuTextureView = new FinderLiveFeedDanmakuNativeView(context);
                } else {
                    Context context2 = itemView.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    finderLiveFeedDanmakuTextureView = new FinderLiveFeedDanmakuTextureView(context2);
                }
                this.f353394g = finderLiveFeedDanmakuTextureView;
                FrameLayout frameLayout2 = this.f353393f;
                if (frameLayout2 != null) {
                    frameLayout2.addView(this.f353395h, new FrameLayout.LayoutParams(-1, 1));
                }
                FrameLayout frameLayout3 = this.f353393f;
                if (frameLayout3 != null) {
                    frameLayout3.addView(finderLiveFeedDanmakuTextureView.getView(), new FrameLayout.LayoutParams(-1, -1));
                }
                BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
                sf2.f1 f1Var = baseFinderFeed2 instanceof sf2.f1 ? (sf2.f1) baseFinderFeed2 : null;
                if (f1Var != null) {
                    finderLiveFeedDanmakuTextureView.d(f1Var);
                }
                t72.p bulletManager = finderLiveFeedDanmakuTextureView.getBulletManager();
                n0 n0Var = new n0(this);
                bulletManager.getClass();
                t72.r rVar = bulletManager.f362026g;
                if (rVar != null) {
                    rVar.f362028b = n0Var;
                }
                finderLiveFeedDanmakuTextureView.getBulletManager().f362024e = new q0(this, s0Var);
                finderLiveFeedDanmakuTextureView.onAttach();
                t72.p bulletManager2 = finderLiveFeedDanmakuTextureView.getBulletManager();
                bulletManager2.getClass();
                vo.i iVarD = vo.d.d();
                iVarD.f385243c = i16;
                iVarD.b(true);
                float f16 = bulletManager2.f362025f;
                a20 a20Var = a20.f118939a;
                iVarD.f385241a = (int) ((((Number) ((o32.g) ((oh5.n) a20.f119185q6).getValue()).p()).intValue() * ((Number) ((o32.g) ((oh5.n) a20.f119215s6).getValue()).p()).floatValue()) / f16);
                com.tencent.mm.sdk.platformtools.m2.j("LiveBulletManager", "setDanmakuRow: rowCount=" + iVarD.f385243c + ", isVertical=true, duration=" + iVarD.f385241a + ", playSpeedRatio=" + bulletManager2.f362025f, null);
                bulletManager2.a().g();
            }
            BaseFinderFeed baseFinderFeed3 = gVar.f369889h;
            if (baseFinderFeed3 != null && (feedObject = baseFinderFeed3.getFeedObject()) != null) {
                finderObject2 = feedObject.getFinderObject();
            }
            r62.i iVar = new r62.i();
            iVar.g(new r0(finderObject2, this));
            this.f353396i = iVar;
        }
    }

    @Override // u42.c
    public void I3() {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        Context context;
        k9 k9VarWc;
        t72.k kVar = this.f353394g;
        if (kVar != null) {
            kVar.onDetach();
        }
        this.f353394g = null;
        FrameLayout frameLayout = this.f353393f;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        kotlinx.coroutines.q2 q2Var = this.f353403s;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f353403s = null;
        if (this.f353397m) {
            u42.g gVar = this.f369882d;
            c75.s0 s0Var = gVar.f369890i;
            al2 al2VarJ3 = (s0Var == null || (context = s0Var.f20431e) == null || (k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context)) == null) ? null : ((jz) k9VarWc).J3();
            c75.s0 s0Var2 = gVar.f369890i;
            com.tencent.mm.plugin.finder.feed.model.internal.r0 r0Var = s0Var2 != null ? (sf2.j5) s0Var2.f20435i : null;
            BaseFinderFeed baseFinderFeed = r0Var instanceof BaseFinderFeed ? (BaseFinderFeed) r0Var : null;
            com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
            yc2.r1 r1Var = yc2.r1.W2;
            oh5.l[] lVarArr = new oh5.l[2];
            if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
                string = "";
            }
            lVarArr[0] = new oh5.l("liveid", string);
            lVarArr[1] = new oh5.l("barrage_count", String.valueOf(this.f353398n));
            u3Var.c(al2VarJ3, r1Var, ph5.c1.h(lVarArr));
        }
        this.f353397m = false;
        this.f353398n = 0;
    }

    @Override // u42.c
    public void L3() {
        this.f353401q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M3(qb2.fd r18) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.v0.M3(qb2.fd):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00d0 A[SYNTHETIC] */
    @Override // u42.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c2(wq4.g21 r14) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.v0.c2(wq4.g21):void");
    }
}
