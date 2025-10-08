package com.tencent.matrix.batterycanary.stats.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ch.d;
import ch.e;
import ch.f;
import ch.t;
import ch.w;
import ch.y;
import com.tencent.matrix.batterycanary.stats.k;
import com.tencent.mm.R;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes11.dex */
public class BatteryStatsActivity extends AppCompatActivity {

    /* renamed from: e */
    public y f34035e;

    /* renamed from: f */
    public f f34036f;

    /* renamed from: g */
    public boolean f34037g;

    public static void F6(BatteryStatsActivity batteryStatsActivity, int i16) {
        f fVarA = batteryStatsActivity.f34035e.a(i16);
        if (fVarA != null) {
            f fVar = batteryStatsActivity.f34036f;
            if (fVar == null || fVar != fVarA) {
                batteryStatsActivity.f34036f = fVarA;
                View viewFindViewById = batteryStatsActivity.findViewById(R.id.gz1);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                a.d(viewFindViewById, arrayList.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsActivity", "updateHeader", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsActivity", "updateHeader", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) viewFindViewById.findViewById(R.id.oqh)).setText(fVarA.f23727d);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.bq);
        Toolbar toolbar = (Toolbar) findViewById(R.id.oez);
        toolbar.setTitle("\u7535\u91cf\u7edf\u8ba1\u62a5\u544a");
        setSupportActionBar(toolbar);
        TextView textView = (TextView) findViewById(R.id.op7);
        String str = (String) bh.c.f15809a.b();
        textView.setText(":" + str);
        wg.a.b(k.class, new ch.c(this, textView));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.m8r);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);
        t tVar = new t();
        recyclerView.setAdapter(tVar);
        tVar.registerAdapterDataObserver(new d(this, linearLayoutManager));
        this.f34035e = new y(tVar);
        recyclerView.f(new e(this, linearLayoutManager));
        y yVar = this.f34035e;
        yVar.f23770e = str;
        yVar.f23769d = 0;
        yVar.f23768c.post(new w(yVar));
        this.f34035e.b();
    }
}
