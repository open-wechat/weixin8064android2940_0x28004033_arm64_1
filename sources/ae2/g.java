package ae2;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.flow.m2;
import kotlinx.coroutines.flow.q2;
import ph5.c0;
import ph5.n0;
import wq4.hu1;
import wq4.kq1;
import wq4.ly3;
import wq4.pz3;
import wq4.sq1;
import wq4.uq1;
import wq4.vq1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class g extends zd2.e {
    public final e3 A;
    public final i2 B;
    public final i2 C;
    public final e3 D;

    /* renamed from: f */
    public final i2 f2608f;

    /* renamed from: g */
    public final e3 f2609g;

    /* renamed from: h */
    public final h2 f2610h;

    /* renamed from: i */
    public final m2 f2611i;

    /* renamed from: m */
    public String f2612m;

    /* renamed from: n */
    public i f2613n;

    /* renamed from: o */
    public q f2614o;

    /* renamed from: p */
    public ly3 f2615p;

    /* renamed from: q */
    public final List f2616q;

    /* renamed from: r */
    public final List f2617r;

    /* renamed from: s */
    public final i2 f2618s;

    /* renamed from: t */
    public final e3 f2619t;

    /* renamed from: u */
    public int f2620u;

    /* renamed from: v */
    public long f2621v;

    /* renamed from: w */
    public int f2622w;

    /* renamed from: x */
    public int f2623x;

    /* renamed from: y */
    public int f2624y;

    /* renamed from: z */
    public final i2 f2625z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        i2 i2VarA = h3.a(new t());
        this.f2608f = i2VarA;
        this.f2609g = i2VarA;
        h2 h2VarB = q2.b(10, 0, null, 6, null);
        this.f2610h = h2VarB;
        this.f2611i = h2VarB;
        this.f2612m = "";
        List _dispatchSongList = Collections.synchronizedList(new LinkedList());
        this.f2616q = _dispatchSongList;
        kotlin.jvm.internal.o.f(_dispatchSongList, "_dispatchSongList");
        this.f2617r = _dispatchSongList;
        i2 i2VarA2 = h3.a(null);
        this.f2618s = i2VarA2;
        this.f2619t = i2VarA2;
        i2 i2VarA3 = h3.a(null);
        this.f2625z = i2VarA3;
        this.A = i2VarA3;
        this.B = h3.a(null);
        i2 i2VarA4 = h3.a(null);
        this.C = i2VarA4;
        this.D = i2VarA4;
    }

    public final boolean A3(LinkedList list) {
        kotlin.jvm.internal.o.g(list, "list");
        if (list.size() >= 2) {
            sq1 sq1Var = (sq1) n0.Y(list, 0);
            sq1 sq1Var2 = (sq1) n0.Y(list, 1);
            if (sq1Var != null && sq1Var2 != null && !kotlin.jvm.internal.o.b(sq1Var.f410103r, sq1Var2.f410103r) && kotlin.jvm.internal.o.b(sq1Var2.f410103r, ((v0) business(v0.class)).k5())) {
                ah0.v.V(f.f2607d);
                return true;
            }
        }
        return false;
    }

    public final void B3(a state) {
        kotlin.jvm.internal.o.g(state, "state");
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVSingSlice", "emitAnchorOptionState: " + state.f2580a, null);
        ((g3) this.f2618s).i(state);
    }

    public final void C3(a0 newState, boolean z16) {
        kotlin.jvm.internal.o.g(newState, "newState");
        i2 i2Var = this.f2608f;
        a0 a0Var = (a0) ((g3) i2Var).getValue();
        if (a0Var == null) {
            ((g3) i2Var).i(newState);
            return;
        }
        if (a0Var.getClass() != newState.getClass()) {
            ((g3) i2Var).i(newState);
            return;
        }
        if (!z16) {
            if (!(newState.a(a0Var))) {
                return;
            }
        }
        ((g3) i2Var).i(newState);
    }

    public final sq1 D3() {
        List list = this.f2617r;
        if (list != null) {
            return (sq1) n0.Y(list, 0);
        }
        return null;
    }

    public final i E3() {
        return this.f2613n;
    }

    public final boolean F3() {
        sq1 sq1VarD3 = D3();
        return kotlin.jvm.internal.o.b(sq1VarD3 != null ? sq1VarD3.f410103r : null, ((v0) business(v0.class)).k5());
    }

    public final boolean G3(sq1 sq1Var) {
        return kotlin.jvm.internal.o.b(sq1Var != null ? sq1Var.f410103r : null, ((v0) business(v0.class)).k5());
    }

    public final void I3(int i16) {
        if (i16 == 0) {
            this.f2624y = 600;
        } else {
            this.f2624y = i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVSingSlice", "update stayTrtcRoomTimeAfterStopSinging: " + this.f2624y + " value: " + i16, null);
    }

    public final void J3(String source, LinkedList list, int i16) {
        uq1 uq1Var;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(list, "list");
        if (this.f2620u > i16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiveKTVSingSlice", "updateDispatchSongList version invalid, source : " + source + " version: " + i16 + " firstSongVersion: " + this.f2620u, null);
            return;
        }
        if (!((x0) business(x0.class)).N3()) {
            StringBuilder sb6 = new StringBuilder("updateDispatchSongList no ktv mode: ");
            hu1 hu1Var = ((x0) business(x0.class)).f444318r;
            sb6.append(hu1Var != null ? Integer.valueOf(hu1Var.getInteger(1)) : null);
            com.tencent.mm.sdk.platformtools.m2.e("LiveKTVSingSlice", sb6.toString(), null);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sq1 sq1Var = (sq1) it.next();
            kotlin.jvm.internal.o.g(sq1Var, "<this>");
            String str = sq1Var.f410092d;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            sq1Var.f410092d = str;
            String str3 = sq1Var.f410093e;
            if (str3 == null) {
                str3 = "";
            }
            sq1Var.f410093e = str3;
            String str4 = sq1Var.f410101p;
            if (str4 == null) {
                str4 = "";
            }
            sq1Var.f410101p = str4;
            String str5 = sq1Var.f410103r;
            if (str5 != null) {
                str2 = str5;
            }
            sq1Var.f410103r = str2;
        }
        if (i16 != this.f2620u) {
            A3(list);
        }
        List list2 = this.f2616q;
        list2.clear();
        list2.addAll(list);
        this.f2620u = i16;
        ((g3) this.f2625z).i(list);
        i iVar = this.f2613n;
        int i17 = 0;
        if (iVar != null) {
            sq1 sq1Var2 = (sq1) n0.X(list);
            pz3 pz3Var = iVar.f2629c;
            if (sq1Var2 != null) {
                String str6 = sq1Var2.f410093e;
                sq1 sq1Var3 = iVar.f2627a;
                if (!kotlin.jvm.internal.o.b(str6, sq1Var3 != null ? sq1Var3.f410093e : null) && pz3Var != null) {
                    pz3Var.f407822i = 4;
                }
            }
            if (pz3Var != null && pz3Var.f407822i == 4) {
                iVar.a(sq1Var2);
            } else {
                iVar.f2637k = null;
            }
        }
        StringBuilder sb7 = new StringBuilder("updateDispatchSongList source: ");
        sb7.append(source);
        sb7.append(" dispatchVersion: ");
        sb7.append(this.f2620u);
        sb7.append(", infoList: ");
        StringBuilder sb8 = new StringBuilder();
        sb8.append("songList size: " + list.size() + " value = \n ");
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            sq1 sq1Var4 = (sq1) obj;
            StringBuilder sb9 = new StringBuilder(" index: ");
            sb9.append(i17);
            sb9.append(" info: ");
            kotlin.jvm.internal.o.g(sq1Var4, "<this>");
            StringBuilder sb10 = new StringBuilder("[song_mid: ");
            sb10.append(sq1Var4.f410092d);
            sb10.append(" unique_id: ");
            sb10.append(sq1Var4.f410093e);
            sb10.append(" mic_sdk_user_id: ");
            sb10.append(sq1Var4.f410103r);
            sb10.append(" song_name: ");
            vq1 vq1Var = sq1Var4.f410100o;
            sb10.append((vq1Var == null || (uq1Var = vq1Var.f412736d) == null) ? null : uq1Var.f411871e);
            sb10.append(" resource_info: ");
            vq1 vq1Var2 = sq1Var4.f410100o;
            sb10.append(vq1Var2 != null ? vq1Var2.f412737e : null);
            sb10.append(" ]");
            sb9.append(sb10.toString());
            sb9.append(" \n");
            sb8.append(sb9.toString());
            i17 = i18;
        }
        String string = sb8.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb7.append(string);
        sb7.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVSingSlice", sb7.toString(), null);
    }

    public final void K3(String source, long j16) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVSingSlice", "updateSongListVersion source: " + source + " new: " + j16 + " songListVersion: " + this.f2621v, null);
        if (this.f2621v < j16) {
            this.f2621v = j16;
        }
    }

    public final void L3(String source, kq1 kq1Var) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(source, "source");
        ((g3) this.B).i(kq1Var);
        K3("updateWaitPlayerList", kq1Var != null ? kq1Var.f403352f : -1L);
        StringBuilder sb6 = new StringBuilder("updateWaitPlayerList source: ");
        sb6.append(source);
        sb6.append(" waitList: ");
        sb6.append((kq1Var == null || (linkedList = kq1Var.f403351e) == null) ? null : Integer.valueOf(linkedList.size()));
        sb6.append(" all: ");
        sb6.append(kq1Var != null ? Integer.valueOf(kq1Var.f403350d) : null);
        sb6.append(" version: ");
        sb6.append(kq1Var != null ? Long.valueOf(kq1Var.f403352f) : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVSingSlice", sb6.toString(), null);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f2615p = null;
        ((g3) this.f2618s).i(null);
        ((g3) this.f2625z).i(null);
        this.f2616q.clear();
        this.f2613n = null;
        this.f2614o = null;
        ((g3) this.f2608f).i(null);
        ((g3) this.B).i(null);
        ((g3) this.C).i(null);
        this.f2620u = 0;
        this.f2621v = 0L;
        this.f2622w = 0;
        this.f2623x = 0;
        I3(0);
        this.f2612m = "";
    }
}
