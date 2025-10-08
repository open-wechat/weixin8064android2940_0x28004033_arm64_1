package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.qq2;
import wq4.rq2;
import wq4.sq2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderTeenModeTipsUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes.dex */
public final class FinderTeenModeTipsUI extends MMFinderUI {

    /* renamed from: q, reason: collision with root package name */
    public boolean f103815q;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 268;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b_0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.o0m);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new xj(this));
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(viewFindViewById, "teen_mode_set_url");
            ((kq1.a) aVar.ae(viewFindViewById, 8, 25496)).da(viewFindViewById, new yj(this));
        }
        TextView textView = (TextView) findViewById(R.id.o0o);
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        getController().W0(this, getResources().getColor(R.color.aaw));
        this.f103815q = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da();
        View viewFindViewById2 = findViewById(R.id.backBtn);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new zj(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        String string;
        String string2;
        String string3;
        String string4;
        super.onResume();
        d05.u uVar = d05.u.f207372a;
        qq2 qq2VarB3 = ((FinderTeenModeLimitVM) ((yp2.c) uVar.e(pp2.f5.class).c(yp2.c.class))).B3();
        int iC3 = ((FinderTeenModeLimitVM) uVar.e(pp2.f5.class).a(FinderTeenModeLimitVM.class)).C3();
        if (iC3 < 0) {
            iC3 = 10;
        }
        TextView textView = (TextView) findViewById(R.id.o0n);
        if (textView != null) {
            if (qq2VarB3.getList(2).size() == 0) {
                textView.setText(R.string.f7i);
            } else {
                ArrayList<sq2> arrayList = new ArrayList();
                LinkedList<rq2> list = qq2VarB3.getList(2);
                kotlin.jvm.internal.o.f(list, "getVisible_info(...)");
                for (rq2 rq2Var : list) {
                    if (iC3 >= rq2Var.getInteger(0) && iC3 <= rq2Var.getInteger(1)) {
                        arrayList.addAll(rq2Var.getList(2));
                    }
                }
                if (arrayList.isEmpty()) {
                    LinkedList list2 = qq2VarB3.getList(2);
                    kotlin.jvm.internal.o.f(list2, "getVisible_info(...)");
                    rq2 rq2Var2 = (rq2) ph5.n0.X(list2);
                    if (rq2Var2 != null) {
                        arrayList.addAll(rq2Var2.getList(2));
                    }
                }
                String str = "";
                if (qq2VarB3.getLong(3) == 0) {
                    Object[] objArr = new Object[2];
                    sq2 sq2Var = (sq2) ph5.n0.X(arrayList);
                    if (sq2Var != null && (string4 = sq2Var.getString(1)) != null) {
                        str = string4;
                    }
                    objArr[0] = str;
                    objArr[1] = Integer.valueOf(arrayList.size());
                    textView.setText(getString(R.string.f7h, objArr));
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (sq2 sq2Var2 : arrayList) {
                        if ((qq2VarB3.getLong(3) & sq2Var2.getLong(0)) > 0) {
                            arrayList2.add(sq2Var2);
                        }
                    }
                    if (arrayList2.size() == 1) {
                        Object[] objArr2 = new Object[1];
                        sq2 sq2Var3 = (sq2) ph5.n0.X(arrayList2);
                        if (sq2Var3 != null && (string3 = sq2Var3.getString(1)) != null) {
                            str = string3;
                        }
                        objArr2[0] = str;
                        string = getString(R.string.f7j, objArr2);
                    } else if (arrayList2.size() > 1) {
                        Object[] objArr3 = new Object[2];
                        sq2 sq2Var4 = (sq2) ph5.n0.X(arrayList2);
                        if (sq2Var4 != null && (string2 = sq2Var4.getString(1)) != null) {
                            str = string2;
                        }
                        objArr3[0] = str;
                        objArr3[1] = Integer.valueOf(arrayList2.size());
                        string = getString(R.string.f7h, objArr3);
                    } else {
                        string = getString(R.string.f7i);
                    }
                    textView.setText(string);
                }
            }
        }
        if (this.f103815q || !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderTeenModeTipsUI", "onResume: isTeenModeAndViewNothing finish, isInFinderTask=" + ((com.tencent.mm.plugin.finder.service.l3) bv4.n0.c(com.tencent.mm.plugin.finder.service.l3.class)).ga(this), null);
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.putExtra("preferred_tab", 2);
        oq4.l.u(this, ".ui.LauncherUI", intent, null);
        ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ma(true);
        tw4.u7.makeText(this, R.string.f7t, 0).show();
    }
}
