package com.tencent.mm.plugin.finder.account.component;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.viewmodel.component.c20;
import com.tencent.mm.plugin.finder.viewmodel.component.t40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import dz0.na;
import java.util.ArrayList;
import java.util.List;
import pp2.q9;
import pp2.s4;
import wq4.xb5;

/* loaded from: classes2.dex */
public final class l extends UIComponent implements s4 {

    /* renamed from: d, reason: collision with root package name */
    public View f96001d;

    /* renamed from: e, reason: collision with root package name */
    public FinderAccountSwitchDrawer f96002e;

    /* renamed from: f, reason: collision with root package name */
    public List f96003f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f96004g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f96005h;

    /* renamed from: i, reason: collision with root package name */
    public final g f96006i;

    /* renamed from: m, reason: collision with root package name */
    public xb5 f96007m;

    /* renamed from: n, reason: collision with root package name */
    public String f96008n;

    /* renamed from: o, reason: collision with root package name */
    public int f96009o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f96010p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f96011q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96006i = new g();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B3(wq4.ic2 r26) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.account.component.l.B3(wq4.ic2):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("FinderAccountSwitchUIC", "onActivityResult, requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i16 == 702) {
            if (i17 == -1) {
                ((j0) ((na) n0.c(na.class))).Ra(getActivity(), intent, 11103);
                return;
            }
            return;
        }
        if (i16 == 11103 || i16 == 11104) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            t40 t40Var = (t40) ((q9) z.f207384a.a(activity).c(q9.class));
            d05.e.launchUI$default(t40Var, null, null, new c20(t40Var, null), 3, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f96001d = findViewById(R.id.e7x);
        TextView textView = (TextView) findViewById(R.id.e7z);
        oj.p0(textView != null ? textView.getPaint() : null);
        View view = this.f96001d;
        if (view != null) {
            view.setOnClickListener(new j(this));
        }
        B3(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (getActivity().isFinishing()) {
            k12.b.f285577e.l0("", "selfCenterClear");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f96006i = new g();
    }
}
