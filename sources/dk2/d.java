package dk2;

import ah0.v;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import g32.t0;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.c0;
import ph5.n0;
import wq4.al2;
import wq4.i21;
import wq4.zv2;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class d extends zd2.e {

    /* renamed from: f */
    public volatile String f212097f;

    /* renamed from: g */
    public volatile boolean f212098g;

    /* renamed from: h */
    public ak2.e f212099h;

    /* renamed from: i */
    public ak2.d f212100i;

    /* renamed from: m */
    public final CopyOnWriteArrayList f212101m;

    /* renamed from: n */
    public final oh5.g f212102n;

    /* renamed from: o */
    public boolean f212103o;

    /* renamed from: p */
    public boolean f212104p;

    /* renamed from: q */
    public int f212105q;

    /* renamed from: r */
    public i21 f212106r;

    /* renamed from: s */
    public int f212107s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(tb2.e liveBuContext) {
        super(liveBuContext);
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        this.f212097f = "";
        this.f212099h = new ak2.e(0L, 0, 0, false);
        this.f212101m = new CopyOnWriteArrayList();
        this.f212102n = oh5.h.a(b.f212095d);
    }

    public final LinkedList A3() {
        return (LinkedList) ((oh5.n) this.f212102n).getValue();
    }

    public final synchronized void B3(int i16, boolean z16) {
        boolean z17;
        String username;
        i21 i21Var;
        com.tencent.mm.protobuf.g byteString = null;
        if (!z16) {
            if (this.f212098g) {
                m2.j("LiveMsgOffsetSlice", "getMessage invalid,message requesting!", null);
                return;
            }
        }
        c0 c0Var = new c0();
        if (!z16) {
            i21 i21Var2 = this.f212106r;
            z17 = (i21Var2 != null ? i21Var2.getByteString(3) : null) == null;
        }
        c0Var.f292771d = z17;
        this.f212098g = true;
        long j16 = ((x0) business(x0.class)).f444317q.getLong(0);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('-');
        sb6.append(System.currentTimeMillis());
        this.f212097f = sb6.toString();
        FinderObject finderObject = ((v0) business(v0.class)).f444180m;
        if (finderObject == null || (username = finderObject.getUsername()) == null) {
            username = "";
        }
        String str = username;
        long j17 = ((x0) business(x0.class)).f444313m;
        String str2 = ((x0) business(x0.class)).f444321u;
        al2 al2Var = new al2();
        int i17 = this.f212107s;
        boolean z18 = c0Var.f292771d;
        boolean z19 = !z18;
        if (!z18 && (i21Var = this.f212106r) != null) {
            byteString = i21Var.getByteString(3);
        }
        v.S(new t0(str, j16, j17, str2, i17, "", al2Var, i16, z19, byteString, this.f212097f).j(), new a(this, i16, z16, c0Var));
    }

    public final void C3(String str) {
        StringBuilder sb6 = new StringBuilder("ReplayMsgInfo:");
        sb6.append(str);
        sb6.append(" msg size:");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f212101m;
        sb6.append(copyOnWriteArrayList.size());
        sb6.append("(second:");
        zv2 zv2Var = (zv2) n0.X(copyOnWriteArrayList);
        sb6.append(zv2Var != null ? zv2Var.getInteger(0) : 0);
        sb6.append('~');
        zv2 zv2Var2 = (zv2) n0.i0(copyOnWriteArrayList);
        sb6.append(zv2Var2 != null ? zv2Var2.getInteger(0) : 0);
        sb6.append(')');
        m2.j("LiveMsgOffsetSlice", sb6.toString(), null);
    }

    public final void D3(int i16) {
        if (i16 != this.f212105q) {
            m2.j("LiveMsgOffsetSlice", "startOffsetSec from:" + this.f212105q + " to " + i16, null);
            this.f212105q = i16;
        }
    }

    public final void E3(int i16, boolean z16) {
        boolean z17 = ((j) business(j.class)).D;
        int i17 = this.f212099h.f4094c;
        m2.j("LiveMsgOffsetSlice", "tryGetMessage playerOffsetSecond:" + i16 + "(total:" + i17 + "),force:" + z16 + ",replayTransitioning:" + z17, null);
        if (i16 < 0 || z17) {
            return;
        }
        if (z16) {
            B3(i16, z16);
            return;
        }
        zv2 zv2Var = (zv2) n0.i0(this.f212101m);
        boolean z18 = false;
        int integer = zv2Var != null ? zv2Var.getInteger(0) : 0;
        int i18 = integer - i16;
        if (i18 >= 0 && i18 < 3) {
            if (1 <= integer && integer < i17) {
                z18 = true;
            }
            if (z18) {
                B3(integer + 1, z16);
            }
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        m2.j("LiveMsgOffsetSlice", "onCleared", null);
        this.f212097f = "";
        this.f212098g = false;
        this.f212101m.clear();
        A3().clear();
        this.f212100i = null;
        m2.j("LiveMsgOffsetSlice", "set offsetMsgInfo last buffer to null!", null);
        this.f212106r = null;
    }
}
