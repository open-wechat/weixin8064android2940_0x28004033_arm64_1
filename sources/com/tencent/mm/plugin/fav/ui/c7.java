package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import com.tencent.mm.ui.qc;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class c7 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f94978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f94979e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f94980f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f94981g;

    public c7(q7 q7Var, String str, int i16, int i17) {
        this.f94978d = q7Var;
        this.f94979e = str;
        this.f94980f = i16;
        this.f94981g = i17;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 52428 && i17 == -1) {
            String stringExtra = intent.getStringExtra("change_name");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                return;
            }
            q7 q7Var = this.f94978d;
            p8 p8Var = q7Var.f95688o;
            String tag = this.f94979e;
            if (p8Var != null) {
                int i18 = this.f94980f;
                int i19 = this.f94981g;
                kotlin.jvm.internal.o.d(stringExtra);
                boolean zV = p8Var.v(stringExtra);
                kotlinx.coroutines.x0 x0Var = p8Var.f95655f;
                if (zV) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "remove origin tag = " + tag + ", because rename changeName = " + stringExtra, null);
                    kotlin.jvm.internal.o.d(tag);
                    kotlinx.coroutines.l.d(x0Var, null, null, new k8(p8Var, tag, null), 3, null);
                } else {
                    kotlin.jvm.internal.o.d(tag);
                    kotlinx.coroutines.l.d(x0Var, null, null, new z7(tag, stringExtra, p8Var, i19, i18, null), 3, null);
                }
            }
            kotlin.jvm.internal.o.f(tag, "$tag");
            kotlin.jvm.internal.o.d(stringExtra);
            FavTopTagPanel favTopTagPanel = q7Var.f95680g;
            favTopTagPanel.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopTagPanel", "[notifyFavTagChange] fav tag change listener call, origin name = " + tag + ", new name = " + stringExtra, null);
            Iterator it = favTopTagPanel.M.iterator();
            while (it.hasNext()) {
                a12.e0 e0Var = (a12.e0) it.next();
                if (kotlin.jvm.internal.o.b(e0Var.f444a, tag)) {
                    Object obj = favTopTagPanel.N.get(e0Var);
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) obj;
                    ((TextView) viewGroup.findViewById(R.id.dvf)).setText(stringExtra);
                    favTopTagPanel.w(viewGroup);
                }
            }
        }
    }
}
