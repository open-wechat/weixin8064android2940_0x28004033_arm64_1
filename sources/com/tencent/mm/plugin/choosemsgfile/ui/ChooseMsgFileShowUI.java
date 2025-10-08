package com.tencent.mm.plugin.choosemsgfile.ui;

import android.os.Bundle;
import android.webkit.ValueCallback;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.autogen.events.MiniQbFloatBallMenuActionEvent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.s0;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.IOException;
import wq4.ao0;

@tw4.a(3)
/* loaded from: classes6.dex */
public class ChooseMsgFileShowUI extends MMSecDataActivity {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f90196u = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f90199g;

    /* renamed from: m, reason: collision with root package name */
    public b0 f90202m;

    /* renamed from: n, reason: collision with root package name */
    public c0 f90203n;

    /* renamed from: e, reason: collision with root package name */
    public String f90197e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f90198f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f90200h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f90201i = Integer.toString(hashCode());

    /* renamed from: o, reason: collision with root package name */
    public boolean f90204o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f90205p = false;

    /* renamed from: q, reason: collision with root package name */
    public final IListener f90206q = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);

    /* renamed from: r, reason: collision with root package name */
    public final ValueCallback f90207r = new h(this);

    /* renamed from: s, reason: collision with root package name */
    public oc0.v f90208s = null;

    /* renamed from: t, reason: collision with root package name */
    public final ValueCallback f90209t = new m(this);

    /* renamed from: com.tencent.mm.plugin.choosemsgfile.ui.ChooseMsgFileShowUI$1, reason: invalid class name */
    public class AnonymousClass1 extends IListener<MiniQbFloatBallMenuActionEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00d3  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r19) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 218
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.choosemsgfile.ui.ChooseMsgFileShowUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    public final oc0.v L6(boolean z16) {
        oc0.v vVar;
        if (!z16 && (vVar = this.f90208s) != null) {
            return vVar;
        }
        oc0.v vVar2 = this.f90208s;
        if (vVar2 != null) {
            vVar2.f317779a = true;
        }
        i iVar = new i(this);
        this.f90208s = iVar;
        return iVar;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        b0 b0Var = this.f90202m;
        if (b0Var != null) {
            b0Var.w1();
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f90197e = getIntent().getStringExtra("key_filepath");
        this.f90198f = getIntent().getStringExtra("key_fileext");
        this.f90199g = getIntent().getIntExtra("sence", 0);
        try {
            int iLastIndexOf = this.f90197e.lastIndexOf(47) + 1;
            if (iLastIndexOf < 0 || iLastIndexOf == this.f90197e.length()) {
                iLastIndexOf = 0;
            }
            String str = this.f90197e;
            this.f90200h = str.substring(iLastIndexOf, str.length());
        } catch (Exception e16) {
            m2.e("MicroMsg.ChooseMsgFileShowUI", "get file name error " + e16.getMessage(), null);
            this.f90200h = "";
        }
        b0 b0Var = new b0(new d0(getContext()));
        this.f90202m = b0Var;
        String str2 = this.f90197e;
        String str3 = this.f90198f;
        int i16 = this.f90199g;
        m2.j("MicroMsg.FilesFloatBall.ChooseMsgFilesPageFloatBallHelper", "onCreate, filePath:%s fileExt:%s ", str2, str3);
        b0Var.f90233v = str2;
        b0Var.f90234w = i16;
        b0Var.x(4, ji1.n.c(str2));
        b0Var.A1().f87673f = 4;
        b0Var.A1().f87672e = b0Var.f90234w;
        b0Var.G0();
        Bundle bundle2 = b0Var.f87720d.G;
        if (bundle2 != null) {
            bundle2.putBoolean("ifAppAttachDownloadUI", false);
            b0Var.f87720d.G.putString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str2);
            b0Var.f87720d.G.putString("fileExt", str3);
            b0Var.f87720d.G.putInt("sence", Integer.valueOf(i16).intValue());
            b0Var.G0();
        }
        b0 b0Var2 = this.f90202m;
        String str4 = this.f90198f;
        String str5 = this.f90200h;
        b0Var2.getClass();
        Integer numB = ji1.a0.b(str4);
        if (numB == null) {
            numB = ji1.a0.b(Platform.UNKNOWN);
        }
        b0Var2.f87720d.f87648u = numB.intValue();
        b0Var2.f87720d.f87651x = str5;
        b0Var2.G0();
        c0 c0Var = new c0(new e0(getContext()));
        this.f90203n = c0Var;
        String str6 = this.f90197e;
        String str7 = this.f90198f;
        int i17 = this.f90199g;
        m2.j("MicroMsg.FilesFloatBall.ChooseMsgFilesPageMultiTaskHelper", "onCreate, filePath:%s fileExt:%s ", str6, str7);
        c0Var.y(4, s0.c(str6));
        ao0 ao0Var = c0Var.f90236x;
        ao0Var.set(1, str6);
        ao0Var.set(7, Long.valueOf(w6.l(str6)));
        ao0Var.set(2, str7);
        ao0Var.set(5, Integer.valueOf(i17));
        ao0Var.set(0, Boolean.FALSE);
        try {
            c0Var.f13397a.field_data = ao0Var.toByteArray();
        } catch (IOException e17) {
            m2.e("MicroMsg.FilesFloatBall.ChooseMsgFilesPageMultiTaskHelper", "handleMultiTaskInfoClicked", e17);
        }
        c0Var.J();
        c0 c0Var2 = this.f90203n;
        String str8 = this.f90198f;
        String str9 = this.f90200h;
        MultiTaskInfo multiTaskInfo = c0Var2.f13397a;
        multiTaskInfo.E0().set(1, str9);
        multiTaskInfo.E0().set(4, str8);
        c0Var2.J();
        IListener iListener = this.f90206q;
        if (iListener != null) {
            iListener.alive();
        }
        ((nc0.u) ((oc0.r) n0.c(oc0.r.class))).getClass();
        com.tencent.mm.xwebutil.i.f201469b = null;
        oc0.s sVar = (oc0.s) n0.c(oc0.s.class);
        boolean zS = this.f90203n.s();
        boolean zA = this.f90203n.a();
        String str10 = this.f90197e;
        String str11 = this.f90200h;
        String str12 = this.f90198f;
        String str13 = this.f90201i;
        ValueCallback valueCallback = this.f90209t;
        oc0.v vVarL6 = L6(true);
        ((nc0.w) sVar).getClass();
        xn0.c.f(zS, zA, false, this, str10, str11, str12, str13, 7, valueCallback, vVarL6, true, "", true, false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        oc0.r rVar = (oc0.r) n0.c(oc0.r.class);
        String str = this.f90197e;
        ((nc0.u) rVar).getClass();
        com.tencent.mm.xwebutil.i.a(this, this.f90201i, str);
        super.onDestroy();
        IListener iListener = this.f90206q;
        if (iListener != null) {
            iListener.dead();
        }
        b0 b0Var = this.f90202m;
        if (b0Var != null) {
            b0Var.r2();
        }
        c0 c0Var = this.f90203n;
        if (c0Var != null) {
            c0Var.getClass();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        b0 b0Var = this.f90202m;
        if (b0Var != null) {
            b0Var.F1();
        }
        c0 c0Var = this.f90203n;
        if (c0Var != null) {
            c0Var.A();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        b0 b0Var = this.f90202m;
        if (b0Var != null) {
            b0Var.E1();
        }
        c0 c0Var = this.f90203n;
        if (c0Var != null) {
            c0Var.z();
        }
    }
}
