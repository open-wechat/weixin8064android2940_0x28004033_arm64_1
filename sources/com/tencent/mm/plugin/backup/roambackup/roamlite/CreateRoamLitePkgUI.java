package com.tencent.mm.plugin.backup.roambackup.roamlite;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fh1.f;
import fh1.g;
import fh1.h;
import ih1.b;
import ih1.d;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import tt.x;
import yg1.s;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/roamlite/CreateRoamLitePkgUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "fh1/d", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class CreateRoamLitePkgUI extends MMSecDataActivity {

    /* renamed from: t, reason: collision with root package name */
    public static WeakReference f87270t;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f87271e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f87272f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f87273g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f87274h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f87275i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f87276m;

    /* renamed from: n, reason: collision with root package name */
    public Button f87277n;

    /* renamed from: o, reason: collision with root package name */
    public BackupRangeInfo f87278o;

    /* renamed from: p, reason: collision with root package name */
    public d f87279p;

    /* renamed from: q, reason: collision with root package name */
    public String f87280q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f87281r;

    /* renamed from: s, reason: collision with root package name */
    public int f87282s = 1;

    static {
        new fh1.d(null);
    }

    public final void L6() {
        finish();
        overridePendingTransition(R.anim.f34574q, R.anim.f34702dd);
    }

    public final void M6(long j16, String str, int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i16);
        jSONObject.put("sessionId", str);
        jSONObject.put("packageId", j16);
        x xVar = (x) n0.c(x.class);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        ((o1) xVar).ga("roamLiteNewBackupResult", string);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxg;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && intent != null && i16 == 125) {
            Parcelable parcelableExtra = intent.getParcelableExtra("convParcelRange");
            if (parcelableExtra == null) {
                m2.s("MM.Roam.CreateRoamLitePkgUI", "Fail to parse backup range from result intent", null);
            } else {
                this.f87278o = (BackupRangeInfo) parcelableExtra;
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f87270t = new WeakReference(this);
        setMMTitle("");
        setBackBtn(new f(this), R.raw.icons_outlined_close);
        hideActionbarLine();
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87506i, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 2L;
        roamBackupRecoverReport28098Struct.f57143e = 1L;
        roamBackupRecoverReport28098Struct.k();
        View viewFindViewById = findViewById(R.id.rhj);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87271e = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rhk);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87272f = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rhn);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87273g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rho);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87274h = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rhp);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87275i = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.rhq);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f87276m = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.rcs);
        o.f(viewFindViewById7, "findViewById(...)");
        ((LinearLayout) findViewById(R.id.rhm)).setOnClickListener(new g(this));
        ((LinearLayout) findViewById(R.id.rcr)).setVisibility(8);
        ((TextView) findViewById(R.id.rht)).setVisibility(8);
        ((ImageView) findViewById(R.id.sp8)).setVisibility(8);
        View viewFindViewById8 = findViewById(R.id.rhr);
        o.f(viewFindViewById8, "findViewById(...)");
        Button button = (Button) viewFindViewById8;
        this.f87277n = button;
        button.setOnClickListener(new h(this));
        m2.j("MM.Roam.CreateRoamLitePkgUI", "setup default rule", null);
        this.f87278o = new BackupRangeInfo(null, null, null, 0L, 0L, 31, null);
        String stringExtra = getIntent().getStringExtra("deviceInfo");
        d dVarB = d.f270020i.b(stringExtra);
        if (dVarB == null) {
            m2.s("MM.Roam.CreateRoamLitePkgUI", "[prepareInitData] Fail to parse device from " + stringExtra, null);
            L6();
            return;
        }
        String stringExtra2 = getIntent().getStringExtra("sessionId");
        this.f87280q = stringExtra2 != null ? stringExtra2 : "";
        StringBuilder sb6 = new StringBuilder("[prepareInitData] deviceId=");
        sb6.append(dVarB.f270021a);
        sb6.append(", sessionId=");
        String str = this.f87280q;
        if (str == null) {
            o.o("sessionId");
            throw null;
        }
        sb6.append(str);
        m2.j("MM.Roam.CreateRoamLitePkgUI", sb6.toString(), null);
        this.f87279p = dVarB;
        TextView textView = this.f87272f;
        if (textView == null) {
            o.o("deviceNameTv");
            throw null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.f87272f;
        if (textView2 == null) {
            o.o("deviceNameTv");
            throw null;
        }
        textView2.setText(dVarB.b());
        TextView textView3 = this.f87272f;
        if (textView3 == null) {
            o.o("deviceNameTv");
            throw null;
        }
        textView3.setTextColor(getColor(R.color.abw));
        WeImageView weImageView = this.f87271e;
        if (weImageView == null) {
            o.o("deviceIcon");
            throw null;
        }
        weImageView.setVisibility(0);
        int iOrdinal = dVarB.f270022b.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            WeImageView weImageView2 = this.f87271e;
            if (weImageView2 != null) {
                weImageView2.setImageResource(R.raw.icons_outlined_display_backup);
                return;
            } else {
                o.o("deviceIcon");
                throw null;
            }
        }
        if (iOrdinal != 2) {
            WeImageView weImageView3 = this.f87271e;
            if (weImageView3 != null) {
                weImageView3.setVisibility(8);
                return;
            } else {
                o.o("deviceIcon");
                throw null;
            }
        }
        WeImageView weImageView4 = this.f87271e;
        if (weImageView4 != null) {
            weImageView4.setImageResource(R.raw.icons_outlined_usb);
        } else {
            o.o("deviceIcon");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        f87270t = null;
        if (this.f87281r) {
            return;
        }
        int i16 = this.f87282s;
        String str = this.f87280q;
        if (str == null) {
            o.o("sessionId");
            throw null;
        }
        M6(-1L, str, i16);
        this.f87281r = true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        String string;
        super.onResume();
        BackupRangeInfo backupRangeInfo = this.f87278o;
        if (backupRangeInfo == null) {
            o.o("rangeInfo");
            throw null;
        }
        boolean z16 = backupRangeInfo.f87306g == 0 && backupRangeInfo.f87307h == 0;
        if (z16 && backupRangeInfo.f87303d != b.f270016e) {
            LinearLayout linearLayout = this.f87274h;
            if (linearLayout == null) {
                o.o("rulesContainer");
                throw null;
            }
            linearLayout.setVisibility(8);
            TextView textView = this.f87273g;
            if (textView == null) {
                o.o("singleRuleTv");
                throw null;
            }
            BackupRangeInfo backupRangeInfo2 = this.f87278o;
            if (backupRangeInfo2 == null) {
                o.o("rangeInfo");
                throw null;
            }
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            textView.setText(s.c(backupRangeInfo2, context));
            return;
        }
        TextView textView2 = this.f87273g;
        if (textView2 == null) {
            o.o("singleRuleTv");
            throw null;
        }
        textView2.setText(backupRangeInfo.f87303d != b.f270015d ? getString(R.string.my7) : getString(R.string.mvp));
        LinearLayout linearLayout2 = this.f87274h;
        if (linearLayout2 == null) {
            o.o("rulesContainer");
            throw null;
        }
        linearLayout2.setVisibility(0);
        TextView textView3 = this.f87275i;
        if (textView3 == null) {
            o.o("convDescTv");
            throw null;
        }
        Object[] objArr = new Object[1];
        BackupRangeInfo backupRangeInfo3 = this.f87278o;
        if (backupRangeInfo3 == null) {
            o.o("rangeInfo");
            throw null;
        }
        AppCompatActivity context2 = getContext();
        o.f(context2, "getContext(...)");
        objArr[0] = s.c(backupRangeInfo3, context2);
        textView3.setText(getString(R.string.mx6, objArr));
        if (z16) {
            TextView textView4 = this.f87276m;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            } else {
                o.o("timeDescTv");
                throw null;
            }
        }
        TextView textView5 = this.f87276m;
        if (textView5 == null) {
            o.o("timeDescTv");
            throw null;
        }
        Object[] objArr2 = new Object[1];
        BackupRangeInfo backupRangeInfo4 = this.f87278o;
        if (backupRangeInfo4 == null) {
            o.o("rangeInfo");
            throw null;
        }
        long j16 = backupRangeInfo4.f87306g;
        if (j16 != 0 && backupRangeInfo4.f87307h != 0) {
            Calendar calendar = Calendar.getInstance();
            BackupRangeInfo backupRangeInfo5 = this.f87278o;
            if (backupRangeInfo5 == null) {
                o.o("rangeInfo");
                throw null;
            }
            calendar.setTimeInMillis(backupRangeInfo5.f87306g);
            Calendar calendar2 = Calendar.getInstance();
            BackupRangeInfo backupRangeInfo6 = this.f87278o;
            if (backupRangeInfo6 == null) {
                o.o("rangeInfo");
                throw null;
            }
            calendar2.setTimeInMillis(backupRangeInfo6.f87307h);
            string = getString(R.string.f46646m73, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar2.get(1)), Integer.valueOf(calendar2.get(2) + 1), Integer.valueOf(calendar2.get(5)));
            o.d(string);
        } else if (j16 != 0) {
            Calendar calendar3 = Calendar.getInstance();
            BackupRangeInfo backupRangeInfo7 = this.f87278o;
            if (backupRangeInfo7 == null) {
                o.o("rangeInfo");
                throw null;
            }
            calendar3.setTimeInMillis(backupRangeInfo7.f87306g);
            string = getString(R.string.f46648m75, Integer.valueOf(calendar3.get(1)), Integer.valueOf(calendar3.get(2) + 1), Integer.valueOf(calendar3.get(5)));
            o.d(string);
        } else {
            Calendar calendar4 = Calendar.getInstance();
            BackupRangeInfo backupRangeInfo8 = this.f87278o;
            if (backupRangeInfo8 == null) {
                o.o("rangeInfo");
                throw null;
            }
            calendar4.setTimeInMillis(backupRangeInfo8.f87307h);
            string = getString(R.string.f46647m74, Integer.valueOf(calendar4.get(1)), Integer.valueOf(calendar4.get(2) + 1), Integer.valueOf(calendar4.get(5)));
            o.d(string);
        }
        objArr2[0] = string;
        textView5.setText(getString(R.string.mx7, objArr2));
        TextView textView6 = this.f87276m;
        if (textView6 != null) {
            textView6.setVisibility(0);
        } else {
            o.o("timeDescTv");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
