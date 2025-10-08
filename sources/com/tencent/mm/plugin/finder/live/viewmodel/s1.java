package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.d12;

/* loaded from: classes7.dex */
public final class s1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final AppCompatActivity f110921d;

    /* renamed from: e */
    public final int f110922e;

    /* renamed from: f */
    public final int f110923f;

    /* renamed from: g */
    public final float f110924g;

    /* renamed from: h */
    public LinearLayout f110925h;

    /* renamed from: i */
    public RecyclerView f110926i;

    /* renamed from: m */
    public EditText f110927m;

    /* renamed from: n */
    public g32.c5 f110928n;

    /* renamed from: o */
    public final ArrayList f110929o;

    /* renamed from: p */
    public final od2.c f110930p;

    /* renamed from: q */
    public e2 f110931q;

    public s1(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110921d = activity;
        this.f110922e = (int) activity.getResources().getDimension(R.dimen.cn);
        this.f110923f = (int) activity.getResources().getDimension(R.dimen.cs);
        this.f110924g = activity.getResources().getDimension(R.dimen.d9);
        this.f110929o = new ArrayList();
        this.f110930p = new od2.c();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        d12 d12Var;
        rg0.j1.d().s(4140, this);
        ArrayList arrayList = this.f110929o;
        if (i16 == 0 && i17 == 0) {
            g32.c5 c5Var = n1Var instanceof g32.c5 ? (g32.c5) n1Var : null;
            if (c5Var != null && (d12Var = c5Var.f235395i) != null) {
                arrayList.clear();
                arrayList.addAll(d12Var.getList(1));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveRecentPlayUIC", "recentPlayList.size:" + arrayList.size(), null);
        ah0.v.V(new r1(this));
    }
}
