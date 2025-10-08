package com.tencent.mm.feature.forward.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.ListAdapter;
import ao1.e;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import lb3.a;
import m10.k;
import m10.l;
import nt0.s1;
import nt0.t1;
import nt0.x1;
import p53.u0;
import p55.j;
import r53.i3;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/feature/forward/ui/PreviewProfileUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "m10/j", "feature-forward_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class PreviewProfileUI extends BaseMvvmActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ea8;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        j bounceView;
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35332c));
        BaseMvvmActivity baseMvvmActivityA = a.a(this);
        if (baseMvvmActivityA != null && (bounceView = baseMvvmActivityA.getBounceView()) != null) {
            bounceView.setEnd2StartBgColorByNavigationBar(getActionbarColor());
        }
        setNavigationbarColor(getActionbarColor());
        setBackBtn(new k(this));
        h0 h0Var = new h0();
        h0Var.f292782d = getIntent().getStringExtra("Chat_User");
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n((String) h0Var.f292782d, true);
        e eVar = (e) n0.c(e.class);
        String strH1 = d3VarN.h1();
        ((t1) eVar).getClass();
        setMMTitle(((o53.a) ((u0) n0.c(u0.class))).aa(d3VarN) + getContext().getString(R.string.n6d, Integer.valueOf(s1.o(strH1))));
        ArrayList arrayList = new ArrayList();
        e eVar2 = (e) n0.c(e.class);
        String str = (String) h0Var.f292782d;
        ((t1) eVar2).getClass();
        List<String> listM = s1.m(str);
        if (listM == null) {
            return;
        }
        for (String str2 : listM) {
            u0 u0Var = (u0) n0.c(u0.class);
            String str3 = (String) h0Var.f292782d;
            ((o53.a) u0Var).getClass();
            arrayList.add(x1.d(str2, str3));
        }
        GridView gridView = (GridView) findViewById(R.id.bgk);
        gridView.setAdapter((ListAdapter) new m10.j(this, listM, arrayList));
        gridView.setSelector(new ColorDrawable(getContext().getResources().getColor(R.color.a9e)));
        gridView.setOnItemClickListener(new l(listM, h0Var, this));
    }
}
