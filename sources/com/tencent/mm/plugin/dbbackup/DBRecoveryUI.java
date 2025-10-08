package com.tencent.mm.plugin.dbbackup;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import rg0.j1;
import vn.w0;

/* loaded from: classes10.dex */
public class DBRecoveryUI extends MMActivity implements ds1.l {

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f91419r = {0, 5, 60, 75, 95, 100, 100};

    /* renamed from: e, reason: collision with root package name */
    public ds1.i f91420e;

    /* renamed from: f, reason: collision with root package name */
    public View f91421f;

    /* renamed from: g, reason: collision with root package name */
    public View f91422g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f91423h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f91424i;

    /* renamed from: m, reason: collision with root package name */
    public View f91425m;

    /* renamed from: n, reason: collision with root package name */
    public int f91426n;

    /* renamed from: o, reason: collision with root package name */
    public int f91427o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f91428p;

    /* renamed from: q, reason: collision with root package name */
    public final DialogInterface.OnClickListener f91429q = new l(this);

    public final void K6() {
        this.f91425m.setEnabled(false);
        ds1.i iVar = this.f91420e;
        if (iVar == null) {
            m2.e("MicroMsg.DBRecoveryUI", "Recovery task is not running.", null);
            return;
        }
        iVar.f215763t.cancel();
        m2.j("MicroMsg.DBRecoveryTask", "Recovery cancel triggered.", null);
        this.f91420e = null;
    }

    public final void L6() {
        r2 r2VarD = j1.u().d();
        r2VarD.w(89, 2);
        r2VarD.i(true);
    }

    public final void M6() {
        ds1.j jVar;
        if (this.f91420e != null) {
            m2.e("MicroMsg.DBRecoveryUI", "Recovery task has already started.", null);
            return;
        }
        m2.j("MicroMsg.DBRecoveryUI", "Start DB recovery", null);
        View view = this.f91421f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/dbbackup/DBRecoveryUI", "startRecover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/dbbackup/DBRecoveryUI", "startRecover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f91422g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/dbbackup/DBRecoveryUI", "startRecover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/dbbackup/DBRecoveryUI", "startRecover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f91425m.setEnabled(true);
        byte[] bytes = rj.k.g((w0.g(true) + j1.b().h()).getBytes()).substring(0, 7).getBytes();
        String strM = j1.u().m();
        String strT = j1.u().f345459f.t();
        String str = strT + "-recovery";
        this.f91427o = 0;
        String str2 = j1.u().e() + "dbback/";
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        byte[] bArrCopyOf = Arrays.copyOf(bytes, bytes.length);
        byte[] bArrCopyOf2 = Arrays.copyOf(bytes, bytes.length);
        q qVar = new q(this);
        String str3 = j1.u().h() + "heavyDetailInfo";
        boolean z16 = this.f91426n == 0;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strM);
        boolean z17 = z16;
        sb6.append(".sm");
        arrayList3.add(sb6.toString());
        arrayList3.add(str2 + "corrupted/EnMicroMsg.db.sm");
        arrayList3.add(str2 + "EnMicroMsg.db.sm");
        if ("0".equals(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ia("clicfg_db_recovery_use_leaf_backup_android", "0"))) {
            jVar = null;
        } else {
            arrayList4.add(strM + ".li");
            jVar = null;
            m2.j("MicroMsg.DBRecoveryUI", "Recovery using leaf backup enabled.", null);
        }
        ds1.i iVar = new ds1.i(jVar);
        iVar.f215745b = str;
        iVar.f215746c = strT;
        iVar.f215747d = strM;
        iVar.f215748e = str3;
        iVar.f215749f = new ArrayList(arrayList3);
        iVar.f215750g = new ArrayList(arrayList4);
        iVar.f215751h = new ArrayList(arrayList5);
        iVar.f215752i = bArrCopyOf;
        iVar.f215753j = bArrCopyOf2;
        iVar.f215756m = qVar;
        iVar.f215754k = new ArrayList(linkedHashSet);
        iVar.f215755l = new ArrayList(linkedHashSet2);
        iVar.f215757n = z17;
        iVar.f215758o = this;
        this.f91420e = iVar;
        iVar.execute(new Void[0]);
        this.f91428p = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a3l;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f91428p) {
            K6();
        } else {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f91426n = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        this.f91428p = false;
        setMMTitle(R.string.f46999bn4);
        this.f91421f = findViewById(R.id.ngw);
        this.f91422g = findViewById(R.id.d26);
        this.f91423h = (ProgressBar) findViewById(R.id.lbl);
        this.f91424i = (TextView) findViewById(R.id.f42775lc2);
        findViewById(R.id.ngc).setOnClickListener(new n(this));
        View viewFindViewById = findViewById(R.id.b5i);
        this.f91425m = viewFindViewById;
        viewFindViewById.setOnClickListener(new o(this));
        setBackBtn(new p(this));
        if (this.f91426n == 0) {
            M6();
        }
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(181L, this.f91426n + 51, 1L, true);
        fVar.idkeyStat(873L, 14L, 1L, false);
        if (this.f91426n == 2) {
            fVar.idkeyStat(873L, 15L, 1L, false);
        }
    }
}
