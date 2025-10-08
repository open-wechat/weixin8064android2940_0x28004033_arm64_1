package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.plugin.backup.roambackup.z1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.xa;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.h0;
import ph5.n0;
import ph5.p0;
import sh1.j;
import sh1.l;
import sh1.m;
import sh1.n;
import sh1.r;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BackupRangeManagerUI extends MMActivity {

    /* renamed from: u, reason: collision with root package name */
    public static final Calendar f87366u;

    /* renamed from: e, reason: collision with root package name */
    public long f87367e = -1;

    /* renamed from: f, reason: collision with root package name */
    public BackupRangeInfo f87368f;

    /* renamed from: g, reason: collision with root package name */
    public BackupRangeInfo f87369g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f87370h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f87371i;

    /* renamed from: m, reason: collision with root package name */
    public WeImageView f87372m;

    /* renamed from: n, reason: collision with root package name */
    public WeImageView f87373n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f87374o;

    /* renamed from: p, reason: collision with root package name */
    public LinearLayout f87375p;

    /* renamed from: q, reason: collision with root package name */
    public MMSwitchBtn f87376q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f87377r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f87378s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f87379t;

    static {
        Calendar calendar = Calendar.getInstance();
        calendar.set(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, 0, 21);
        f87366u = calendar;
    }

    public static final void K6(BackupRangeManagerUI backupRangeManagerUI) {
        BackupRangeInfo backupRangeInfo = backupRangeManagerUI.f87369g;
        if (backupRangeInfo == null) {
            o.o("rangeInfo");
            throw null;
        }
        if (backupRangeInfo.f87303d != ih1.b.f270016e) {
            backupRangeInfo.f87304e.clear();
            BackupRangeInfo backupRangeInfo2 = backupRangeManagerUI.f87369g;
            if (backupRangeInfo2 == null) {
                o.o("rangeInfo");
                throw null;
            }
            backupRangeInfo2.f87305f.clear();
        }
        MMSwitchBtn mMSwitchBtn = backupRangeManagerUI.f87376q;
        if (mMSwitchBtn == null) {
            o.o("timeMenuSwt");
            throw null;
        }
        if (!mMSwitchBtn.f197967x) {
            BackupRangeInfo backupRangeInfo3 = backupRangeManagerUI.f87369g;
            if (backupRangeInfo3 == null) {
                o.o("rangeInfo");
                throw null;
            }
            backupRangeInfo3.f87306g = 0L;
            backupRangeInfo3.f87307h = 0L;
        }
        n nVar = new n(backupRangeManagerUI);
        long j16 = backupRangeManagerUI.f87367e;
        if (j16 == -1) {
            m2.j("MicroMsg.BackupRangeManagerUI", "skip update range list, pkgId=-1", null);
            nVar.invoke(Boolean.FALSE);
            return;
        }
        q0 q0Var = q0.f87256a;
        com.tencent.wechat.aff.affroam.g gVarK = q0Var.k(j16);
        if (gVarK == null) {
            m2.s("MicroMsg.BackupRangeManagerUI", "Fail to get pkgInfo", null);
            nVar.invoke(Boolean.FALSE);
            return;
        }
        String string = backupRangeManagerUI.getString(R.string.mvy);
        o.f(string, "getString(...)");
        r3 r3VarG = r3.g(backupRangeManagerUI, string, false, 3, null);
        BackupRangeInfo backupRangeInfo4 = backupRangeManagerUI.f87369g;
        if (backupRangeInfo4 == null) {
            o.o("rangeInfo");
            throw null;
        }
        com.tencent.wechat.aff.affroam.i iVarB = backupRangeInfo4.b();
        int i16 = gVarK.f202446m;
        BackupRangeInfo backupRangeInfo5 = backupRangeManagerUI.f87369g;
        if (backupRangeInfo5 == null) {
            o.o("rangeInfo");
            throw null;
        }
        if (backupRangeInfo5.f87307h > 0) {
            i16 &= -2;
        }
        com.tencent.wechat.aff.affroam.g gVar = new com.tencent.wechat.aff.affroam.g();
        gVar.parseFrom(gVarK.getData());
        gVar.f202445i = iVarB;
        gVar.f202446m = i16;
        q0Var.s(gVar, new r(r3VarG, nVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void L6(com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI.L6(com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6() {
        /*
            r8 = this;
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r0 = r8.f87368f
            r1 = 0
            if (r0 == 0) goto L44
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r2 = r8.f87369g
            java.lang.String r3 = "rangeInfo"
            if (r2 == 0) goto L40
            boolean r0 = kotlin.jvm.internal.o.b(r0, r2)
            r2 = 1
            r0 = r0 ^ r2
            com.tencent.mm.ui.widget.MMSwitchBtn r4 = r8.f87376q
            if (r4 == 0) goto L39
            boolean r4 = r4.f197967x
            r5 = 0
            if (r4 == 0) goto L2e
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r4 = r8.f87369g
            if (r4 == 0) goto L2a
            long r3 = r4.f87306g
            r6 = 0
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r1 <= 0) goto L28
            goto L2e
        L28:
            r1 = r5
            goto L2f
        L2a:
            kotlin.jvm.internal.o.o(r3)
            throw r1
        L2e:
            r1 = r2
        L2f:
            if (r0 == 0) goto L34
            if (r1 == 0) goto L34
            goto L35
        L34:
            r2 = r5
        L35:
            r8.enableOptionMenu(r2)
            return
        L39:
            java.lang.String r0 = "timeMenuSwt"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        L40:
            kotlin.jvm.internal.o.o(r3)
            throw r1
        L44:
            java.lang.String r0 = "originalRange"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI.M6():void");
    }

    public final void N6() {
        finish();
        overridePendingTransition(R.anim.f34574q, R.anim.f34702dd);
    }

    public final void O6() {
        String string;
        String string2;
        BackupRangeInfo backupRangeInfo = this.f87369g;
        if (backupRangeInfo == null) {
            o.o("rangeInfo");
            throw null;
        }
        int iOrdinal = backupRangeInfo.f87303d.ordinal();
        if (iOrdinal == 0) {
            WeImageView weImageView = this.f87370h;
            if (weImageView == null) {
                o.o("allConvCheckedWiv");
                throw null;
            }
            weImageView.setVisibility(0);
            WeImageView weImageView2 = this.f87371i;
            if (weImageView2 == null) {
                o.o("specificConvCheckedWiv");
                throw null;
            }
            weImageView2.setVisibility(4);
            WeImageView weImageView3 = this.f87372m;
            if (weImageView3 == null) {
                o.o("allButFoldConvCheckedWiv");
                throw null;
            }
            weImageView3.setVisibility(4);
            LinearLayout linearLayout = this.f87374o;
            if (linearLayout == null) {
                o.o("specificConvSubMenu");
                throw null;
            }
            if (linearLayout.getVisibility() == 0) {
                LinearLayout linearLayout2 = this.f87374o;
                if (linearLayout2 == null) {
                    o.o("specificConvSubMenu");
                    throw null;
                }
                linearLayout2.setVisibility(8);
                WeImageView weImageView4 = this.f87373n;
                if (weImageView4 == null) {
                    o.o("specificIndicatorIv");
                    throw null;
                }
                weImageView4.setImageResource(R.raw.arrow_down);
            }
        } else if (iOrdinal == 1) {
            WeImageView weImageView5 = this.f87370h;
            if (weImageView5 == null) {
                o.o("allConvCheckedWiv");
                throw null;
            }
            weImageView5.setVisibility(4);
            WeImageView weImageView6 = this.f87371i;
            if (weImageView6 == null) {
                o.o("specificConvCheckedWiv");
                throw null;
            }
            weImageView6.setVisibility(0);
            WeImageView weImageView7 = this.f87372m;
            if (weImageView7 == null) {
                o.o("allButFoldConvCheckedWiv");
                throw null;
            }
            weImageView7.setVisibility(4);
            LinearLayout linearLayout3 = this.f87374o;
            if (linearLayout3 == null) {
                o.o("specificConvSubMenu");
                throw null;
            }
            if (linearLayout3.getVisibility() == 0) {
                hh1.i iVar = hh1.i.f261624a;
                BackupRangeInfo backupRangeInfo2 = this.f87369g;
                if (backupRangeInfo2 == null) {
                    o.o("rangeInfo");
                    throw null;
                }
                List listI0 = n0.I0(backupRangeInfo2.f87304e, 50);
                boolean zIsEmpty = listI0.isEmpty();
                Collection collection = p0.f327427d;
                if (!zIsEmpty) {
                    Collection collectionI = ((kz2.b) lz2.a.a()).i(n0.e0(listI0, ",", null, null, 0, null, null, 62, null));
                    if (collectionI != null) {
                        collection = collectionI;
                    }
                }
                String strE0 = n0.e0(collection, ",", null, null, 0, null, null, 62, null);
                BackupRangeInfo backupRangeInfo3 = this.f87369g;
                if (backupRangeInfo3 == null) {
                    o.o("rangeInfo");
                    throw null;
                }
                String strE02 = n0.e0(iVar.d(this, n0.I0(backupRangeInfo3.f87305f, 50)), ",", null, null, 0, null, null, 62, null);
                LinearLayout linearLayout4 = this.f87374o;
                if (linearLayout4 == null) {
                    o.o("specificConvSubMenu");
                    throw null;
                }
                TextView textView = (TextView) linearLayout4.findViewById(R.id.s2x);
                if (strE0.length() > 0) {
                    textView.setText(strE0);
                } else {
                    textView.setText(R.string.mz9);
                }
                LinearLayout linearLayout5 = this.f87374o;
                if (linearLayout5 == null) {
                    o.o("specificConvSubMenu");
                    throw null;
                }
                TextView textView2 = (TextView) linearLayout5.findViewById(R.id.s2t);
                if (strE02.length() > 0) {
                    textView2.setText(strE02);
                } else {
                    textView2.setText(R.string.mz5);
                }
            }
        } else if (iOrdinal == 2) {
            WeImageView weImageView8 = this.f87370h;
            if (weImageView8 == null) {
                o.o("allConvCheckedWiv");
                throw null;
            }
            weImageView8.setVisibility(4);
            WeImageView weImageView9 = this.f87371i;
            if (weImageView9 == null) {
                o.o("specificConvCheckedWiv");
                throw null;
            }
            weImageView9.setVisibility(4);
            WeImageView weImageView10 = this.f87372m;
            if (weImageView10 == null) {
                o.o("allButFoldConvCheckedWiv");
                throw null;
            }
            weImageView10.setVisibility(0);
            LinearLayout linearLayout6 = this.f87374o;
            if (linearLayout6 == null) {
                o.o("specificConvSubMenu");
                throw null;
            }
            if (linearLayout6.getVisibility() == 0) {
                LinearLayout linearLayout7 = this.f87374o;
                if (linearLayout7 == null) {
                    o.o("specificConvSubMenu");
                    throw null;
                }
                linearLayout7.setVisibility(8);
                WeImageView weImageView11 = this.f87373n;
                if (weImageView11 == null) {
                    o.o("specificIndicatorIv");
                    throw null;
                }
                weImageView11.setImageResource(R.raw.arrow_down);
            }
        }
        MMSwitchBtn mMSwitchBtn = this.f87376q;
        if (mMSwitchBtn == null) {
            o.o("timeMenuSwt");
            throw null;
        }
        if (mMSwitchBtn.f197967x) {
            LinearLayout linearLayout8 = this.f87375p;
            if (linearLayout8 == null) {
                o.o("timeSubMenu");
                throw null;
            }
            linearLayout8.setVisibility(0);
            TextView textView3 = this.f87377r;
            if (textView3 == null) {
                o.o("startTimeTv");
                throw null;
            }
            BackupRangeInfo backupRangeInfo4 = this.f87369g;
            if (backupRangeInfo4 == null) {
                o.o("rangeInfo");
                throw null;
            }
            if (backupRangeInfo4.f87306g > 0) {
                Calendar calendar = Calendar.getInstance();
                BackupRangeInfo backupRangeInfo5 = this.f87369g;
                if (backupRangeInfo5 == null) {
                    o.o("rangeInfo");
                    throw null;
                }
                calendar.setTimeInMillis(backupRangeInfo5.f87306g);
                string = getString(R.string.a7h, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
            } else {
                string = "";
            }
            textView3.setText(string);
            TextView textView4 = this.f87378s;
            if (textView4 == null) {
                o.o("endTimeTv");
                throw null;
            }
            BackupRangeInfo backupRangeInfo6 = this.f87369g;
            if (backupRangeInfo6 == null) {
                o.o("rangeInfo");
                throw null;
            }
            if (backupRangeInfo6.f87307h > 0) {
                Calendar calendar2 = Calendar.getInstance();
                BackupRangeInfo backupRangeInfo7 = this.f87369g;
                if (backupRangeInfo7 == null) {
                    o.o("rangeInfo");
                    throw null;
                }
                calendar2.setTimeInMillis(backupRangeInfo7.f87307h);
                string2 = getString(R.string.a7h, Integer.valueOf(calendar2.get(1)), Integer.valueOf(calendar2.get(2) + 1), Integer.valueOf(calendar2.get(5)));
            } else {
                string2 = getString(R.string.mz_);
            }
            textView4.setText(string2);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dwa;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == 0 || intent == null) {
            return;
        }
        if (i16 == 126) {
            String[] stringArrayExtra = intent.getStringArrayExtra("Select_Contact");
            if (stringArrayExtra == null) {
                m2.s("MicroMsg.BackupRangeManagerUI", "Fail to get selected contact list", null);
                return;
            }
            BackupRangeInfo backupRangeInfo = this.f87369g;
            if (backupRangeInfo == null) {
                o.o("rangeInfo");
                throw null;
            }
            backupRangeInfo.f87305f.clear();
            BackupRangeInfo backupRangeInfo2 = this.f87369g;
            if (backupRangeInfo2 != null) {
                h0.v(backupRangeInfo2.f87305f, stringArrayExtra);
                return;
            } else {
                o.o("rangeInfo");
                throw null;
            }
        }
        if (i16 != 127) {
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
        if (stringArrayListExtra == null) {
            m2.s("MicroMsg.BackupRangeManagerUI", "fail to get selected label list", null);
            return;
        }
        BackupRangeInfo backupRangeInfo3 = this.f87369g;
        if (backupRangeInfo3 == null) {
            o.o("rangeInfo");
            throw null;
        }
        backupRangeInfo3.f87304e.clear();
        BackupRangeInfo backupRangeInfo4 = this.f87369g;
        if (backupRangeInfo4 == null) {
            o.o("rangeInfo");
            throw null;
        }
        ArrayList arrayList = new ArrayList(d0.q(stringArrayListExtra, 10));
        for (String str : stringArrayListExtra) {
            o.d(str);
            arrayList.add(Integer.valueOf(Integer.parseInt(str)));
        }
        backupRangeInfo4.f87304e.addAll(arrayList);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BackupRangeInfo backupRangeInfo = this.f87368f;
        if (backupRangeInfo == null) {
            o.o("originalRange");
            throw null;
        }
        BackupRangeInfo backupRangeInfo2 = this.f87369g;
        if (backupRangeInfo2 == null) {
            o.o("rangeInfo");
            throw null;
        }
        if (o.b(backupRangeInfo, backupRangeInfo2)) {
            m2.j("MicroMsg.BackupRangeManagerUI", "Content not changed, skip showing dialog.", null);
            N6();
            return;
        }
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(getString(R.string.myu));
        r1Var.j(getString(R.string.bgk));
        r1Var.n(getString(R.string.bgl));
        r1Var.a(true);
        r1Var.b(new sh1.b(this));
        r1Var.o();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean booleanExtra;
        BackupRangeInfo backupRangeInfoA;
        super.onCreate(bundle);
        setMMTitle(R.string.mxy);
        setBackBtnVisible(false);
        getController().y0(getString(R.string.mvh), new Runnable() { // from class: sh1.e
            @Override // java.lang.Runnable
            public final void run() {
                Calendar calendar = BackupRangeManagerUI.f87366u;
                this.f356202d.N6();
            }
        });
        View viewFindViewById = findViewById(R.id.s2s);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87370h = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f42971s33);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87371i = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.s2q);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87372m = (WeImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f42968s30);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87373n = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f42970s32);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87374o = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.s36);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f87376q = (MMSwitchBtn) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.s37);
        o.f(viewFindViewById7, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById7;
        this.f87375p = linearLayout;
        View viewFindViewById8 = linearLayout.findViewById(R.id.f42973s35);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f87377r = (TextView) viewFindViewById8;
        LinearLayout linearLayout2 = this.f87375p;
        if (linearLayout2 == null) {
            o.o("timeSubMenu");
            throw null;
        }
        View viewFindViewById9 = linearLayout2.findViewById(R.id.s2w);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f87378s = (TextView) viewFindViewById9;
        ((LinearLayout) findViewById(R.id.s2r)).setOnClickListener(new sh1.f(this));
        ((LinearLayout) findViewById(R.id.f42969s31)).setOnClickListener(new sh1.g(this));
        ((LinearLayout) findViewById(R.id.s2p)).setOnClickListener(new sh1.h(this));
        LinearLayout linearLayout3 = this.f87374o;
        if (linearLayout3 == null) {
            o.o("specificConvSubMenu");
            throw null;
        }
        ((LinearLayout) linearLayout3.findViewById(R.id.s2z)).setOnClickListener(new sh1.i(this));
        LinearLayout linearLayout4 = this.f87374o;
        if (linearLayout4 == null) {
            o.o("specificConvSubMenu");
            throw null;
        }
        ((LinearLayout) linearLayout4.findViewById(R.id.s2y)).setOnClickListener(new j(this));
        MMSwitchBtn mMSwitchBtn = this.f87376q;
        if (mMSwitchBtn == null) {
            o.o("timeMenuSwt");
            throw null;
        }
        mMSwitchBtn.setSwitchListener(new l(this));
        setResult(0);
        addTextOptionMenu(0, getString(R.string.mwh), new m(this), null, xa.GREEN);
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f87367e = longExtra;
        if (longExtra != -1) {
            com.tencent.wechat.aff.affroam.g gVarK = q0.f87256a.k(longExtra);
            if (gVarK == null) {
                m2.e("MicroMsg.BackupRangeManagerUI", "[onCreate] Fail to get package info by pkgId=" + this.f87367e, null);
                N6();
                return;
            }
            booleanExtra = (gVarK.f202446m & 1) != 0;
            z1.a(z1.f87555a, x1.f87514q, gVarK, null, null, null, null, 60, null);
            ih1.a aVar = BackupRangeInfo.CREATOR;
            com.tencent.wechat.aff.affroam.i iVar = gVarK.f202445i;
            o.f(iVar, "getBackupRange(...)");
            backupRangeInfoA = aVar.a(iVar);
        } else {
            booleanExtra = getIntent().getBooleanExtra("autoBackupEnable", false);
            m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87514q, null);
            RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
            roamBackupRecoverReport28098Struct.f57142d = 3L;
            roamBackupRecoverReport28098Struct.f57143e = 1L;
            roamBackupRecoverReport28098Struct.k();
            Object parcelableExtra = getIntent().getParcelableExtra("convParcelRange");
            if (parcelableExtra == null) {
                m2.e("MicroMsg.BackupRangeManagerUI", "[onCreate] create new range", null);
                parcelableExtra = new BackupRangeInfo(null, null, null, 0L, 0L, 31, null);
            }
            backupRangeInfoA = (BackupRangeInfo) parcelableExtra;
        }
        this.f87368f = backupRangeInfoA;
        BackupRangeInfo backupRangeInfo = new BackupRangeInfo(backupRangeInfoA.f87303d, new ArrayList(backupRangeInfoA.f87304e), new ArrayList(backupRangeInfoA.f87305f), backupRangeInfoA.f87306g, backupRangeInfoA.f87307h);
        this.f87369g = backupRangeInfo;
        if (backupRangeInfo.f87306g > 0 || backupRangeInfo.f87307h > 0) {
            MMSwitchBtn mMSwitchBtn2 = this.f87376q;
            if (mMSwitchBtn2 == null) {
                o.o("timeMenuSwt");
                throw null;
            }
            mMSwitchBtn2.setCheck(true);
            LinearLayout linearLayout5 = this.f87375p;
            if (linearLayout5 == null) {
                o.o("timeSubMenu");
                throw null;
            }
            linearLayout5.setVisibility(0);
        }
        BackupRangeInfo backupRangeInfo2 = this.f87368f;
        if (backupRangeInfo2 == null) {
            o.o("originalRange");
            throw null;
        }
        this.f87379t = backupRangeInfo2.f87306g > 0;
        BackupRangeInfo backupRangeInfo3 = this.f87369g;
        if (backupRangeInfo3 == null) {
            o.o("rangeInfo");
            throw null;
        }
        if (backupRangeInfo3.f87303d == ih1.b.f270016e) {
            LinearLayout linearLayout6 = this.f87374o;
            if (linearLayout6 == null) {
                o.o("specificConvSubMenu");
                throw null;
            }
            linearLayout6.setVisibility(0);
            WeImageView weImageView = this.f87373n;
            if (weImageView == null) {
                o.o("specificIndicatorIv");
                throw null;
            }
            weImageView.setImageResource(R.raw.arrow_up);
        } else {
            LinearLayout linearLayout7 = this.f87374o;
            if (linearLayout7 == null) {
                o.o("specificConvSubMenu");
                throw null;
            }
            linearLayout7.setVisibility(8);
            WeImageView weImageView2 = this.f87373n;
            if (weImageView2 == null) {
                o.o("specificIndicatorIv");
                throw null;
            }
            weImageView2.setImageResource(R.raw.arrow_down);
        }
        LinearLayout linearLayout8 = this.f87375p;
        if (linearLayout8 == null) {
            o.o("timeSubMenu");
            throw null;
        }
        ((LinearLayout) linearLayout8.findViewById(R.id.f42972s34)).setOnClickListener(new sh1.c(this));
        LinearLayout linearLayout9 = this.f87375p;
        if (linearLayout9 == null) {
            o.o("timeSubMenu");
            throw null;
        }
        LinearLayout linearLayout10 = (LinearLayout) linearLayout9.findViewById(R.id.s2v);
        if (!booleanExtra) {
            linearLayout10.setOnClickListener(new sh1.d(this));
            return;
        }
        linearLayout10.setAlpha(0.5f);
        BackupRangeInfo backupRangeInfo4 = this.f87369g;
        if (backupRangeInfo4 == null) {
            o.o("rangeInfo");
            throw null;
        }
        backupRangeInfo4.f87307h = 0L;
        ((TextView) findViewById(R.id.s2u)).setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O6();
        M6();
    }
}
