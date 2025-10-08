package f45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class e extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        dx4.b bVar = new dx4.b();
        bVar.fromXml(state.f217732e);
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    @Override // k10.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View J3(cn.a r3) {
        /*
            r2 = this;
            dx4.b r3 = (dx4.b) r3
            java.lang.String r0 = "model"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.Class<t75.k> r0 = t75.k.class
            bv4.m r0 = bv4.n0.c(r0)
            t75.k r0 = (t75.k) r0
            t75.l r0 = (t75.l) r0
            r0.Ca()
            bn4.b r0 = r3.k()
            if (r0 == 0) goto L2e
            int r1 = r0.f17155e
            int r1 = r1 + 38
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            zm4.d r0 = (zm4.d) r0
            if (r0 == 0) goto L2e
            int r0 = r0.getType()
            r1 = 1
            if (r0 != r1) goto L2e
            goto L2f
        L2e:
            r1 = 0
        L2f:
            if (r1 == 0) goto L3e
            in.d r0 = new in.d
            r0.<init>()
            dx4.b r1 = r0.f271140b
            r0.f271140b = r3
            r0.c(r1, r3)
            goto L4a
        L3e:
            in.f r0 = new in.f
            r0.<init>()
            dx4.b r1 = r0.f271148c
            r0.f271148c = r3
            r0.c(r1, r3)
        L4a:
            androidx.appcompat.app.AppCompatActivity r3 = r2.getActivity()
            android.view.View r3 = r0.a(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: f45.e.J3(cn.a):android.view.View");
    }

    @Override // k10.g, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new c(this));
        }
    }
}
