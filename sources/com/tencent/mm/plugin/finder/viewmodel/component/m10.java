package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class m10 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.xh f127064d;

    /* renamed from: e, reason: collision with root package name */
    public BaseFinderFeed f127065e;

    /* renamed from: f, reason: collision with root package name */
    public int f127066f;

    /* renamed from: g, reason: collision with root package name */
    public c75.s0 f127067g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.j8 f127068h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer[] f127069i;

    /* renamed from: m, reason: collision with root package name */
    public final t42.j8 f127070m;

    /* renamed from: n, reason: collision with root package name */
    public final tw4.t4 f127071n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m10(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127069i = new Integer[]{108};
        this.f127070m = new t42.j8();
        this.f127071n = new a10(this);
    }

    public static final void B3(m10 m10Var, tw4.g4 g4Var) {
        List list;
        BaseFinderFeed baseFinderFeed = m10Var.f127065e;
        if (!(baseFinderFeed != null && baseFinderFeed.w0()) || g4Var == null || (list = g4Var.f367632d) == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            MenuItem menuItem = (MenuItem) it.next();
            if (!ph5.z.E(m10Var.f127069i, Integer.valueOf(menuItem.getItemId()))) {
                tw4.h4 h4Var = menuItem instanceof tw4.h4 ? (tw4.h4) menuItem : null;
                if (h4Var != null) {
                    h4Var.f367662r = true;
                }
            }
        }
    }

    public static final void C3(m10 m10Var, AppCompatActivity appCompatActivity, BaseFinderFeed baseFinderFeed, boolean z16, pp2.xa xaVar) {
        m10Var.getClass();
        boolean z17 = !j42.i0.f(baseFinderFeed.getFeedObject().getFeedObject());
        if (z16) {
            String string = appCompatActivity.getResources().getString(R.string.ne9);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = appCompatActivity.getResources().getString(R.string.ne8);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            m10Var.D3(appCompatActivity, string, string2, appCompatActivity.getResources().getColor(R.color.Red_100), new h10(baseFinderFeed, z16, xaVar));
            return;
        }
        if (z17) {
            String string3 = appCompatActivity.getResources().getString(R.string.npr);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = appCompatActivity.getResources().getString(R.string.npq);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            m10Var.D3(appCompatActivity, string3, string4, appCompatActivity.getResources().getColor(R.color.BW_0_Alpha_0_9), new i10(baseFinderFeed, z16, xaVar));
            return;
        }
        String string5 = appCompatActivity.getResources().getString(R.string.nps);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        String string6 = appCompatActivity.getResources().getString(R.string.npp);
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        m10Var.D3(appCompatActivity, string5, string6, appCompatActivity.getResources().getColor(R.color.BW_0_Alpha_0_9), new j10(baseFinderFeed, z16, xaVar));
    }

    public final void D3(AppCompatActivity appCompatActivity, String str, String str2, int i16, di5.a aVar) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) appCompatActivity, 1, true);
        View viewInflate = com.tencent.mm.ui.ad.b(appCompatActivity).inflate(R.layout.f44886ag3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.f43513ob5)).setText(str);
        i1Var.r(viewInflate, false);
        i1Var.f198461i = new k10(i16, str2);
        i1Var.f198469q = new l10(aVar);
        i1Var.u();
    }
}
