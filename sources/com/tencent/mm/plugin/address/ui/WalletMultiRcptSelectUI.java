package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.ui.base.preference.MMPreference;
import java.util.List;

/* loaded from: classes.dex */
public class WalletMultiRcptSelectUI extends MMPreference {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f70114m = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f70115e;

    /* renamed from: f, reason: collision with root package name */
    public int f70116f = 0;

    /* renamed from: g, reason: collision with root package name */
    public RcptItem f70117g = null;

    /* renamed from: h, reason: collision with root package name */
    public RcptItem f70118h = null;

    /* renamed from: i, reason: collision with root package name */
    public List f70119i;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6(android.content.Intent r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto Lb
            java.lang.String r7 = "MicroMsg.MultiRptSelectUI"
            java.lang.String r1 = "initData intent is null"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r1, r0)
            return
        Lb:
            java.lang.String r1 = "key_stage"
            r2 = 0
            int r1 = r7.getIntExtra(r1, r2)
            r6.f70116f = r1
            java.lang.String r1 = "key_province"
            android.os.Parcelable r1 = r7.getParcelableExtra(r1)
            com.tencent.mm.plugin.address.model.RcptItem r1 = (com.tencent.mm.plugin.address.model.RcptItem) r1
            r6.f70117g = r1
            java.lang.String r1 = "key_city"
            android.os.Parcelable r1 = r7.getParcelableExtra(r1)
            com.tencent.mm.plugin.address.model.RcptItem r1 = (com.tencent.mm.plugin.address.model.RcptItem) r1
            r6.f70118h = r1
            java.lang.String r1 = "extra_province"
            java.lang.String r1 = r7.getStringExtra(r1)
            r3 = 1
            if (r1 == 0) goto L67
            m01.l.aa()
            o01.f0 r4 = m01.l.fa()
            r4.getClass()
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r5 == 0) goto L43
        L41:
            r4 = r0
            goto L61
        L43:
            java.util.List r2 = r4.d(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L4d:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L41
            java.lang.Object r4 = r2.next()
            com.tencent.mm.plugin.address.model.RcptItem r4 = (com.tencent.mm.plugin.address.model.RcptItem) r4
            java.lang.String r5 = r4.f70006d
            boolean r5 = r5.startsWith(r1)
            if (r5 == 0) goto L4d
        L61:
            r6.f70117g = r4
            if (r4 == 0) goto L67
            r6.f70116f = r3
        L67:
            java.lang.String r1 = "extra_city"
            java.lang.String r7 = r7.getStringExtra(r1)
            if (r7 == 0) goto Lab
            int r1 = r6.f70116f
            if (r3 != r1) goto Lab
            m01.l.aa()
            o01.f0 r1 = m01.l.fa()
            com.tencent.mm.plugin.address.model.RcptItem r2 = r6.f70117g
            java.lang.String r2 = r2.f70007e
            java.util.List r1 = r1.e(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            if (r2 != 0) goto L8b
            goto La4
        L8b:
            java.util.Iterator r1 = r1.iterator()
        L8f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La4
            java.lang.Object r2 = r1.next()
            com.tencent.mm.plugin.address.model.RcptItem r2 = (com.tencent.mm.plugin.address.model.RcptItem) r2
            java.lang.String r3 = r2.f70006d
            boolean r3 = r3.startsWith(r7)
            if (r3 == 0) goto L8f
            r0 = r2
        La4:
            r6.f70118h = r0
            if (r0 == 0) goto Lab
            r7 = 2
            r6.f70116f = r7
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.address.ui.WalletMultiRcptSelectUI.M6(android.content.Intent):void");
    }

    public final void N6() {
        int i16 = this.f70116f;
        if (i16 == 1) {
            this.f70117g = null;
            this.f70116f = 0;
        } else if (i16 == 2) {
            this.f70118h = null;
            this.f70116f = 1;
        }
        Intent intent = new Intent();
        intent.putExtra("key_stage", this.f70116f);
        intent.putExtra("key_province", this.f70117g);
        intent.putExtra("key_city", this.f70118h);
        setResult(0, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50438bl;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.address.ui.WalletMultiRcptSelectUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            return;
        }
        if (i17 != -1) {
            M6(intent);
        } else {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        N6();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        this.f70115e = getPreferenceScreen();
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r7, com.tencent.mm.ui.base.preference.Preference r8) throws java.lang.ClassNotFoundException {
        /*
            r6 = this;
            boolean r7 = r8 instanceof com.tencent.mm.plugin.address.ui.RcptPreference
            r0 = 0
            if (r7 == 0) goto Lbc
            com.tencent.mm.plugin.address.ui.RcptPreference r8 = (com.tencent.mm.plugin.address.ui.RcptPreference) r8
            com.tencent.mm.plugin.address.model.RcptItem r7 = r8.K
            if (r7 == 0) goto Lb4
            java.lang.String r8 = r7.f70006d
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r1 == 0) goto L15
            goto Lb4
        L15:
            int r1 = r7.f70009g
            r2 = 1
            if (r1 != 0) goto L1c
            r3 = r2
            goto L1d
        L1c:
            r3 = r0
        L1d:
            r4 = 2
            if (r3 != 0) goto L29
            if (r1 != r2) goto L24
            r1 = r2
            goto L25
        L24:
            r1 = r0
        L25:
            if (r1 != 0) goto L29
            r6.f70116f = r4
        L29:
            int r1 = r6.f70116f
            r3 = -1
            if (r1 == 0) goto L7d
            if (r1 == r2) goto L78
            if (r1 == r4) goto L33
            goto L81
        L33:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.tencent.mm.plugin.address.model.RcptItem r2 = r6.f70117g
            java.lang.String r4 = " "
            if (r2 == 0) goto L46
            java.lang.String r2 = r2.f70006d
            r1.append(r2)
            r1.append(r4)
        L46:
            com.tencent.mm.plugin.address.model.RcptItem r2 = r6.f70118h
            if (r2 == 0) goto L52
            java.lang.String r2 = r2.f70006d
            r1.append(r2)
            r1.append(r4)
        L52:
            r1.append(r8)
            android.content.Intent r8 = new android.content.Intent
            r8.<init>()
            java.lang.String r2 = "karea_result"
            java.lang.String r1 = r1.toString()
            r8.putExtra(r2, r1)
            java.lang.String r1 = "kpost_code"
            java.lang.String r2 = r7.f70008f
            r8.putExtra(r1, r2)
            java.lang.String r1 = "kwcode"
            java.lang.String r7 = r7.f70007e
            r8.putExtra(r1, r7)
            r6.setResult(r3, r8)
            r6.finish()
            goto Lbc
        L78:
            r6.f70118h = r7
            r6.f70116f = r4
            goto L81
        L7d:
            r6.f70117g = r7
            r6.f70116f = r2
        L81:
            android.content.Intent r7 = r6.getIntent()
            java.lang.String r8 = "ui_title"
            if (r7 == 0) goto L8e
            int r7 = r7.getIntExtra(r8, r3)
            goto L8f
        L8e:
            r7 = r3
        L8f:
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.tencent.mm.plugin.address.ui.WalletMultiRcptSelectUI> r4 = com.tencent.mm.plugin.address.ui.WalletMultiRcptSelectUI.class
            r1.<init>(r6, r4)
            java.lang.String r4 = "key_stage"
            int r5 = r6.f70116f
            r1.putExtra(r4, r5)
            java.lang.String r4 = "key_province"
            com.tencent.mm.plugin.address.model.RcptItem r5 = r6.f70117g
            r1.putExtra(r4, r5)
            java.lang.String r4 = "key_city"
            com.tencent.mm.plugin.address.model.RcptItem r5 = r6.f70118h
            r1.putExtra(r4, r5)
            if (r3 == r7) goto Lb0
            r1.putExtra(r8, r7)
        Lb0:
            r6.startActivityForResult(r1, r2)
            goto Lbc
        Lb4:
            r7 = 0
            java.lang.String r8 = "MicroMsg.MultiRptSelectUI"
            java.lang.String r1 = "onPreferenceTreeClick error item, item is null or item.name isNullOrNil"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r1, r7)
        Lbc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.address.ui.WalletMultiRcptSelectUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
