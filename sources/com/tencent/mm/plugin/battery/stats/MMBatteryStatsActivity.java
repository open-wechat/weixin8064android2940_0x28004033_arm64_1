package com.tencent.mm.plugin.battery.stats;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bh.c;
import ch.f;
import ch.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.battery.stats.MMBatteryStatsActivity;
import com.tencent.mm.plugin.battery.stats.chart.SimpleLineChart;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import si1.a$$a;
import si1.a$$d;
import si1.a$$e;
import si1.b;
import si1.d;
import si1.e;

/* loaded from: classes11.dex */
public class MMBatteryStatsActivity extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f88408n = 0;

    /* renamed from: e, reason: collision with root package name */
    public e f88409e;

    /* renamed from: f, reason: collision with root package name */
    public SimpleLineChart f88410f;

    /* renamed from: g, reason: collision with root package name */
    public CheckBox f88411g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBox f88412h;

    /* renamed from: i, reason: collision with root package name */
    public f f88413i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f88414m;

    public final void K6() {
        if (this.f88411g.isChecked()) {
            this.f88409e.f23771f = new a$$d();
        } else if (this.f88412h.isChecked()) {
            this.f88409e.f23771f = new a$$e();
        } else {
            this.f88409e.f23771f = null;
        }
        e eVar = this.f88409e;
        eVar.f23769d = 0;
        eVar.f23768c.post(new w(eVar));
        this.f88409e.b();
        L6(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L6(int r14) {
        /*
            r13 = this;
            si1.e r0 = r13.f88409e
            ch.f r14 = r0.a(r14)
            if (r14 == 0) goto Lf8
            ch.f r0 = r13.f88413i
            if (r0 == 0) goto Le
            if (r0 == r14) goto Lf8
        Le:
            r13.f88413i = r14
            r0 = 2131309123(0x7f093243, float:1.823652E38)
            android.view.View r0 = r13.findViewById(r0)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            r10 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            r9.add(r1)
            java.util.Collections.reverse(r9)
            java.lang.Object[] r2 = r9.toArray()
            java.lang.String r3 = "com/tencent/mm/plugin/battery/stats/MMBatteryStatsActivity"
            java.lang.String r4 = "updateHeader"
            java.lang.String r5 = "(I)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r1 = r0
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r9.get(r10)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.setVisibility(r1)
            java.lang.String r2 = "com/tencent/mm/plugin/battery/stats/MMBatteryStatsActivity"
            java.lang.String r3 = "updateHeader"
            java.lang.String r4 = "(I)V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r1 = r0
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
            r1 = 2131322174(0x7f09653e, float:1.8262991E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r14 = r14.f23727d
            r0.setText(r14)
            si1.e r14 = r13.f88409e
            android.content.Context r0 = r13.getApplicationContext()
            r14.getClass()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.lang.Class<com.tencent.matrix.batterycanary.stats.k> r1 = com.tencent.matrix.batterycanary.stats.k.class
            yg.e3 r1 = wg.a.a(r1)
            com.tencent.matrix.batterycanary.stats.k r1 = (com.tencent.matrix.batterycanary.stats.k) r1
            r2 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto Ldd
            java.util.List r1 = java.util.Collections.emptyList()
            java.util.Iterator r1 = r1.iterator()
        L90:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto Ld6
            java.lang.Object r5 = r1.next()
            com.tencent.matrix.batterycanary.stats.BatteryRecord r5 = (com.tencent.matrix.batterycanary.stats.BatteryRecord) r5
            boolean r6 = r5 instanceof com.tencent.matrix.batterycanary.stats.BatteryRecord.EventStatRecord
            if (r6 == 0) goto L90
            r6 = r5
            com.tencent.matrix.batterycanary.stats.BatteryRecord$EventStatRecord r6 = (com.tencent.matrix.batterycanary.stats.BatteryRecord.EventStatRecord) r6
            java.lang.String r7 = r6.f34017g
            java.lang.String r8 = "BATTERY_STAT"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L90
            java.lang.String r7 = "battery-change"
            boolean r7 = r6.b(r7, r10)
            if (r7 == 0) goto L90
            java.lang.String r7 = "battery-pct"
            r8 = -1
            long r6 = r6.c(r7, r8)
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 < 0) goto L90
            f4.d r8 = new f4.d
            float r6 = (float) r6
            float r6 = r6 * r4
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            long r11 = r5.f34013e
            java.lang.Long r5 = java.lang.Long.valueOf(r11)
            r8.<init>(r6, r5)
            r14.add(r8)
            goto L90
        Ld6:
            boolean r1 = r14.isEmpty()
            if (r1 != 0) goto Ldd
            goto Lf3
        Ldd:
            f4.d r1 = new f4.d
            int r0 = dh.m.i(r0)
            float r0 = (float) r0
            float r0 = r0 * r4
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.<init>(r0, r2)
            r14.add(r1)
        Lf3:
            com.tencent.mm.plugin.battery.stats.chart.SimpleLineChart r0 = r13.f88410f
            r0.setData(r14)
        Lf8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.battery.stats.MMBatteryStatsActivity.L6(int):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44023br;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = (String) c.f15809a.b();
        setMMTitle("\u7535\u91cf\u7edf\u8ba1\u62a5\u544a");
        removeAllOptionMenu();
        addTextOptionMenu(1, ":" + str, new a$$a(this), null, xa.NORMAL);
        this.f88410f = (SimpleLineChart) findViewById(R.id.bfl);
        this.f88411g = (CheckBox) findViewById(R.id.bdk);
        this.f88412h = (CheckBox) findViewById(R.id.bdl);
        this.f88411g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: si1.a$$b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
                MMBatteryStatsActivity mMBatteryStatsActivity = this.f356505a;
                if (!z16) {
                    int i16 = MMBatteryStatsActivity.f88408n;
                } else if (mMBatteryStatsActivity.f88412h.isChecked()) {
                    mMBatteryStatsActivity.f88412h.setChecked(false);
                }
                mMBatteryStatsActivity.K6();
            }
        });
        this.f88412h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: si1.a$$c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
                MMBatteryStatsActivity mMBatteryStatsActivity = this.f356506a;
                if (!z16) {
                    int i16 = MMBatteryStatsActivity.f88408n;
                } else if (mMBatteryStatsActivity.f88411g.isChecked()) {
                    mMBatteryStatsActivity.f88411g.setChecked(false);
                }
                mMBatteryStatsActivity.K6();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.m8r);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);
        d dVar = new d();
        recyclerView.setAdapter(dVar);
        dVar.registerAdapterDataObserver(new b(this, linearLayoutManager));
        this.f88409e = new e(dVar);
        recyclerView.f(new si1.c(this, linearLayoutManager));
        e eVar = this.f88409e;
        eVar.f23770e = str;
        eVar.f23769d = 0;
        eVar.f23768c.post(new w(eVar));
        this.f88409e.b();
    }
}
