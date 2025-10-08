package com.tencent.mm.ui.matrix;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.matrix.resource.watcher.f;
import com.tencent.matrix.resource.x;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.matrix.ManualDumpActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import di.b;
import ie0.a;
import java.util.ArrayList;
import pg.d;
import rd5.t0;
import t15.g;
import tw4.e1;
import u15.o;
import vs4.c;

/* loaded from: classes11.dex */
public class ManualDumpActivity extends MatrixBaseLeakResultUI implements View.OnLongClickListener {

    /* renamed from: t */
    public static final /* synthetic */ int f195959t = 0;

    /* renamed from: h */
    public String f195960h;

    /* renamed from: i */
    public String f195961i;

    /* renamed from: m */
    public String f195962m;

    /* renamed from: n */
    public TextView f195963n;

    /* renamed from: o */
    public TextView f195964o;

    /* renamed from: p */
    public TextView f195965p;

    /* renamed from: q */
    public TextView f195966q;

    /* renamed from: r */
    public Button f195967r;

    /* renamed from: s */
    public g f195968s = g.f360263d;

    public int getLayoutId() {
        return R.layout.bwx;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void mute(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = (x) d.d().a(x.class);
        if (xVar == null) {
            a.h(this, "com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f fVar = xVar.f34414i;
        if (fVar == null) {
            a.h(this, "com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!(fVar.f34400l instanceof ji.f)) {
            a.h(this, "com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = z.f182616a;
        o oVar = o.f368986d;
        String activityName = getIntent().getStringExtra(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        oVar.getClass();
        kotlin.jvm.internal.o.g(activityName, "activityName");
        m2.j("MicroMsg.MatrixResPluginManualDu", "mute " + activityName + " for 1d", null);
        o.f368987e.y(activityName, -System.currentTimeMillis());
        co.a.makeText((Context) this, (CharSequence) "\u5f53\u524d Activity \u5728 1 \u5929\u5185\u4e0d\u518d\u63d0\u9192", 0).show();
        if (this.f195968s == g.f360263d) {
            this.f195968s = g.f360265f;
        }
        a.h(this, "com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = z.f182616a;
        setMMTitle(c.a() ? "Activity Leak(coolassist)" : "Activity Leak");
        this.f195963n = (TextView) findViewById(R.id.hzq);
        TextView textView = (TextView) findViewById(R.id.hzo);
        this.f195965p = (TextView) findViewById(R.id.h53);
        this.f195964o = (TextView) findViewById(R.id.hzp);
        this.f195966q = (TextView) findViewById(R.id.hzr);
        textView.setOnLongClickListener(this);
        this.f195965p.setOnLongClickListener(this);
        this.f195964o.setOnLongClickListener(this);
        this.f195967r = (Button) findViewById(R.id.hzn);
        this.f195961i = getIntent().getStringExtra(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        this.f195960h = getIntent().getStringExtra("ref_key");
        this.f195962m = getIntent().getStringExtra("leak_process");
        textView.setText(this.f195961i);
        if (((x) d.d().a(x.class)) != null) {
            this.f195966q.setText("\u53cd\u9988\u63d0\u4f9b\u3010\u622a\u56fe\u3011\u3010Reference \u6587\u672c\u3011\u3010uin/\u5fae\u4fe1\u53f7\u3011\n\nbuild=" + z.f182616a + "\nrev=" + z.f182620e);
        }
        if (getIntent().getBooleanExtra("issue_tapd", false)) {
            this.f195963n.setVisibility(0);
            this.f195967r.setVisibility(0);
            this.f195967r.setOnLongClickListener(new View.OnLongClickListener() { // from class: t15.a$$a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i16 = ManualDumpActivity.f195959t;
                    ManualDumpActivity manualDumpActivity = this.f360239d;
                    manualDumpActivity.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    a.b("com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", manualDumpActivity, array);
                    manualDumpActivity.mute(view);
                    a.i(false, manualDumpActivity, "com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                    return false;
                }
            });
        }
        m2.j("MicroMsg.ManualDumpActivity", "onCreate:mLeakedActivity:%s, mRefString:%s, mLeakProcess:%s", this.f195961i, this.f195960h, this.f195962m);
        String stringExtra = getIntent().getStringExtra("hprof_path");
        String stringExtra2 = getIntent().getStringExtra("leak_detail");
        x xVar = (x) d.d().a(x.class);
        if (xVar == null) {
            m2.e("MicroMsg.ManualDumpActivity", "plugin == null", null);
            co.a.makeText((Context) this, (CharSequence) "plugin == null", 0).show();
            return;
        }
        if (xVar.f34414i == null) {
            m2.e("MicroMsg.ManualDumpActivity", "watcher == null", null);
            co.a.makeText((Context) this, (CharSequence) "watcher == null", 0).show();
            return;
        }
        b bVar = xVar.f34413h.f211613b;
        if (bVar != b.MANUAL_DUMP && bVar != b.MANUAL_DUMP_LAZY_ANALYSE) {
            m2.e("MicroMsg.ManualDumpActivity", "current dump mode [%s] is not MANUAL_DUMP", bVar.name());
            co.a.makeText((Context) this, (CharSequence) ("current dump mode [" + bVar.name() + "] is not MANUAL_DUMP, pls confirm that you are in the debug/coolassist env."), 1).show();
            return;
        }
        if (stringExtra == null) {
            m2.e("MicroMsg.ManualDumpActivity", "analyze failed", null);
            co.a.makeText((Context) this, (CharSequence) "analyze failed", 0).show();
            return;
        }
        m2.j("MicroMsg.ManualDumpActivity", "dump success! leak process = %s, leak activity = %s, leak instance = %s", this.f195962m, this.f195961i, this.f195960h);
        m2.j("MicroMsg.ManualDumpActivity", "dump success! hprof = %s", stringExtra);
        m2.j("MicroMsg.ManualDumpActivity", "dump success! refChain = %s", stringExtra2);
        this.f195965p.setText(stringExtra);
        this.f195964o.setText(stringExtra2 == null ? "reference is null, pls pull hprof." : stringExtra2.replace(";", ";\n"));
    }

    public void onDestroy() {
        super.onDestroy();
        g gVar = this.f195968s;
        ql3.f.INSTANCE.c(18573, gVar.h(), String.valueOf(gVar.i()), "0", 18, 0, z.f182616a, z.f182620e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view instanceof TextView) {
            b0.e(((TextView) view).getText().toString());
            e1.S(this, getString(R.string.st));
        }
        a.i(true, this, "com/tencent/mm/ui/matrix/ManualDumpActivity", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*com.tencent.mm.ui.vas.VASActivity*/.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void share(View view) {
        r3 r3VarG = r3.g(this, "compressing...", false, 0, null);
        ((t0) t0.f344539d).q(new t15.c(this, r3VarG), "MicroMsg.ManualDumpActivity");
        if (this.f195968s == g.f360263d) {
            this.f195968s = g.f360264e;
        }
    }
}
