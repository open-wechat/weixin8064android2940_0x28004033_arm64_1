package i10;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import b45.b0;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import ds2.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.n;
import ph5.n0;
import rn0.q;
import x25.j0;
import x25.l0;

/* loaded from: classes7.dex */
public abstract class i extends ob3.a {

    /* renamed from: o */
    public static final a f266183o = new a(null);

    /* renamed from: d */
    public final ArrayList f266184d;

    /* renamed from: e */
    public boolean f266185e;

    /* renamed from: f */
    public boolean f266186f;

    /* renamed from: g */
    public final oh5.g f266187g;

    /* renamed from: h */
    public final oh5.g f266188h;

    /* renamed from: i */
    public final oh5.g f266189i;

    /* renamed from: m */
    public final oh5.g f266190m;

    /* renamed from: n */
    public final oh5.g f266191n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f266184d = new ArrayList();
        this.f266187g = oh5.h.a(new f(this));
        this.f266188h = oh5.h.a(new b(this));
        this.f266189i = oh5.h.a(new e(this));
        this.f266190m = oh5.h.a(new g(this));
        this.f266191n = oh5.h.a(new d(this));
    }

    public boolean I3() {
        return true;
    }

    public abstract cn.a J3();

    public String K3() {
        return "";
    }

    public void L3(List usernameList) {
        l0 l0Var;
        String strS;
        o.g(usernameList, "usernameList");
        Bundle bundle = new Bundle();
        ft4.f fVarD3 = D3();
        if (fVarD3 != null && (l0Var = (l0) fVarD3.getState()) != null) {
            HashMap reportInfoMap = l0Var.C;
            o.g(reportInfoMap, "reportInfoMap");
            ArrayList arrayList = new ArrayList();
            if (a3.q()) {
                strS = w1.s();
            } else {
                IPCString iPCString = (IPCString) l.b(z9.f182649a, IPCVoid.f64407d, com.tencent.mm.ui.mvvm.uic.conversation.recent.a.class);
                strS = iPCString != null ? iPCString.f64406d : null;
                if (strS == null) {
                    strS = "";
                }
            }
            Iterator it = usernameList.iterator();
            while (it.hasNext()) {
                String toUser = (String) it.next();
                o.g(toUser, "toUser");
                int i16 = 2;
                int i17 = d3.E4(toUser) ? 4 : o.b(toUser, strS) ? 1 : o.b(toUser, "filehelper") ? 2 : 3;
                j0 j0Var = (j0) reportInfoMap.get(toUser);
                Integer numValueOf = j0Var != null ? Integer.valueOf(j0Var.f419600a) : null;
                if (numValueOf == null || numValueOf.intValue() != 1) {
                    if (numValueOf != null && numValueOf.intValue() == 2) {
                        i16 = 6;
                    } else if (numValueOf != null && numValueOf.intValue() == 3) {
                        i16 = 1;
                    } else if (numValueOf != null && numValueOf.intValue() == 4) {
                        i16 = 7;
                    } else if (numValueOf != null && numValueOf.intValue() == 5) {
                        i16 = 3;
                    } else if (numValueOf != null && numValueOf.intValue() == 6) {
                        i16 = 5;
                    } else if (numValueOf != null && numValueOf.intValue() == 0) {
                        i16 = 0;
                    }
                }
                arrayList.add("{'RecieveType':" + i17 + ";'ToUserId':" + toUser + ";'ToUserFrom':" + i16 + '}');
            }
            bundle.putString("ForwardParams_ReportForwardObjList", n0.e0(arrayList, "#", null, null, 0, null, null, 62, null));
        }
        bundle.putInt("ForwardParams_ReportConfirmScreenFrom", 1);
        bundle.putString("ForwardParams_ReportSessionId", com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b);
        bundle.putInt("ForwardParams_ReportFromScene", getIntent().getIntExtra("ForwardParams_ReportFromScene", 0));
        f266183o.a(getContext(), O3(), usernameList, R3(), ((Boolean) ((n) this.f266191n).getValue()).booleanValue(), bundle, null, new c(this, usernameList));
    }

    public final void M3(boolean z16, boolean z17, String str) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new y25.b(null, null, null, Boolean.valueOf(z16), str, z17, 7, null));
        }
        Intent intent = new Intent();
        intent.putExtra("SendMsgUsernames", this.f266184d);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    public final q N3() {
        return (q) ((n) this.f266188h).getValue();
    }

    public final cn.a O3() {
        return (cn.a) ((n) this.f266189i).getValue();
    }

    public final String P3() {
        return (String) ((n) this.f266187g).getValue();
    }

    public final i8 Q3() {
        return (i8) ((n) this.f266190m).getValue();
    }

    public final Class R3() {
        c45.b bVar;
        a0 a0Var = (a0) bv4.n0.c(a0.class);
        cn.a model = O3();
        ((b0) a0Var).getClass();
        o.g(model, "model");
        Iterator it = c45.g.f19560a.iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            }
            bVar = (c45.b) it.next();
            if (o.b(model.getClass(), bVar.h())) {
                break;
            }
        }
        Class clsF = bVar != null ? bVar.f() : null;
        o.e(clsF, "null cannot be cast to non-null type java.lang.Class<out com.tencent.mm.feature.forward.preview.BaseForwardMsgPreviewUIC<MODEL of com.tencent.mm.feature.forward.entry.BaseForwardUIC>>");
        return clsF;
    }

    public abstract boolean S3(y25.c cVar);

    public boolean T3() {
        return getIntent().getBooleanExtra("ForwardParams_EnableContentClick", true);
    }

    public void U3() {
    }

    public void V3(String toUser) {
        o.g(toUser, "toUser");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new h(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (this.f266186f) {
            Intent intent = new Intent();
            intent.putExtra("finish_by_forward_to_wework", true);
            getActivity().setResult(0, intent);
            getActivity().finish();
        }
    }
}
