package com.tencent.mm.sensitive.ui;

import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import di5.q;
import eu4.h;
import fu4.t;
import fu4.u;
import fu4.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.n0;
import s35.n;
import tw4.a;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import zt4.i;

@a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sensitive/ui/SysPermissionDialogUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "sensitive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SysPermissionDialogUI extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static q f182709i;

    /* renamed from: e, reason: collision with root package name */
    public int f182710e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f182711f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f182712g;

    /* renamed from: h, reason: collision with root package name */
    public int f182713h = -1;

    public final void K6(h0 h0Var, l lVar) {
        h.b(h.f224079a, 101L, Long.valueOf(h0Var.f439633e), null, null, 12, null);
        t tVar = t.f233727a;
        int i16 = this.f182713h;
        tVar.j(this, h0Var, (i16 == 1001 || i16 == 1002) ? g0.T : null, new v(h0Var, this, lVar));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i16 = getContext().getResources().getConfiguration().orientation;
        n.e(getWindow());
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_PERMISSION_LIST");
        f0 f0Var = null;
        String[] strArr = stringArrayListExtra != null ? (String[]) stringArrayListExtra.toArray(new String[0]) : null;
        this.f182713h = getIntent().getIntExtra("KEY_PERMISSION_REQUEST_CODE", -1);
        if (strArr != null) {
            this.f182711f = new ArrayList();
            for (String str : strArr) {
                HashMap map = i.f447424a;
                h0 h0Var = (h0) i.f447425b.get(str);
                if (h0Var != null) {
                    ArrayList arrayList = this.f182711f;
                    o.d(arrayList);
                    if (!(true ^ arrayList.contains(h0Var))) {
                        h0Var = null;
                    }
                    if (h0Var != null) {
                        ArrayList arrayList2 = this.f182711f;
                        o.d(arrayList2);
                        arrayList2.add(h0Var);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.f182711f;
            o.d(arrayList4);
            arrayList3.addAll(arrayList4);
            this.f182712g = arrayList3;
            q qVar = f182709i;
            this.f182710e = qVar != null ? qVar.hashCode() : 0;
            ArrayList arrayList5 = this.f182712g;
            o.d(arrayList5);
            if (!(!arrayList5.isEmpty())) {
                arrayList5 = null;
            }
            f0 f0Var2 = f0.f319900a;
            if (arrayList5 != null) {
                K6((h0) n0.V(arrayList5), new u(this, strArr));
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                getIntent().putExtra("IS_FROM_DELEGATE", true);
                ArrayList arrayList6 = this.f182711f;
                if (arrayList6 != null) {
                    Iterator it = arrayList6.iterator();
                    while (it.hasNext()) {
                        h.b(h.f224079a, 151L, Long.valueOf(((h0) it.next()).f439633e), null, null, 12, null);
                    }
                }
                s3.h.d(this, strArr, this.f182713h);
            }
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        HashMap map;
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        int length = grantResults.length;
        int i17 = 0;
        int i18 = 0;
        while (i17 < length) {
            int i19 = grantResults[i17];
            int i26 = i18 + 1;
            HashMap map2 = i.f447424a;
            h0 h0Var = (h0) i.f447425b.get(permissions[i18]);
            if (h0Var != null) {
                int i27 = grantResults[i18];
                h hVar = h.f224079a;
                int i28 = h0Var.f439633e;
                if (i27 != -1) {
                    zt4.h hVar2 = (zt4.h) i.f447424a.get(h0Var);
                    if (hVar2 != null && (map = hVar2.f447423c) != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            ((e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ob(h0Var.f439632d, ((g0) entry.getKey()).f439616d, !r9.Sa(h0Var, (g0) entry.getKey()));
                        }
                    }
                    h.b(hVar, 162L, Long.valueOf(i28), null, Boolean.TRUE, 4, null);
                } else if (s3.h.e(getContext(), permissions[i18])) {
                    h.b(hVar, 163L, Long.valueOf(i28), null, Boolean.TRUE, 4, null);
                } else {
                    h.b(hVar, 164L, Long.valueOf(i28), null, Boolean.TRUE, 4, null);
                }
            }
            i17++;
            i18 = i26;
        }
        finish();
        q qVar = f182709i;
        if (qVar != null) {
            qVar.invoke(Integer.valueOf(i16), permissions, grantResults);
        }
        q qVar2 = f182709i;
        if ((qVar2 != null ? qVar2.hashCode() : 0) == this.f182710e) {
            f182709i = null;
        }
    }
}
