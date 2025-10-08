package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f163870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b64.f f163871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f163872f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(e3 e3Var, b64.f fVar, boolean z16) {
        super(0);
        this.f163870d = e3Var;
        this.f163871e = fVar;
        this.f163872f = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Resources resources;
        String str;
        e3 e3Var = this.f163870d;
        boolean zK = e3Var.f163922d.k(524288);
        Context context = e3Var.f163930n;
        r54.h1 h1Var = e3Var.C;
        b64.f fVar = this.f163871e;
        if (zK) {
            b64.f fVarR = (fVar == null || (str = fVar.field_StatusID) == null) ? null : r44.f0.f341985a.H().r(str);
            StringBuilder sb6 = new StringBuilder("updateBtnMore: onClick item expired=");
            sb6.append(fVarR != null ? Boolean.valueOf(fVarR.K0()) : null);
            com.tencent.mm.sdk.platformtools.m2.j(e3Var.f163923e, sb6.toString(), null);
            if (fVarR == null || !(!fVarR.K0())) {
                r54.e1 e1Var = (r54.e1) h1Var;
                e1Var.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                LayoutInflater.from(context);
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
                ArrayList arrayList = new ArrayList();
                new ArrayList();
                r54.q0 q0Var = new r54.q0(context);
                String str2 = fVar != null ? fVar.field_StatusID : null;
                if (str2 != null) {
                    r54.r0 r0Var = new r54.r0(e1Var, context, str2);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        tw4.h4 h4Var = (tw4.h4) ((MenuItem) it.next());
                        h4Var.f367668x = null;
                        h4Var.f367669y = null;
                    }
                    arrayList.clear();
                    ArrayList arrayList2 = new ArrayList();
                    Context context2 = q0Var.f342580d;
                    String string = (context2 == null || (resources = context2.getResources()) == null) ? null : resources.getString(R.string.f49109jv2);
                    tw4.h4 h4Var2 = new tw4.h4(context, R.id.jgi, 0);
                    h4Var2.f367656i = string;
                    arrayList2.add(h4Var2);
                    if (arrayList2.size() == 0) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                    } else {
                        i1Var.f198461i = q0Var;
                        i1Var.f198469q = r0Var;
                        i1Var.f198453d = null;
                        i1Var.E = null;
                        i1Var.u();
                    }
                }
            } else {
                ((r54.e1) h1Var).T(context, fVar);
            }
        } else {
            if (e3Var.f163922d.k(1048576) && this.f163872f) {
                ((r54.e1) h1Var).T(context, fVar);
                f64.o.g(f64.o.f226133a, e3Var.f163930n, 37L, null, this.f163871e, 0L, 0L, 0L, 0L, null, null, r6.f351826g, 1012, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
