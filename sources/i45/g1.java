package i45;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import nt0.s1;
import nt0.w1;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class g1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f266904d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f266905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f266904d = oh5.h.a(new f1(this));
        this.f266905e = new LinkedHashMap();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        ft4.f fVarD3;
        super.onActivityResult(i16, i17, intent);
        m2.j("SelectMassSendContactUIC", "onActivityResult resultCode:" + i17 + ", data:" + intent + ", requestCode:" + i16, null);
        if (i17 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        String stringExtra2 = intent.getStringExtra("Select_Contact");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
        ArrayList arrayList = new ArrayList();
        List listB0 = stringExtra != null ? wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null) : null;
        List<String> list = listB0 != null && (listB0.isEmpty() ^ true) ? listB0 : null;
        LinkedHashMap linkedHashMap = this.f266905e;
        if (list != null) {
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str : list) {
                if (!(str == null || str.length() == 0)) {
                    if (s1.B(str)) {
                        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                        List<String> listN = s1.n(str);
                        if (listN != null) {
                            for (String str2 : listN) {
                                if (((u1) ((i3) j1.s(i3.class))).fa().h(str2) && !str2.equals(w1.s()) && !wk5.n0.y(str2, "openim", false)) {
                                    arrayList2.add(str2);
                                    if (!linkedHashMap.containsKey(str2)) {
                                        linkedHashMap.put(str2, 1);
                                    }
                                }
                            }
                        }
                    } else {
                        arrayList2.add(str);
                        if (!linkedHashMap.containsKey(str)) {
                            linkedHashMap.put(str, 1);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
        }
        if (stringArrayListExtra != null) {
            Iterator<T> it = stringArrayListExtra.iterator();
            while (it.hasNext()) {
                List<String> listJ = ((kz2.b) lz2.a.a()).j((String) it.next());
                kotlin.jvm.internal.o.d(listJ);
                for (String str3 : listJ) {
                    if (!linkedHashMap.containsKey(str3)) {
                        linkedHashMap.put(str3, 3);
                    }
                    if (!arrayList.contains(str3)) {
                        arrayList.add(str3);
                    }
                }
            }
        }
        if (i16 == 1) {
            ft4.f fVarD32 = D3();
            if (fVarD32 != null) {
                fVarD32.v(new x25.h0(ph5.n0.Q0(arrayList), i16));
            }
        } else if (i16 == 7) {
            ft4.f fVarD33 = D3();
            if (fVarD33 != null) {
                fVarD33.v(new x25.p(ph5.n0.Q0(arrayList), i16));
            }
        } else if (i16 == 8 && (fVarD3 = D3()) != null) {
            fVarD3.v(new x25.h0(ph5.n0.Q0(arrayList), i16));
        }
        if (i16 == 3) {
            if (stringExtra2 == null || wk5.n0.K(stringExtra2)) {
                return;
            }
            for (String str4 : wk5.n0.b0(stringExtra2, new String[]{","}, false, 0, 6, null)) {
                if (!linkedHashMap.containsKey(str4)) {
                    linkedHashMap.put(str4, 3);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.l3(getActivity(), c1.f266881d);
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new e1(this));
    }
}
