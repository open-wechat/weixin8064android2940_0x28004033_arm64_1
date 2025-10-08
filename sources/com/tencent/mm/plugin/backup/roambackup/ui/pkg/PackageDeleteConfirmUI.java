package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.b0;
import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import com.tencent.mm.plugin.backup.roambackup.v1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wechat.aff.affroam.q0;
import com.tencent.wechat.aff.affroam.u;
import java.util.ArrayList;
import java.util.Collections;
import jh1.j0;
import jh1.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c0;
import sh1.e2;
import sh1.f2;
import sh1.g2;
import sh1.h2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageDeleteConfirmUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PackageDeleteConfirmUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public long f87411e = -1;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.g f87412f;

    /* renamed from: g, reason: collision with root package name */
    public ih1.d f87413g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f87414h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f87415i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f87416m;

    /* renamed from: n, reason: collision with root package name */
    public Button f87417n;

    /* renamed from: o, reason: collision with root package name */
    public int f87418o;

    public static final void K6(PackageDeleteConfirmUI packageDeleteConfirmUI) {
        packageDeleteConfirmUI.getClass();
        i1 i1Var = new i1((Context) packageDeleteConfirmUI, 1, true);
        i1Var.f198461i = new g2(packageDeleteConfirmUI);
        i1Var.f198469q = new h2(packageDeleteConfirmUI, i1Var);
        i1Var.q(packageDeleteConfirmUI.getString(R.string.mxc), 17, 0);
        i1Var.u();
    }

    public static final void L6(PackageDeleteConfirmUI packageDeleteConfirmUI) {
        packageDeleteConfirmUI.getClass();
        j0 j0VarD = jh1.i1.f279987a.d(packageDeleteConfirmUI.f87411e);
        l lVarD = j0VarD.d();
        q0 q0Var = (q0) lVarD.f319907d;
        if (q0Var == q0.AFFROAM_TASK_STATE_PREPARING || q0Var == q0.AFFROAM_TASK_STATE_RUNNING) {
            Object[] objArr = new Object[1];
            boolean z16 = j0VarD instanceof v0;
            String str = v1.f87494a;
            objArr[0] = z16 ? v1.f87494a : v1.f87495b;
            String string = packageDeleteConfirmUI.getString(R.string.mwu, objArr);
            o.f(string, "getString(...)");
            b4 b4Var = new b4(packageDeleteConfirmUI);
            b4Var.f198353c = string;
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            m2.s("PackageDeleteConfirmUI", "A task is running, skip delete action, isBackupTask=" + z16, null);
            return;
        }
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var2 = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        long j16 = packageDeleteConfirmUI.f87411e;
        ArrayList arrayListD = c0.d(Long.valueOf(j16));
        com.tencent.wechat.aff.affroam.g gVarK = q0Var2.k(j16);
        o.d(gVarK);
        String strA = zg1.c.f444641a.a(gVarK);
        ih1.c cVar = ih1.d.f270020i;
        u uVar = gVarK.f202443g;
        o.f(uVar, "getTargetDevice(...)");
        bh1.a aVar = new bh1.a(j16, bh1.b.f15871d, cVar.a(uVar), 0.0f, false, 0);
        com.tencent.mm.plugin.backup.roambackup.b.f87146a.c(j16, com.tencent.mm.plugin.backup.roambackup.a.f87139e, aVar);
        q0Var2.q(j16);
        RoamForegroundService.f87297f.a();
        com.tencent.mm.plugin.backup.roambackup.u.f87310a.e().b(arrayListD, new b0(System.currentTimeMillis(), j16, gVarK, aVar, strA));
        Intent intent = new Intent(packageDeleteConfirmUI, (Class<?>) SelectPackageUI.class);
        intent.putExtra("expandCard", true);
        intent.putExtra("packageId", packageDeleteConfirmUI.f87411e);
        intent.addFlags(67108864);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(packageDeleteConfirmUI, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageDeleteConfirmUI", "startDelete", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        packageDeleteConfirmUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(packageDeleteConfirmUI, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageDeleteConfirmUI", "startDelete", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        packageDeleteConfirmUI.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxj;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new e2(this));
        setMMTitle("");
        setActionbarColor(getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.f35332c);
        hideActionbarLine();
        setBounceEnabled(false);
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f87411e = longExtra;
        if (longExtra == -1) {
            m2.e("PackageDeleteConfirmUI", "Error: Fail to get packageId from intent", null);
            finish();
            return;
        }
        com.tencent.wechat.aff.affroam.g gVarK = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(longExtra);
        o.d(gVarK);
        this.f87412f = gVarK;
        ih1.c cVar = ih1.d.f270020i;
        u uVar = gVarK.f202443g;
        o.f(uVar, "getTargetDevice(...)");
        this.f87413g = cVar.a(uVar);
        View viewFindViewById = findViewById(R.id.rz7);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87414h = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rz8);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87415i = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rz5);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87416m = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f42572rz4);
        o.f(viewFindViewById4, "findViewById(...)");
        Button button = (Button) viewFindViewById4;
        this.f87417n = button;
        button.setOnClickListener(new f2(this));
        zg1.c cVar2 = zg1.c.f444641a;
        com.tencent.wechat.aff.affroam.g gVar = this.f87412f;
        if (gVar == null) {
            o.o("pkgInfo");
            throw null;
        }
        String strA = cVar2.a(gVar);
        WeImageView weImageView = this.f87414h;
        if (weImageView == null) {
            o.o("iconIv");
            throw null;
        }
        weImageView.s(R.raw.trash_off_regular, R.color.FG_2);
        TextView textView = this.f87415i;
        if (textView == null) {
            o.o("titleTv");
            throw null;
        }
        TextPaint paint = textView.getPaint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(1.25f);
        TextView textView2 = this.f87415i;
        if (textView2 == null) {
            o.o("titleTv");
            throw null;
        }
        textView2.setText(getString(R.string.mx_, strA));
        TextView textView3 = this.f87416m;
        if (textView3 == null) {
            o.o("hintTv");
            throw null;
        }
        textView3.setText(R.string.mxe);
        StringBuilder sb6 = new StringBuilder();
        com.tencent.wechat.aff.affroam.g gVar2 = this.f87412f;
        if (gVar2 == null) {
            o.o("pkgInfo");
            throw null;
        }
        String strS1 = x8.S1(gVar2.f202448o.f202451d);
        o.f(strS1, "toSizeKBSting(...)");
        sb6.append("(".concat(strS1));
        sb6.append(')');
        String string = sb6.toString();
        Button button2 = this.f87417n;
        if (button2 != null) {
            button2.setText(getString(R.string.mvv, string));
        } else {
            o.o("deleteBtn");
            throw null;
        }
    }
}
