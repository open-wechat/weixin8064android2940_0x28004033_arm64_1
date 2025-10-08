package com.tencent.mm.ui.bizchat;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import bu0.d2;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.a5;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import com.tencent.mm.ui.widget.dialog.r3;
import cu0.a0;
import cu0.g0;
import java.util.HashMap;
import nt0.x1;
import p53.u0;
import tw4.e1;
import xp4.i1;
import xw4.c1;
import xw4.l0;
import xw4.m0;
import xw4.o0;
import xw4.q0;

@tw4.a(19)
/* loaded from: classes7.dex */
public class BizChatSelectConversationUI extends MMBaseSelectContactUI implements d2 {
    public static final /* synthetic */ int I = 0;
    public TextView F;
    public a0 G;
    public String D = null;
    public int E = 0;
    public r3 H = null;

    @Override // bu0.d2
    public void I1(int i16, n1 n1Var) {
        r3 r3Var = this.H;
        if (r3Var != null && r3Var.isShowing()) {
            this.H.dismiss();
            this.H = null;
        }
        if (n1Var.getType() == 1355) {
            cu0.h hVarO0 = x2.ya().O0(((g0) n1Var).K().f402114e.f402720d.f402388d);
            if (hVarO0 == null) {
                co.a.makeText(a3.f181960a, getString(R.string.i3x), 0).show();
            } else {
                n7(this.D, hVarO0.field_bizChatLocalId, hVarO0.field_chatName);
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        o7();
        return new c1(this, null, false, this.D);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        o7();
        return new a5(this, null, false, this.D);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        u0 u0Var = (u0) n0.c(u0.class);
        String str = this.D;
        ((o53.a) u0Var).getClass();
        return x1.c(str);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 < this.f193522e.getHeaderViewsCount()) {
            m2.j("MicroMsg.BizChatSelectConversationUI", "Click HeaderView position=%d", Integer.valueOf(i16));
            return;
        }
        if (!(this.f193522e.getAdapter().getItem(i16) instanceof xw4.i)) {
            m2.s("MicroMsg.BizChatSelectConversationUI", "Click HeaderView not BizChatConvDataItem", null);
            return;
        }
        xw4.i iVar = (xw4.i) this.f193522e.getAdapter().getItem(i16);
        if (iVar == null) {
            return;
        }
        String str = iVar.f193896y;
        long j17 = iVar.C;
        if (str == null || j17 == -1) {
            m2.j("MicroMsg.BizChatSelectConversationUI", "onclick err userName:%s,bizChatId:%s", str, Long.valueOf(j17));
        } else {
            n7(str, j17, iVar.f193895x);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        super.g7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
        if (this.F == null) {
            l0 l0Var = new l0(this);
            String string = getString(R.string.f48754ig4);
            View viewInflate = ad.b(this).inflate(R.layout.bik, (ViewGroup) null);
            viewInflate.setOnClickListener(l0Var);
            TextView textView = (TextView) viewInflate.findViewById(R.id.f40569ci2);
            textView.setText(string);
            listView.addHeaderView(viewInflate);
            this.F = textView;
        }
        this.F.setVisibility(i16);
    }

    public final void n7(String str, long j16, CharSequence charSequence) {
        m2.j("MicroMsg.BizChatSelectConversationUI", "doClickUser=%s", str);
        int i16 = this.E;
        if (i16 != 2) {
            if (i16 == 1) {
                HashMap map = (HashMap) getIntent().getSerializableExtra("enterprise_extra_params");
                i1.j(getController(), (String) map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE), (String) map.get("img_url"), (String) map.get("desc"), null, true, getResources().getString(R.string.f46523ya), new o0(this, str, j16));
                return;
            }
            return;
        }
        if (getIntent().getBooleanExtra("enterprise_extra_params", true)) {
            i1.s(this.mController, j16, getString(R.string.i28), ((Object) charSequence) + "", null, getString(R.string.f46523ya), new m0(this, str, j16));
            return;
        }
        i1.s(this.mController, j16, getString(R.string.i28), ((Object) charSequence) + "", null, getString(R.string.f46523ya), new xw4.n0(this, str, j16));
    }

    public final void o7() {
        if (x8.K0(this.D)) {
            String stringExtra = getIntent().getStringExtra("enterprise_biz_name");
            this.D = stringExtra;
            if (x8.K0(stringExtra)) {
                m2.e("MicroMsg.BizChatSelectConversationUI", "brandUserName is null", null);
                finish();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r8, int r9, android.content.Intent r10) {
        /*
            r7 = this;
            super.onActivityResult(r8, r9, r10)
            r0 = -1
            if (r9 == r0) goto L7
            return
        L7:
            r9 = 1
            if (r8 == r9) goto Lb
            return
        Lb:
            java.lang.String r8 = "result_data"
            android.os.Bundle r8 = r10.getBundleExtra(r8)
            r10 = 0
            if (r8 == 0) goto L77
            java.lang.String r0 = "MicroMsg.BizChatSelectConversationUI"
            java.lang.String r1 = "bundle != null"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.String r0 = "enterprise_members"
            java.lang.String r8 = r8.getString(r0)
            wq4.jw2 r0 = new wq4.jw2
            r0.<init>()
            cu0.h r1 = new cu0.h
            r1.<init>()
            cu0.a0 r3 = r7.G
            if (r3 == 0) goto L33
            java.lang.String r3 = r3.field_addMemberUrl
            goto L34
        L33:
            r3 = r2
        L34:
            r1.field_addMemberUrl = r3
            java.lang.String r3 = r7.D
            r1.field_brandUserName = r3
            boolean r8 = cu0.r.a(r1, r8, r2, r0)
            if (r8 == 0) goto L77
            long r2 = r1.field_bizChatLocalId
            r4 = -1
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 == 0) goto L50
            java.lang.String r8 = r7.D
            java.lang.String r0 = r1.field_chatName
            r7.n7(r8, r2, r0)
            goto L78
        L50:
            cu0.y r8 = bu0.x2.ma()
            java.lang.String r1 = r7.D
            cu0.g0 r8 = r8.e(r1, r0, r7)
            r0 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r2 = r7.getString(r0)
            r0 = 2131755234(0x7f1000e2, float:1.9141342E38)
            java.lang.String r3 = r7.getString(r0)
            r4 = 1
            r5 = 1
            xw4.p0 r6 = new xw4.p0
            r6.<init>(r7, r8)
            r1 = r7
            com.tencent.mm.ui.widget.dialog.r3 r8 = tw4.e1.P(r1, r2, r3, r4, r5, r6)
            r7.H = r8
            goto L78
        L77:
            r9 = r10
        L78:
            if (r9 != 0) goto L88
            r8 = 2131774521(0x7f104c39, float:1.918046E38)
            java.lang.String r8 = r7.getString(r8)
            android.widget.Toast r8 = co.a.makeText(r7, r8, r10)
            r8.show()
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.bizchat.BizChatSelectConversationUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        a0 a0Var;
        super.onCreate(bundle);
        this.E = getIntent().getIntExtra("biz_chat_scene", 1);
        o7();
        String strG0 = x2.Ba().G0(this.D);
        a0 a0VarX0 = x2.Ba().x0(strG0);
        this.G = a0VarX0;
        Object[] objArr = new Object[3];
        objArr[0] = this.D;
        objArr[1] = strG0;
        objArr[2] = Boolean.valueOf(a0VarX0 == null);
        m2.j("MicroMsg.BizChatSelectConversationUI", "updateBizChatMyUserInfo: %s:%s,myBizChatUserInfo is null:%s", objArr);
        if (x8.K0(strG0) || (a0Var = this.G) == null || a0Var.D0() || x8.K0(this.G.field_addMemberUrl)) {
            x2.ma().h(this.D, this);
            this.H = e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new q0(this));
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
