package sz2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class h1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359872d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f359873e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f359874f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f359875g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f359876h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f359877i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f359878m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f359879n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f359880o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f359881p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359872d = oh5.h.a(new g1(this));
        oh5.g gVarA = oh5.h.a(new f1(this));
        this.f359873e = gVarA;
        HashSet hashSet = new HashSet();
        Iterator it = ((List) ((oh5.n) gVarA).getValue()).iterator();
        while (it.hasNext()) {
            hashSet.add((String) it.next());
        }
        this.f359874f = hashSet;
        this.f359875g = oh5.h.a(new z0(this));
        this.f359876h = oh5.h.a(new e1(this));
        this.f359877i = oh5.h.a(new d1(this));
        this.f359878m = oh5.h.a(new b1(this));
        this.f359879n = oh5.h.a(new c1(this));
        this.f359880o = oh5.h.a(new a1(this));
        this.f359881p = oh5.h.a(new w0(this));
    }

    public final int I3() {
        return ((Number) ((oh5.n) this.f359879n).getValue()).intValue();
    }

    public final int J3() {
        return ((Number) ((oh5.n) this.f359877i).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x015d A[Catch: Exception -> 0x01b8, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b8, blocks: (B:29:0x0120, B:31:0x0130, B:33:0x0136, B:38:0x0141, B:39:0x015d, B:42:0x0167, B:51:0x0190, B:44:0x0176, B:46:0x017c), top: B:59:0x0120 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3(x25.l0 r18) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sz2.h1.K3(x25.l0):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new y0(this));
    }
}
