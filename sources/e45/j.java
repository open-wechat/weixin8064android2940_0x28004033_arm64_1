package e45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.chatting.dc;
import e45.j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class j extends i10.i {

    /* renamed from: r, reason: collision with root package name */
    public static final h f218535r = new h(null);

    /* renamed from: p, reason: collision with root package name */
    public boolean f218536p;

    /* renamed from: q, reason: collision with root package name */
    public final Set f218537q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f218537q = new LinkedHashSet();
    }

    public static final boolean W3(String str, String str2, Boolean bool, long j16, String str3, String str4) {
        return f218535r.a(str, str2, bool, j16, str3, str4);
    }

    @Override // i10.i
    public cn.a J3() {
        return new ux4.i();
    }

    @Override // i10.i
    public String K3() {
        String xml;
        qn4.c cVarK = ((ux4.i) O3()).k();
        return (cVarK == null || (xml = cVarK.toXml()) == null) ? "" : xml;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).J3(P3(), dc.d(action.f428831b));
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        h hVar = f218535r;
        String strP3 = P3();
        Boolean boolValueOf = Boolean.valueOf(this.f266185e);
        ux4.i iVar = (ux4.i) O3();
        long j16 = iVar.getLong(iVar.f25376d + 0);
        ux4.i iVar2 = (ux4.i) O3();
        hVar.a(toUser, strP3, boolValueOf, j16, iVar2.getString(iVar2.f25376d + 1), null);
        X3(toUser, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X3(java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e45.j.X3(java.lang.String, boolean):void");
    }

    @Override // i10.i, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        super.onCreate(bundle);
        getActivity().getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.ui.transmit.uic.ForwardFinderFeedUIC$onCreate$1
            @l0(m.ON_DESTROY)
            public final void onDestroy() {
                j jVar = this.f197695d;
                if (!jVar.f218536p) {
                    Iterator it = jVar.f218537q.iterator();
                    while (it.hasNext()) {
                        jVar.X3((String) it.next(), false);
                    }
                }
                jVar.getActivity().getLifecycle().c(this);
            }
        });
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new i(this));
    }
}
