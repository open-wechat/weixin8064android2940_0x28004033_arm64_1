package com.tencent.mm.ui;

import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/TipUseDuplicateGroupUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TipUseDuplicateGroupUI extends BaseMvvmActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e_u;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(getIntent().getStringExtra("titile"));
        setActionbarColor(getResources().getColor(R.color.f35332c));
        setBackBtn(new cj(this), R.raw.xmark_regular);
        final List stringArrayListExtra = getIntent().getStringArrayListExtra("list_attr");
        final List list = ph5.p0.f327427d;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = list;
        }
        List stringArrayListExtra2 = getIntent().getStringArrayListExtra("chatroommemberlist");
        if (stringArrayListExtra2 != null) {
            list = stringArrayListExtra2;
        }
        final String stringExtra = getIntent().getStringExtra("create_group_session_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TipUseDuplicateGroupUI", "groups: " + stringArrayListExtra.size() + " memberList: " + list.size() + " sessionId: " + stringExtra, null);
        ah0.v.J(null, new dj(stringArrayListExtra, list, stringExtra));
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.stz);
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(stringArrayListExtra, 10));
        int i16 = 0;
        for (Object obj : stringArrayListExtra) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str = (String) obj;
            kotlin.jvm.internal.o.d(str);
            arrayList2.add(new vi(str, i16, stringArrayListExtra.size()));
            i16 = i17;
        }
        arrayList.addAll(arrayList2);
        wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.ui.TipUseDuplicateGroupUI$onCreate$adapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                bj bjVar = new bj();
                bjVar.f186384e = new hj(this.this$0, stringExtra, stringArrayListExtra, list);
                return bjVar;
            }
        }, arrayList, false));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.spe);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new fj(list, arrayList, stringExtra, this));
        }
    }
}
