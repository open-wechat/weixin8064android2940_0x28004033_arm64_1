package com.tencent.mm.ui;

import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import dl.f00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.de3;
import wq4.p56;

/* loaded from: classes7.dex */
public class ServiceNotifySettingsUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p */
    public static final /* synthetic */ int f185466p = 0;

    /* renamed from: e */
    public MMSwitchBtn f185467e;

    /* renamed from: f */
    public ListView f185468f;

    /* renamed from: g */
    public mh f185469g;

    /* renamed from: h */
    public com.tencent.mm.ui.widget.dialog.r3 f185470h;

    /* renamed from: i */
    public DataSetObserver f185471i;

    /* renamed from: m */
    public int f185472m;

    /* renamed from: n */
    public String f185473n;

    /* renamed from: o */
    public String f185474o;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cki;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f185472m = intent.getIntExtra("mode", 0);
        this.f185473n = intent.getStringExtra("scene_id");
        this.f185474o = intent.getStringExtra("from_scene");
        intent.putExtra("scene_id", this.f185473n);
        String stringExtra = intent.getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (TextUtils.isEmpty(stringExtra)) {
            setMMTitle(R.string.hdg);
        } else {
            setMMTitle(stringExtra);
        }
        setBackBtn(new bh(this));
        this.f185467e = (MMSwitchBtn) findViewById(R.id.btf);
        this.f185468f = (ListView) findViewById(R.id.i3y);
        ((TextView) findViewById(R.id.i3_)).setText(this.f185472m == 1 ? R.string.hch : R.string.hce);
        ((TextView) findViewById(R.id.ob6)).setText(this.f185472m == 1 ? R.string.hcj : R.string.hcl);
        if (this.f185472m == 0) {
            View viewFindViewById = findViewById(R.id.p5b);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/ServiceNotifySettingsUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/ServiceNotifySettingsUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById.findViewById(R.id.p5a);
            mMSwitchBtn.setCheck(nt0.n8.b().q().o(com.tencent.mm.storage.y2.USERINFO_SUBSCRIBEMSG_VOICE_BROADCAST_BOOLEAN, true));
            mMSwitchBtn.setSwitchListener(new ch(this));
        }
        mh mhVar = new mh(this, getLayoutInflater(), this.f185472m, this.f185473n);
        this.f185469g = mhVar;
        this.f185468f.setAdapter((ListAdapter) mhVar);
        dh dhVar = new dh(this);
        this.f185471i = dhVar;
        this.f185469g.registerDataSetObserver(dhVar);
        if (this.f185472m == 1) {
            nt0.n8.e().a(1145, this);
            com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
            ((vt0.a) ((vt0.h0) bv4.n0.c(vt0.h0.class))).getClass();
            s1VarE.g(new vt0.t0(12));
            this.f185470h = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new eh(this));
        }
        MMSwitchBtn mMSwitchBtn2 = this.f185467e;
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC;
        if (this.f185472m == 1) {
            y2Var = com.tencent.mm.storage.y2.USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC;
        }
        mMSwitchBtn2.setCheck(nt0.n8.b().q().o(y2Var, true));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        nt0.n8.e().s(1145, this);
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC;
        boolean zO = nt0.n8.b().q().o(this.f185472m == 1 ? com.tencent.mm.storage.y2.USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC : y2Var, true);
        boolean z16 = this.f185467e.f197967x != zO;
        LinkedList linkedList = new LinkedList();
        if (z16) {
            p56 p56Var = new p56();
            p56Var.f407132e = this.f185467e.f197967x ? 1 : 0;
            p56Var.f407131d = this.f185472m == 1 ? 2 : 0;
            linkedList.add(p56Var);
            boolean z17 = !zO;
            if (this.f185472m == 1) {
                y2Var = com.tencent.mm.storage.y2.USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC;
                mh0.g.f304931a.i("USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC", z17);
            } else {
                mh0.g.f304931a.i("USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC", z17);
            }
            nt0.n8.b().q().x(y2Var, Boolean.valueOf(z17));
            ((tq.b) com.tencent.mm.sdk.event.q.f181913a.a(tq.b.class)).B3(new Object());
            if (this.f185472m == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13798, Integer.valueOf(p56Var.f407132e == 1 ? 3 : 2), "", 0, this.f185473n, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13796, Integer.valueOf(p56Var.f407132e == 1 ? 11 : 10), "", "", 0, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
            }
            if ("scene_service_notify_conversation".equals(this.f185474o)) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[10];
                objArr[0] = 3;
                objArr[1] = null;
                objArr[2] = Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1());
                objArr[3] = null;
                objArr[4] = null;
                objArr[5] = 0;
                objArr[6] = 0;
                objArr[7] = Integer.valueOf(this.f185467e.f197967x ? 1 : 2);
                objArr[8] = 0;
                objArr[9] = pz4.o0.f332003b;
                g0Var.c(21825, objArr);
            }
        }
        int i16 = this.f185472m == 1 ? 2 : 1;
        LinkedList linkedList2 = this.f185469g.f196000i;
        if (linkedList2 != null && !linkedList2.isEmpty()) {
            int i17 = this.f185472m != 1 ? 1 : 3;
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                kh khVar = (kh) it.next();
                p56 p56Var2 = new p56();
                p56Var2.f407133f = khVar.f195881a;
                p56Var2.f407131d = i17;
                p56Var2.f407132e = 1;
                linkedList.add(p56Var2);
                UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
                String str = khVar.f195881a;
                f00 f00Var = updateWxaOptionsEvent.f52268g;
                f00Var.f212766a = str;
                f00Var.f212767b = 2;
                f00Var.f212768c = i16;
                updateWxaOptionsEvent.e();
            }
        }
        if (!linkedList.isEmpty()) {
            nt0.n8.e().a(1176, new fh(this, z16, zO, linkedList, i16));
            com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
            ((vt0.a) ((vt0.h0) bv4.n0.c(vt0.h0.class))).getClass();
            s1VarE.g(new vt0.s0(linkedList));
        }
        this.f185469g.unregisterDataSetObserver(this.f185471i);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f185470h;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifySettingsUI", "onSceneEnd(GetServiceNotifyOptions), errType : %s, errCode : %s, errMsg : %s.", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            tw4.u7.makeText(this, R.string.hcs, 0).show();
            return;
        }
        de3 de3Var = (de3) ((vt0.t0) ((vt0.i0) n1Var)).f385991d.f66621b.f66604a;
        if (this.f185472m == 1) {
            this.f185467e.setCheck(de3Var.f397303f);
        } else {
            this.f185467e.setCheck(de3Var.f397301d);
        }
        runOnUiThread(new gh(this, de3Var));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.addAll(super.importUIComponents());
        hashSet.add(ah.class);
    }
}
