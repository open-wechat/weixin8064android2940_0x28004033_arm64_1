package ii3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class h0 {

    /* renamed from: g, reason: collision with root package name */
    public static final f0 f270354g = new f0(null);

    /* renamed from: a, reason: collision with root package name */
    public final c65.b f270355a;

    /* renamed from: b, reason: collision with root package name */
    public final int f270356b;

    /* renamed from: c, reason: collision with root package name */
    public final long f270357c;

    /* renamed from: d, reason: collision with root package name */
    public final int f270358d;

    /* renamed from: e, reason: collision with root package name */
    public final r0 f270359e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f270360f;

    public h0(c65.b lifeCycleKeeper, int i16, long j16, int i17, r0 r0Var) {
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        this.f270355a = lifeCycleKeeper;
        this.f270356b = i16;
        this.f270357c = j16;
        this.f270358d = i17;
        this.f270359e = r0Var;
    }

    public final void a(boolean z16, com.tencent.mm.protobuf.g gVar, List list) {
        ArrayList arrayList;
        if (z16) {
            this.f270360f = null;
        }
        StringBuilder sb6 = new StringBuilder("GetListenVideoBgmList bgmListType:");
        sb6.append(this.f270358d);
        sb6.append(" loadFirstPage:");
        sb6.append(z16);
        sb6.append(" cgiSessionBuffer:");
        sb6.append(this.f270360f != null);
        sb6.append(" idList:");
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(" " + ((String) it.next()));
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        m2.j("GetListenVideoBgmListHelper", sb6.toString(), null);
        f0 f0Var = f270354g;
        r0 r0Var = this.f270359e;
        ma5.g gVarJ = new tj3.a(this.f270358d, this.f270356b, this.f270360f, this.f270357c, gVar, null, list, f0.a(f0Var, r0Var != null ? r0Var.getActivity() : null, null, 2, null).toString(), null, 288, null).j();
        if (gVarJ != null) {
            gVarJ.m(this.f270355a);
            gVarJ.s(new g0(this, z16));
        }
    }
}
