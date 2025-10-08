package com.tencent.mm.plugin.profile.ui.newbizinfo.auth;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.MMActivity;
import dg3.c;
import dg3.e;
import dg3.e0;
import dg3.f0;
import dg3.g0;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pb3.n0;
import pb3.t0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoRecordingUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "dg3/d0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class NewBizInfoRecordingUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f145137e;

    /* renamed from: f, reason: collision with root package name */
    public MvvmList f145138f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a1t;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.an6);
        hideActionbarLine();
        setBackBtn(new e0(this));
        setActionbarColor(getResources().getColor(R.color.f35332c));
        String stringExtra = getIntent().getStringExtra("Contact_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f145137e = stringExtra;
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.aor);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.aoq);
        TextView textView = (TextView) findViewById(R.id.awy);
        String str = this.f145137e;
        if (str == null) {
            o.o(d4.COL_USERNAME);
            throw null;
        }
        c cVar = new c(str);
        n0 n0Var = new n0();
        n0Var.f326459a = true;
        MvvmList mvvmList = new MvvmList(cVar, n0Var, this, null, null, 24, null);
        this.f145138f = mvvmList;
        recyclerView.setAdapter(new t0(mvvmList, new s() { // from class: com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoRecordingUI$buildItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return type == 1 ? new e() : new g0();
            }
        }, false));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        MvvmList mvvmList2 = this.f145138f;
        if (mvvmList2 != null) {
            mvvmList2.f143245u.observe(this, new f0(this, recyclerView, textView, progressBar));
        } else {
            o.o("liveList");
            throw null;
        }
    }
}
