package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import dz0.qa;
import java.util.ArrayList;
import wq4.nv1;
import wq4.rk4;

/* loaded from: classes3.dex */
public final class n3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final String f117774d;

    /* renamed from: e */
    public final boolean f117775e;

    /* renamed from: f */
    public final Context f117776f;

    /* renamed from: g */
    public boolean f117777g;

    /* renamed from: h */
    public final /* synthetic */ b4 f117778h;

    public n3(b4 b4Var, String username, boolean z16, Context context, boolean z17, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        z18 = (i16 & 16) != 0 ? false : z18;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(context, "context");
        this.f117778h = b4Var;
        this.f117774d = username;
        this.f117775e = z16;
        this.f117776f = context;
        this.f117777g = z18;
    }

    public static final void v(kotlin.jvm.internal.c0 c0Var, n3 n3Var, b4 b4Var, w2 w2Var, int i16) {
        int i17 = !c0Var.f292771d ? 1 : 2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", "CgiFinderAudienceReserveLiveNotification do op=" + i17, null);
        qp2.j jVarMa = ((f12.a1) ((qa) bv4.n0.c(qa.class))).ma(n3Var.f117774d, 2, i17, null, 0, 0L);
        Context context = n3Var.f117776f;
        jVarMa.q(context, context.getResources().getString(R.string.f9y), 500L);
        jVarMa.j().K(new k3(b4Var, i17, n3Var, w2Var, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f117778h.f117641n).size() + (w() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return (w() && i16 == 0) ? 0 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:268:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x03ca  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r57, int r58) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.widget.n3.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f117776f).inflate(R.layout.b6v, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new w2(this, viewInflate);
    }

    public final boolean w() {
        rk4 rk4Var;
        if (this.f117777g) {
            return false;
        }
        b4 b4Var = this.f117778h;
        boolean z16 = this.f117775e;
        if (z16) {
            nv1 nv1Var = b4Var.f117646s;
            if ((nv1Var != null ? nv1Var.getInteger(0) : 0) > 0) {
                return true;
            }
        }
        if (!z16) {
            nv1 nv1Var2 = b4Var.f117646s;
            if ((nv1Var2 == null || (rk4Var = (rk4) nv1Var2.getCustom(1)) == null) ? false : rk4Var.getBoolean(0)) {
                return true;
            }
        }
        return false;
    }

    public final void x(w2 w2Var, int i16) {
        rk4 rk4Var;
        rk4 rk4Var2;
        String string = null;
        string = null;
        boolean z16 = false;
        b4 b4Var = this.f117778h;
        boolean z17 = this.f117775e;
        if (z17) {
            nv1 nv1Var = b4Var.f117646s;
            w2Var.f117930u.setText(this.f117776f.getResources().getString(R.string.nre, nv1Var != null ? Integer.valueOf(nv1Var.getInteger(0)) : null));
        } else {
            TextView textView = w2Var.f117930u;
            nv1 nv1Var2 = b4Var.f117646s;
            if (nv1Var2 != null && (rk4Var = (rk4) nv1Var2.getCustom(1)) != null) {
                string = rk4Var.getString(1);
            }
            textView.setText(string);
        }
        w2Var.f117931v.setVisibility((w() && i16 == 0 && !z17) ? 0 : 8);
        nv1 nv1Var3 = b4Var.f117646s;
        if (nv1Var3 != null && (rk4Var2 = (rk4) nv1Var3.getCustom(1)) != null) {
            z16 = rk4Var2.getBoolean(2);
        }
        TextView textView2 = w2Var.f117931v;
        if (z16) {
            textView2.setText(R.string.nf0);
        } else {
            textView2.setText(R.string.ney);
        }
    }
}
