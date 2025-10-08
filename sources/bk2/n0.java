package bk2;

import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import qb2.nc;
import tw4.h4;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f16743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f16744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f16745f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MenuItem f16746g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var, FinderObject finderObject, MenuItem menuItem) {
        super(1);
        this.f16743d = context;
        this.f16744e = i1Var;
        this.f16745f = finderObject;
        this.f16746g = menuItem;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        m2.j("FinderLiveUtil", "onClick onMenuItemSelect", null);
        Context context = this.f16743d;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            FinderItem finderItemA = FinderItem.Companion.a(this.f16745f, 16384);
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            finderItemA.setEcSource(v0Var != null ? v0Var.S2 : null);
            pa paVar = (pa) bv4.n0.c(pa.class);
            MenuItem menuItem = this.f16746g;
            kotlin.jvm.internal.o.d(menuItem);
            ((d2) paVar).Mc(appCompatActivity, userName, (h4) menuItem, finderItemA, m0.f16739d);
        }
        this.f16744e.t();
        return oh5.f0.f319900a;
    }
}
