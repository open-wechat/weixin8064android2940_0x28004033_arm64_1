package com.tencent.mm.plugin.subapp.ui.voicereminder;

import android.content.res.Resources;
import android.os.Bundle;
import c05.b;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import nt0.b8;
import q24.l;
import tw4.a;
import y24.c;
import y24.d;
import y24.e;

@a(3)
/* loaded from: classes7.dex */
public class RemindDialog extends HellActivity {

    /* renamed from: i */
    public static final List f162537i = new ArrayList();

    /* renamed from: m */
    public static boolean f162538m = false;

    /* renamed from: g */
    public g0 f162542g;

    /* renamed from: d */
    public String f162539d = "";

    /* renamed from: e */
    public final List f162540e = new ArrayList();

    /* renamed from: f */
    public final q3 f162541f = new q3();

    /* renamed from: h */
    public final b8 f162543h = new y24.a(this);

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return (getAssets() == null || a3.f181964e == null) ? super.getResources() : a3.f181964e;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = b.a(this).getString(R.string.k_a);
        aVar.f198335s = " ";
        aVar.f198338v = b.a(this).getString(R.string.k_8);
        aVar.E = new y24.b(this);
        aVar.f198339w = b.a(this).getString(R.string.k__);
        aVar.F = new c(this);
        aVar.H = new d(this);
        this.f162539d = getIntent().getStringExtra("_RemindDialog_User");
        String stringExtra = getIntent().getStringExtra("_RemindDialog_Remind");
        ArrayList arrayList = (ArrayList) this.f162540e;
        arrayList.clear();
        arrayList.add(stringExtra);
        Iterator it = ((ArrayList) f162537i).iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        g0 g0Var = new g0(this, R.style.wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        this.f162542g = g0Var;
        g0Var.setCanceledOnTouchOutside(false);
        this.f162542g.show();
        this.f162541f.post(new e(this));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        b8 b8Var;
        f162538m = false;
        l lVarAa = l.aa();
        if (lVarAa != null && (b8Var = this.f162543h) != null) {
            ((HashSet) lVarAa.f332703h).remove(b8Var);
        }
        super.onPause();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        b8 b8Var;
        f162538m = true;
        l lVarAa = l.aa();
        if (lVarAa != null && (b8Var = this.f162543h) != null) {
            ((HashSet) lVarAa.f332703h).add(b8Var);
        }
        super.onResume();
    }
}
