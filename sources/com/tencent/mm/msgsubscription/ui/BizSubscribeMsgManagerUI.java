package com.tencent.mm.msgsubscription.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qw0.a;
import qw0.d;
import rg0.a2;
import uw0.f;
import uw0.g;
import uw0.h;
import uw0.j;
import uw0.k;

@a2
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/msgsubscription/ui/BizSubscribeMsgManagerUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lqw0/d;", "<init>", "()V", "uw0/g", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class BizSubscribeMsgManagerUI extends MMSecDataActivity implements d {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f67729o = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f67730e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f67731f = "";

    /* renamed from: g, reason: collision with root package name */
    public f f67732g;

    /* renamed from: h, reason: collision with root package name */
    public MMSwitchBtn f67733h;

    /* renamed from: i, reason: collision with root package name */
    public a f67734i;

    /* renamed from: m, reason: collision with root package name */
    public MaxRecyclerView f67735m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f67736n;

    public final void L6(boolean z16) {
        f fVar = this.f67732g;
        boolean z17 = (fVar != null ? fVar.getItemCount() : 0) > 0;
        MaxRecyclerView maxRecyclerView = this.f67735m;
        if (maxRecyclerView == null) {
            o.o("subscribeMsgList");
            throw null;
        }
        maxRecyclerView.setVisibility((z17 && z16) ? 0 : 8);
        TextView textView = (TextView) findViewById(R.id.nrf);
        if (!z17 || z16) {
            textView.setVisibility(8);
        } else {
            String string = getString(R.string.ake);
            o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.f67731f}, 1));
            o.f(str, "format(...)");
            textView.setText(str);
            textView.setVisibility(0);
        }
        f fVar2 = this.f67732g;
        if (fVar2 != null) {
            fVar2.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        a aVar = this.f67734i;
        if (aVar != null) {
            aVar.g(this);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44329l2;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("key_biz_presenter_class");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.length() == 0) {
            throw new Exception("Presenter ClassName is empty");
        }
        try {
            a aVar = (a) Class.forName(stringExtra).newInstance();
            this.f67734i = aVar;
            if (aVar != null) {
                aVar.f340553a = this;
            }
            if (aVar != null) {
                aVar.d(this);
            }
            setMMTitle(R.string.akf);
            a aVar2 = this.f67734i;
            this.f67732g = aVar2 != null ? aVar2.c(this) : null;
            View viewFindViewById = findViewById(R.id.iiv);
            o.f(viewFindViewById, "findViewById(...)");
            this.f67736n = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = findViewById(R.id.nra);
            o.f(viewFindViewById2, "findViewById(...)");
            MaxRecyclerView maxRecyclerView = (MaxRecyclerView) viewFindViewById2;
            this.f67735m = maxRecyclerView;
            maxRecyclerView.setAdapter(this.f67732g);
            MaxRecyclerView maxRecyclerView2 = this.f67735m;
            if (maxRecyclerView2 == null) {
                o.o("subscribeMsgList");
                throw null;
            }
            maxRecyclerView2.setLayoutManager(new LinearLayoutManager(this, 1, false));
            View viewFindViewById3 = findViewById(R.id.nrd);
            o.e(viewFindViewById3, "null cannot be cast to non-null type com.tencent.mm.ui.widget.MMSwitchBtn");
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById3;
            this.f67733h = mMSwitchBtn;
            mMSwitchBtn.setSwitchListener(new h(this));
            LinearLayout linearLayout = this.f67736n;
            if (linearLayout == null) {
                o.o("ll");
                throw null;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(getResources().getString(R.string.aki));
            sb6.append(',');
            MMSwitchBtn mMSwitchBtn2 = this.f67733h;
            sb6.append((Object) (mMSwitchBtn2 != null ? mMSwitchBtn2.getContentDescription() : null));
            linearLayout.setContentDescription(sb6.toString());
            MMSwitchBtn mMSwitchBtn3 = this.f67733h;
            if (mMSwitchBtn3 != null) {
                mMSwitchBtn3.setFocusable(false);
            }
            String stringExtra2 = getIntent().getStringExtra("key_biz_username");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.f67730e = stringExtra2;
            String stringExtra3 = getIntent().getStringExtra("key_biz_nickname");
            String str = stringExtra3 != null ? stringExtra3 : "";
            this.f67731f = str;
            f fVar = this.f67732g;
            if (fVar != null) {
                fVar.f376311i = str;
            }
            String str2 = this.f67730e;
            a aVar3 = this.f67734i;
            if (aVar3 != null) {
                aVar3.a(str2, new j(this));
            }
            setBackBtn(new k(this));
        } catch (Exception e16) {
            throw new Exception("create presenter instance fail!", e16);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        a aVar = this.f67734i;
        super.onDestroy();
        m2.j("MicroMsg.BizSubscribeMsgManagerUI", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        a aVar = this.f67734i;
        if (aVar != null) {
            aVar.e(this);
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        a aVar = this.f67734i;
        if (aVar != null) {
            aVar.f(this);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(g.class);
    }
}
