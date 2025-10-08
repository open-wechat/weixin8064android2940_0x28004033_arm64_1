package com.tencent.mm.plugin.lite.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.MMActivity;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* loaded from: classes6.dex */
public class WxaLiteAppListUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final Map f135690n = new c1();

    /* renamed from: e, reason: collision with root package name */
    public ListView f135691e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f135692f;

    /* renamed from: g, reason: collision with root package name */
    public o1 f135693g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f135694h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f135695i;

    /* renamed from: m, reason: collision with root package name */
    public WxaLiteAppView f135696m;

    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            if (rVar != null) {
                rVar.a(null);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bpz;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        super.onCreate(bundle);
        com.tencent.mm.plugin.lite.p.f135520a.b(7, new WxaLiteAppStartReport());
        ((my2.v) ((y20.r) bv4.n0.c(y20.r.class))).ga(new y20.n("wxalitec8a16f9bf80f65dffb97cdf7760c1142", FlattProperty.PROC_MM, null), new d1(this));
        this.f135695i = (LinearLayout) findViewById(R.id.q1r);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        WxaLiteAppView wxaLiteAppView = new WxaLiteAppView(this);
        wxaLiteAppView.f27581y = true;
        wxaLiteAppView.f27582z = true;
        wxaLiteAppView.f135724x0 = null;
        wxaLiteAppView.f135723p0 = null;
        this.f135696m = wxaLiteAppView;
        this.f135695i.addView(wxaLiteAppView, 3);
        ((Button) findViewById(R.id.pua)).setOnClickListener(new f1(this));
        this.f135694h = (TextView) findViewById(R.id.afe);
        com.tencent.mm.plugin.lite.w.initLib();
        String baseLibMajorVersion = LiteAppCenter.getBaseLibMajorVersion();
        this.f135694h.setText("\u57fa\u7840\u5e93\u5217\u8868  \u5f53\u524d\u57fa\u7840\u5e93\u5927\u7248\u672c\uff1a" + baseLibMajorVersion);
        ((TextView) findViewById(R.id.f39810vv)).setText("App\u5217\u8868");
        this.f135691e = (ListView) findViewById(R.id.aff);
        this.f135691e.setAdapter((ListAdapter) new m1(this, this));
        nr2.y.f313530d.a().f313533b.b("http://wxsnsdy.tc.qq.com/105/20210/snsdyvideodownload?filekey=30280201010421301f0201690402534804102ca905ce620b1241b726bc41dcff44e00204012882540400&bizid=1023&hy=SH&fileparam=302c020101042530230204136ffd93020457e3c4ff02024ef202031e8d7f02030f42400204045a320a0201000400", 80);
        this.f135692f = (ListView) findViewById(R.id.f39811vw);
        o1 o1Var = new o1(this, this);
        this.f135693g = o1Var;
        this.f135692f.setAdapter((ListAdapter) o1Var);
        this.f135692f.setOnItemClickListener(new k1(this));
        this.f135692f.setOnItemLongClickListener(new l1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.plugin.lite.w.initLib();
        String baseLibMajorVersion = LiteAppCenter.getBaseLibMajorVersion();
        this.f135694h.setText("\u57fa\u7840\u5e93\u5217\u8868  \u5f53\u524d\u57fa\u7840\u5e93\u5927\u7248\u672c\uff1a" + baseLibMajorVersion);
        this.f135693g.notifyDataSetChanged();
    }
}
