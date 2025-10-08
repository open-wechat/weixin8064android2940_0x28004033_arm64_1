package com.tencent.mm.feature.appmsg.ui;

import android.content.Intent;
import b45.d0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r3;
import ds2.b0;
import ds2.r;
import et.g;
import et.k;
import et.p;
import et.q;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qn4.c;
import rd5.t0;
import rs.f;
import sn0.g0;
import tv.y;
import tw4.e1;
import uv.f0;
import vy4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/feature/appmsg/ui/RecordDetailUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "feature-appmsg_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RecordDetailUI extends MMSecDataActivity {
    public static final void L6(RecordDetailUI recordDetailUI, i8 i8Var) {
        recordDetailUI.getClass();
        if (i8Var == null) {
            return;
        }
        ((b0) n0.c(b0.class)).getClass();
        r rVar = new r();
        rVar.f215817b = 1001;
        a aVar = new a();
        long msgId = i8Var.getMsgId();
        int i16 = aVar.f25376d;
        aVar.set(i16 + 0, Long.valueOf(msgId));
        String strV0 = i8Var.V0();
        o.f(strV0, "getTalker(...)");
        aVar.set(i16 + 1, strV0);
        c cVar = new c();
        String strX1 = i8Var.X1();
        if (strX1 == null) {
            strX1 = "";
        }
        cVar.fromXml(strX1);
        aVar.p(cVar);
        ((d0) ((b0) n0.c(b0.class))).da(recordDetailUI, aVar, rVar);
        ((y) ((f0) n0.c(f0.class))).db(5);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ead;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra = getIntent().getStringExtra("params");
        if (stringExtra == null) {
            finish();
            return;
        }
        f fVar = new f();
        fVar.fromJsonStr(stringExtra);
        String stringExtra2 = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
        String stringExtra3 = intent != null ? intent.getStringExtra("custom_send_text") : null;
        if (x8.K0(stringExtra2)) {
            m2.s("MicroMsg.RecordDetailUI", "want to send record msg, but toUser is null", null);
            return;
        }
        i8 i8VarN = g0.U0.n(fVar.t(), fVar.p());
        if (i8VarN == null || i8VarN.getMsgId() != fVar.p()) {
            m2.s("MicroMsg.RecordDetailUI", "want to send record msg, but message info is null", null);
            return;
        }
        r3 r3VarP = e1.P(getContext(), "", getString(R.string.yb), true, false, null);
        o.f(r3VarP, "showProgressDlg(...)");
        ((t0) t0.f344539d).g(new at.c(stringExtra2, stringExtra3, i8VarN, r3VarP));
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x017d  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.appmsg.ui.RecordDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(k.class);
        set.add(q.class);
        set.add(p.class);
        set.add(g.class);
    }
}
