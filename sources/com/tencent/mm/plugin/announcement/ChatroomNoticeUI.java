package com.tencent.mm.plugin.announcement;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.autogen.mmdata.rpt.GroupNoticeInfoStruct;
import com.tencent.mm.autogen.mmdata.rpt.ViewRoomDescTipsStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.k1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.xa;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import nt0.s1;
import nt0.w1;
import nt0.x1;
import qp4.m1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import tw4.e1;
import tw4.u7;
import vz1.d2;
import wq4.bm0;
import wq4.kp5;

/* loaded from: classes7.dex */
public class ChatroomNoticeUI extends EditorUI implements u0 {

    /* renamed from: y0, reason: collision with root package name */
    public static final /* synthetic */ int f70316y0 = 0;
    public String L;
    public String M;
    public int N;
    public LinearLayout P;
    public boolean Q;
    public boolean R;
    public String S;
    public String T;
    public String U;
    public long V;
    public r3 W;
    public boolean Z;
    public boolean X = false;
    public final IListener Y = new IListener<RevokeMsgEvent>(this) { // from class: com.tencent.mm.plugin.announcement.ChatroomNoticeUI.1
        {
            this.__eventId = 675629679;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            Map mapC;
            RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
            if (!x8.K0(revokeMsgEvent.f52060g.f212654f)) {
                ChatroomNoticeUI chatroomNoticeUI = ChatroomNoticeUI.this;
                if (!chatroomNoticeUI.X && (mapC = da.c(chatroomNoticeUI.T, "favitem", null)) != null && revokeMsgEvent.f52060g.f212654f.equalsIgnoreCase((String) mapC.get(".favitem.announcement_id"))) {
                    Intent intent = chatroomNoticeUI.getIntent();
                    intent.putExtra("annoucement_revoke", true);
                    ChatroomNoticeUI chatroomNoticeUI2 = ChatroomNoticeUI.this;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(chatroomNoticeUI2, arrayList.toArray(), "com/tencent/mm/plugin/announcement/ChatroomNoticeUI$1", "callback", "(Lcom/tencent/mm/autogen/events/RevokeMsgEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    chatroomNoticeUI2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(chatroomNoticeUI2, "com/tencent/mm/plugin/announcement/ChatroomNoticeUI$1", "callback", "(Lcom/tencent/mm/autogen/events/RevokeMsgEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
            return false;
        }
    };

    /* renamed from: p0, reason: collision with root package name */
    public Boolean f70317p0 = null;

    /* renamed from: x0, reason: collision with root package name */
    public String f70318x0 = null;

    public static void e7(ChatroomNoticeUI chatroomNoticeUI) {
        NestedScrollView nestedScrollView = (NestedScrollView) chatroomNoticeUI.findViewById(R.id.f38995i);
        nestedScrollView.t(0 - nestedScrollView.getScrollX(), chatroomNoticeUI.P.getHeight() - nestedScrollView.getScrollY(), 100, false);
        nestedScrollView.postDelayed(new f(chatroomNoticeUI, nestedScrollView), 100L);
        chatroomNoticeUI.updateOptionMenuText(0, chatroomNoticeUI.getString(R.string.f46412v5));
        chatroomNoticeUI.updateOptionMenuStyle(0, xa.GREEN);
        chatroomNoticeUI.enableOptionMenu(false);
        chatroomNoticeUI.j7(3);
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI
    public long O6() {
        return 4580249617L;
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI
    public bm0 P6(d2 d2Var) {
        String strS = w1.s();
        bm0 bm0Var = new bm0();
        bm0Var.e(strS);
        bm0Var.j(this.L);
        bm0Var.g(d2Var.field_sourceType);
        boolean z16 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        bm0Var.i(f7());
        return bm0Var;
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, up1.a
    public void T3() {
        enableOptionMenu(0, true);
        this.Z = true;
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI
    public void T6(String str, String str2, boolean z16) {
        this.S = str;
        String strReplace = str2.replace("<favitem", "<group_notice_item");
        this.T = strReplace;
        this.T = strReplace.replace("favitem>", "group_notice_item>");
        m2.j("MicroMsg.ChatroomNoticeUI", "onContentSave. digest:%b, content:%b, isPureText:%b", Boolean.valueOf(x8.K0(str)), Boolean.valueOf(x8.K0(str2)), Boolean.valueOf(z16));
        kp5 kp5Var = new kp5();
        kp5Var.f403328d = this.L;
        kp5Var.f403329e = this.S;
        kp5Var.f403331g = this.T;
        kp5Var.f403334m = z16 ? 1 : 0;
        kp5Var.b().j().m(this).s(new a(this));
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, up1.a
    public void Z4(int i16) {
        super.Z4(i16);
        enableOptionMenu(0, true);
        this.Z = true;
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, sp1.a
    public void a3(TextView textView) {
        j1.i();
        Bundle bundleA = k1.a(true, vt0.d.a(((u1) ((i3) j1.s(i3.class))).fa().n(this.L, true).h1()));
        bundleA.putInt("geta8key_scene", 31);
        bundleA.putString("geta8key_username", this.L);
        bundleA.putString("msgUsername", this.U);
        ((w90.e) ((x90.x) n0.c(x90.x.class))).ob(textView, 1, bundleA, null, x90.x.f421566i1);
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, up1.a
    public void f3(int i16, long j16) {
        super.f3(i16, j16);
        enableOptionMenu(0, true);
        this.Z = true;
    }

    public final String f7() {
        if (this.f70318x0 == null) {
            this.f70318x0 = rj.k.g((w1.s() + this.L + System.currentTimeMillis()).getBytes());
        }
        return this.f70318x0;
    }

    public final void g7() {
        if (!this.Q && !this.R) {
            setResult(0);
            finish();
            return;
        }
        if (!this.Z) {
            setResult(0);
            finish();
            return;
        }
        r1 r1Var = new r1(this);
        r1Var.g(getString(R.string.i3s));
        r1Var.m(R.string.i3u);
        r1Var.l(new o(this));
        r1Var.j(getString(R.string.i3t));
        r1Var.i(new n(this));
        r1Var.o();
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44514sl;
    }

    public final boolean h7() {
        Boolean bool = this.f70317p0;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strG = s1.g(this.L);
        Map mapC = da.c(this.T, "favitem", null);
        if (mapC == null) {
            this.f70317p0 = Boolean.TRUE;
            return true;
        }
        String str = (String) mapC.get(".favitem.source.$sourceid");
        if (!x8.K0(str) && !x8.K0(strG) && strG.contains(str)) {
            this.f70317p0 = Boolean.TRUE;
            return true;
        }
        if (!x8.K0(str)) {
            this.f70317p0 = Boolean.FALSE;
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(Math.abs(s1.f(this.L) - this.V) < 5);
        this.f70317p0 = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public final void i7(int i16, int i17, String str) {
        r3 r3Var = this.W;
        if (r3Var != null && r3Var.isShowing()) {
            this.W.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.ChatroomNoticeUI", "dz[handleSetNoticeFailed:%s]", str);
            tl.a aVarB = tl.a.b(str);
            if (aVarB != null) {
                aVarB.d(this, new e(this));
            } else {
                e1.S(getContext(), getString(R.string.i68));
            }
            m2.s("MicroMsg.ChatroomNoticeUI", "dz[onSceneEnd : set announcement failed:%d %d %s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        m2.j("MicroMsg.ChatroomNoticeUI", "dz[onSceneEnd : set announcement successfully!]", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 15L, 1L, true);
        u7.h(this, getString(R.string.i66));
        Intent intent = new Intent();
        intent.putExtra("room_name", this.M);
        intent.putExtra("room_notice", this.S);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(R.string.i5r);
        setNavigationbarColor(getResources().getColor(R.color.aaw));
        getWindow().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.aaw)));
        addTextOptionMenu(0, getString(R.string.f46352te), new g(this), null, xa.BLACK);
        j1.i();
        k1.a(true, vt0.d.a(((u1) ((i3) j1.s(i3.class))).fa().n(this.L, true).h1())).putInt("geta8key_scene", 31);
        boolean zH7 = h7();
        boolean booleanExtra = getIntent().getBooleanExtra("room_notice_reedit", false);
        boolean z16 = this.Q;
        if ((!z16 && !this.R) || (!zH7 && !booleanExtra)) {
            if (!z16 && !this.R && zH7) {
                View viewFindViewById = findViewById(R.id.m76);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/announcement/ChatroomNoticeUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/announcement/ChatroomNoticeUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            removeOptionMenu(0);
        }
        if (booleanExtra) {
            ((t0) t0.f344539d).p(new h(this));
        }
        this.P = (LinearLayout) findViewById(R.id.gyx);
        if (x8.K0(this.S)) {
            this.P.setVisibility(8);
        } else {
            TextView textView = (TextView) this.P.findViewById(R.id.kfj);
            if (this.V != 0) {
                textView.setVisibility(0);
                textView.setText(m1.d("yyyy-MM-dd HH:mm", this.V));
            } else {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) this.P.findViewById(R.id.kfe);
            p53.u0 u0Var = (p53.u0) n0.c(p53.u0.class);
            String str = this.U;
            ((o53.a) u0Var).getClass();
            String strC = x1.c(str);
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            float textSize = textView2.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strC, textSize));
            ImageView imageView = (ImageView) this.P.findViewById(R.id.kfd);
            String str2 = this.U;
            if (x8.K0(str2)) {
                imageView.setImageResource(R.drawable.bhm);
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(imageView, str2);
            }
        }
        if (x8.K0(this.S) && x8.K0(this.T)) {
            updateOptionMenuText(0, getContext().getString(R.string.f46412v5));
            updateOptionMenuStyle(0, xa.GREEN);
            if (this.Z) {
                enableOptionMenu(true);
            } else {
                enableOptionMenu(false);
            }
        }
        ((t0) t0.f344539d).a(new j(this));
    }

    public final void j7(int i16) {
        long j16;
        ViewRoomDescTipsStruct viewRoomDescTipsStruct = new ViewRoomDescTipsStruct();
        viewRoomDescTipsStruct.p(this.L);
        viewRoomDescTipsStruct.f58715f = this.N;
        if (this.Q) {
            j16 = 1;
        } else {
            j16 = this.R ? 2 : 3;
        }
        viewRoomDescTipsStruct.f58714e = j16;
        viewRoomDescTipsStruct.q("" + this.V);
        viewRoomDescTipsStruct.f58716g = (long) i16;
        viewRoomDescTipsStruct.k();
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, up1.a
    public void l0(int i16, int i17) {
        super.l0(i16, i17);
        enableOptionMenu(0, true);
        this.Z = true;
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, IOException {
        long j16;
        this.L = getIntent().getStringExtra("RoomInfo_Id");
        this.S = getIntent().getStringExtra("room_notice");
        String stringExtra = getIntent().getStringExtra("room_notice_xml");
        this.T = stringExtra;
        if (x8.K0(stringExtra)) {
            this.T = this.S;
        }
        String str = this.T;
        if (str == null) {
            str = "";
        }
        this.T = str;
        this.U = getIntent().getStringExtra("room_notice_editor");
        this.V = getIntent().getLongExtra("room_notice_publish_time", 0L);
        this.M = getIntent().getStringExtra("room_name");
        this.N = getIntent().getIntExtra("room_member_count", 0);
        this.Q = getIntent().getBooleanExtra("Is_RoomOwner", false);
        this.R = getIntent().getBooleanExtra("Is_RoomManager", false);
        getIntent().putExtra("KEY_EDITABLE", x8.K0(this.T));
        String strReplace = this.T.replace("<group_notice_item", "<favitem");
        this.T = strReplace;
        this.T = strReplace.replace("group_notice_item>", "favitem>");
        getIntent().putExtra("KEY_CONTENT_XML", this.T);
        getIntent().putExtra("KEY_CONTENT_PURE_TEXT", !this.T.trim().startsWith("<favitem"));
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 0L, 1L, true);
        initView();
        setBackBtn(new k(this));
        if (isSupportNavigationSwipeBack()) {
            getSwipeBackLayout().setEnableGesture(false);
        }
        ViewRoomDescTipsStruct viewRoomDescTipsStruct = new ViewRoomDescTipsStruct();
        viewRoomDescTipsStruct.p(this.L);
        viewRoomDescTipsStruct.f58715f = this.N;
        boolean z16 = this.Q;
        if (z16) {
            j16 = 1;
        } else {
            j16 = z16 ? 2 : 0;
        }
        viewRoomDescTipsStruct.f58714e = j16;
        viewRoomDescTipsStruct.q("" + this.V);
        viewRoomDescTipsStruct.f58716g = 1L;
        viewRoomDescTipsStruct.k();
        this.Y.alive();
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r3 r3Var = this.W;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.W.dismiss();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            super.onKeyDown(i16, keyEvent);
            return false;
        }
        m2.j("MicroMsg.ChatroomNoticeUI", "press back.", null);
        g7();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (getIntent().getBooleanExtra("annoucement_revoke", false)) {
            e1.D(this, getString(R.string.f45975i3), null, getString(R.string.f46478x1), false, new l(this));
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 993) {
            i7(i16, i17, str);
        } else {
            m2.s("MicroMsg.ChatroomNoticeUI", "error cgi type callback:[%d]", Integer.valueOf(n1Var.getType()));
        }
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(q.class);
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, up1.a
    public void u0(long j16) {
        long j17;
        int i16 = j16 == 1 ? 4 : j16 == 16 ? 1 : j16 == 65536 ? 2 : j16 == 4096 ? 3 : 0;
        GroupNoticeInfoStruct groupNoticeInfoStruct = new GroupNoticeInfoStruct();
        groupNoticeInfoStruct.f55553d = groupNoticeInfoStruct.b("ChatName", this.L, true);
        if (this.Q) {
            j17 = 1;
        } else {
            j17 = this.R ? 2 : 3;
        }
        groupNoticeInfoStruct.f55554e = j17;
        groupNoticeInfoStruct.f55555f = this.N;
        groupNoticeInfoStruct.f55556g = x8.K0(this.T) ? 1L : 2L;
        groupNoticeInfoStruct.f55557h = groupNoticeInfoStruct.b("NoticeId", f7(), true);
        groupNoticeInfoStruct.f55558i = i16;
        groupNoticeInfoStruct.k();
    }

    @Override // com.tencent.mm.plugin.component.editor.EditorUI, up1.a
    public void y1(int i16) {
        super.y1(i16);
        enableOptionMenu(0, true);
        this.Z = true;
    }
}
