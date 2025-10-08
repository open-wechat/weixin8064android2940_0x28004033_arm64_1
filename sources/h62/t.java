package h62;

import android.view.ViewGroup;
import androidx.lifecycle.j0;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import ph5.d0;
import ph5.n0;
import wq4.a15;
import wq4.yj1;
import wq4.zj1;
import zd2.x0;

/* loaded from: classes3.dex */
public final class t extends zd2.e {

    /* renamed from: f */
    public final String f259301f;

    /* renamed from: g */
    public final LiveMutableData f259302g;

    /* renamed from: h */
    public boolean f259303h;

    /* renamed from: i */
    public kk2.z f259304i;

    /* renamed from: m */
    public final i2 f259305m;

    /* renamed from: n */
    public final LiveMutableData f259306n;

    /* renamed from: o */
    public final LiveMutableData f259307o;

    /* renamed from: p */
    public final LiveMutableData f259308p;

    /* renamed from: q */
    public final LiveMutableData f259309q;

    /* renamed from: r */
    public final j0 f259310r;

    /* renamed from: s */
    public final List f259311s;

    /* renamed from: t */
    public final List f259312t;

    /* renamed from: u */
    public final Set f259313u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259301f = "LiveGiftSlice";
        this.f259302g = new LiveMutableData();
        this.f259305m = h3.a(Boolean.FALSE);
        this.f259306n = new LiveMutableData();
        this.f259307o = new LiveMutableData();
        this.f259308p = new LiveMutableData();
        this.f259309q = new LiveMutableData();
        this.f259310r = new j0(null);
        this.f259311s = new ArrayList();
        this.f259312t = new ArrayList();
        this.f259313u = new LinkedHashSet();
    }

    public static MagicRewardView A3(t tVar, String str, ViewGroup root, int i16, ViewGroup.LayoutParams layoutParams, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            str = "";
        }
        String source = str;
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        int i18 = i16;
        if ((i17 & 8) != 0) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        ViewGroup.LayoutParams params = layoutParams;
        tVar.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(params, "params");
        kk2.z zVar = tVar.f259304i;
        if (zVar == null) {
            zVar = new kk2.z();
        }
        kk2.z zVar2 = zVar;
        tVar.f259304i = zVar2;
        return zVar2.a(source, mk2.c.f305685e, root, i18, params);
    }

    public static MagicRewardView B3(t tVar, String str, ViewGroup root, int i16, ViewGroup.LayoutParams layoutParams, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            str = "";
        }
        String source = str;
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        int i18 = i16;
        if ((i17 & 8) != 0) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        ViewGroup.LayoutParams params = layoutParams;
        tVar.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(params, "params");
        kk2.z zVar = tVar.f259304i;
        if (zVar == null) {
            zVar = new kk2.z();
        }
        kk2.z zVar2 = zVar;
        tVar.f259304i = zVar2;
        return zVar2.a(source, mk2.c.f305684d, root, i18, params);
    }

    public final List C3() {
        List list = this.f259311s;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!n0.M(this.f259313u, ((yj1) obj).f415273d)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void D3() {
        yj1 yj1Var = (yj1) n0.X(C3());
        StringBuilder sb6 = new StringBuilder("update outer free gift = ");
        sb6.append(yj1Var != null ? u.a(yj1Var) : null);
        m2.j(this.f259301f, sb6.toString(), null);
        this.f259310r.postValue(yj1Var);
    }

    public final void E3(zj1 freeGiftInfo) {
        kotlin.jvm.internal.o.g(freeGiftInfo, "freeGiftInfo");
        synchronized (this) {
            if (freeGiftInfo.f416059d != ((x0) business(x0.class)).f444313m) {
                m2.s(this.f259301f, "sync freegift but objectId " + freeGiftInfo.f416059d + " does not match current Object", null);
            }
            m2.j(this.f259301f, "on receive free gift list " + u.b(freeGiftInfo), null);
            String str = this.f259301f;
            StringBuilder sb6 = new StringBuilder();
            sb6.append("on receive free gift list when local received = ");
            List list = this.f259312t;
            ArrayList arrayList = new ArrayList(d0.q(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(u.a((yj1) it.next()));
            }
            sb6.append(arrayList);
            sb6.append("  sentGiftList = ");
            sb6.append(this.f259313u);
            m2.j(str, sb6.toString(), null);
            ArrayList arrayList2 = new ArrayList();
            LinkedList gift = freeGiftInfo.f416060e;
            kotlin.jvm.internal.o.f(gift, "gift");
            arrayList2.addAll(gift);
            Iterator it5 = ((ArrayList) this.f259312t).iterator();
            while (it5.hasNext()) {
                yj1 yj1Var = (yj1) it5.next();
                ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    arrayList3.add(((yj1) it6.next()).f415273d);
                }
                if (!arrayList3.contains(yj1Var.f415273d)) {
                    arrayList2.add(0, yj1Var);
                }
            }
            ((ArrayList) this.f259311s).clear();
            ((ArrayList) this.f259311s).addAll(arrayList2);
            String str2 = this.f259301f;
            StringBuilder sb7 = new StringBuilder();
            sb7.append("save free gift list after merge ");
            List list2 = this.f259311s;
            ArrayList arrayList4 = new ArrayList(d0.q(list2, 10));
            Iterator it7 = ((ArrayList) list2).iterator();
            while (it7.hasNext()) {
                arrayList4.add(u.a((yj1) it7.next()));
            }
            sb7.append(arrayList4);
            m2.j(str2, sb7.toString(), null);
            kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new r(freeGiftInfo, this, null), 2, null);
        }
    }

    public final a15 F3(yj1 yj1Var) {
        kotlin.jvm.internal.o.g(yj1Var, "<this>");
        a15 a15Var = new a15();
        a15Var.set(5, yj1Var.f415273d);
        a15Var.set(6, Long.valueOf(yj1Var.f415275f));
        a15Var.set(1, 1L);
        return a15Var;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f259303h = false;
        kk2.z zVar = this.f259304i;
        if (zVar != null) {
            zVar.b("onCleared", mk2.c.f305684d);
        }
        kk2.z zVar2 = this.f259304i;
        if (zVar2 != null) {
            zVar2.b("onCleared", mk2.c.f305685e);
        }
        ((ArrayList) this.f259311s).clear();
        ((ArrayList) this.f259312t).clear();
        this.f259313u.clear();
        ah0.v.V(new p(this));
    }
}
