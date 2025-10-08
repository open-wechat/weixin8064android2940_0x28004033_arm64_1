package com.tencent.mm.plugin.traceroute.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class NetworkDiagnoseReportUI extends MMActivity {

    /* renamed from: m, reason: collision with root package name */
    public static String f165328m;

    /* renamed from: e, reason: collision with root package name */
    public Button f165329e;

    /* renamed from: f, reason: collision with root package name */
    public Button f165330f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f165331g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f165332h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f165333i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c7k;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        this.f165331g = (ImageView) findViewById(R.id.lz9);
        this.f165332h = (TextView) findViewById(R.id.lzb);
        this.f165333i = (TextView) findViewById(R.id.lza);
        if (getIntent().getBooleanExtra("diagnose_result", false)) {
            this.f165331g.setImageResource(R.drawable.bkk);
            this.f165332h.setText(getString(R.string.k47));
            this.f165333i.setVisibility(0);
            addTextOptionMenu(0, getString(R.string.bpe), new m(this));
            return;
        }
        setBackBtn(new n(this));
        f165328m = getIntent().getStringExtra("diagnose_log_file_path");
        this.f165331g.setImageResource(R.drawable.bkj);
        this.f165332h.setText(getString(R.string.k46));
        String str = f165328m;
        if (str == null || w6.l(str) <= 0) {
            return;
        }
        ((TextView) findViewById(R.id.lz_)).setText(getString(R.string.i1y, f165328m.replace("mnt/", "")));
        View viewFindViewById = findViewById(R.id.lz_);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.mlp);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Button button = (Button) findViewById(R.id.mly);
        this.f165329e = button;
        button.setVisibility(0);
        this.f165329e.setOnClickListener(new o(this));
        Button button2 = (Button) findViewById(R.id.p1l);
        this.f165330f = button2;
        button2.setVisibility(0);
        this.f165330f.setOnClickListener(new p(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }
}
