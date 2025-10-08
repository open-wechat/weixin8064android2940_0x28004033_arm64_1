package com.tencent.mm.ui.contact;

import android.animation.ObjectAnimator;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MergeCursor;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordMsgNetSceneEvent;
import com.tencent.mm.autogen.mmdata.rpt.MvvmOptimizeReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.ShareRoomHistoryStatStruct;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.ic;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import dl.gq;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import nt0.kc;

/* loaded from: classes7.dex */
public class SelectContactUI extends MMBaseSelectContactUI implements com.tencent.mm.modelbase.u0, com.tencent.mm.ui.tools.w3 {

    /* renamed from: f2 */
    public static final /* synthetic */ int f193611f2 = 0;
    public dm.g C1;
    public ProgressDialog D;
    public int E;
    public String F;
    public String G;
    public dm.g G1;
    public TextView H;
    public boolean H1;
    public TextView I;
    public boolean I1;

    /* renamed from: J */
    public TextView f193612J;
    public TextView K;
    public TextView L;
    public TextView M;
    public String M1;
    public TextView N;
    public String N1;
    public String O1;
    public TextView P;
    public List Q;
    public List R;
    public List S;
    public int S1;
    public int U;
    public boolean V;
    public String W;
    public String X;
    public int Y;
    public com.tencent.mm.ui.tools.z3 Z;

    /* renamed from: a2 */
    public int f193613a2;

    /* renamed from: l1 */
    public ImageView f193618l1;

    /* renamed from: p0 */
    public RelativeLayout f193619p0;

    /* renamed from: p1 */
    public ImageView f193620p1;

    /* renamed from: q1 */
    public ProgressBar f193621q1;

    /* renamed from: r1 */
    public TextView f193622r1;

    /* renamed from: s1 */
    public Button f193623s1;

    /* renamed from: t1 */
    public boolean f193624t1;

    /* renamed from: u1 */
    public String f193625u1;

    /* renamed from: x0 */
    public LinearLayout f193628x0;

    /* renamed from: y0 */
    public ImageView f193630y0;
    public final Map T = new HashMap();

    /* renamed from: v1 */
    public int f193626v1 = 0;

    /* renamed from: w1 */
    public int f193627w1 = 0;

    /* renamed from: x1 */
    public ArrayList f193629x1 = null;

    /* renamed from: y1 */
    public long f193631y1 = -1;

    /* renamed from: z1 */
    public boolean f193632z1 = false;
    public boolean A1 = false;
    public Pair B1 = new Pair(new g73.a(-1, ""), Boolean.FALSE);
    public boolean D1 = false;
    public boolean E1 = false;
    public List F1 = new ArrayList();
    public boolean J1 = true;
    public boolean K1 = false;
    public boolean L1 = false;
    public String P1 = "";
    public String Q1 = UUID.randomUUID().toString();
    public long R1 = 0;
    public String T1 = null;
    public final IListener U1 = new IListener<RecordMsgNetSceneEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.contact.SelectContactUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1734631819;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
            RecordMsgNetSceneEvent recordMsgNetSceneEvent = (RecordMsgNetSceneEvent) iEvent;
            if (recordMsgNetSceneEvent != null) {
                gq gqVar = recordMsgNetSceneEvent.f52011g;
                long j16 = gqVar.f212952a;
                if (j16 != 0) {
                    Long lValueOf = Long.valueOf(j16);
                    SelectContactUI selectContactUI = SelectContactUI.this;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "RecordMsgNetSceneEvent msgId:%s netSceneMsgId:%s isSucc:%s", lValueOf, selectContactUI.B1.first, Boolean.valueOf(gqVar.f212953b));
                    if (gqVar.f212952a == ((g73.a) selectContactUI.B1.first).f236580a) {
                        if (gqVar.f212953b) {
                            selectContactUI.F7();
                        } else {
                            selectContactUI.C7(0, "send record error", gqVar.f212954c);
                        }
                    }
                }
            }
            return false;
        }
    };
    public final la V1 = new la(this, null);
    public long W1 = 0;
    public long X1 = 0;
    public ObjectAnimator Y1 = null;
    public boolean Z1 = false;

    /* renamed from: b2 */
    public final HashMap f193614b2 = new HashMap();

    /* renamed from: c2 */
    public final HashMap f193615c2 = new HashMap();

    /* renamed from: d2 */
    public final dm.j f193616d2 = new x9(this);

    /* renamed from: e2 */
    public final ka f193617e2 = new ka();

    /* renamed from: com.tencent.mm.ui.contact.SelectContactUI$1 */
    public class AnonymousClass1 extends IListener<RecordMsgNetSceneEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1734631819;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
            RecordMsgNetSceneEvent recordMsgNetSceneEvent = (RecordMsgNetSceneEvent) iEvent;
            if (recordMsgNetSceneEvent != null) {
                gq gqVar = recordMsgNetSceneEvent.f52011g;
                long j16 = gqVar.f212952a;
                if (j16 != 0) {
                    Long lValueOf = Long.valueOf(j16);
                    SelectContactUI selectContactUI = SelectContactUI.this;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "RecordMsgNetSceneEvent msgId:%s netSceneMsgId:%s isSucc:%s", lValueOf, selectContactUI.B1.first, Boolean.valueOf(gqVar.f212953b));
                    if (gqVar.f212952a == ((g73.a) selectContactUI.B1.first).f236580a) {
                        if (gqVar.f212953b) {
                            selectContactUI.F7();
                        } else {
                            selectContactUI.C7(0, "send record error", gqVar.f212954c);
                        }
                    }
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean n7(com.tencent.mm.ui.contact.SelectContactUI r8) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.SelectContactUI.n7(com.tencent.mm.ui.contact.SelectContactUI):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A7(java.lang.String r6, java.lang.String r7) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.SelectContactUI.A7(java.lang.String, java.lang.String):void");
    }

    public final void B7() {
        ((rd5.t0) rd5.t0.f344539d).B(new o9(this));
    }

    public final void C7(int i16, String str, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "triggerErrorCallback errCode:%s errMsg:%s", objArr);
        this.A1 = true;
        this.E1 = true;
        this.f193632z1 = false;
        this.D1 = false;
        B7();
        ((rd5.t0) rd5.t0.f344539d).B(new z9(this, str2));
        cp3.a aVarA = cp3.a.a();
        long jA = kc.a();
        long j16 = aVarA.f205214f;
        if (jA > j16) {
            aVarA.f205209a.f57454s = jA - j16;
        }
        cp3.a.a().f205217i++;
    }

    public final void D7() {
        if (h5.d(this.E, 64)) {
            List list = this.S;
            if (this.f193532r != null && list != null) {
                l7(((LinkedList) list).size());
            }
        }
        if (!h5.d(this.E, 64) || ((LinkedList) this.S).size() <= 0) {
            if (h5.d(this.E, 64) && h5.d(this.E, 4194304)) {
                E7(TextUtils.isEmpty(this.T1) ? getString(R.string.v5) : this.T1);
                s7(true);
                return;
            } else if (h5.d(this.E, 64) && h5.d(this.E, 262144) && ((LinkedList) this.S).size() == 0) {
                E7(TextUtils.isEmpty(this.T1) ? getString(R.string.v5) : this.T1);
                s7(false);
                return;
            } else {
                E7(TextUtils.isEmpty(this.T1) ? getString(R.string.v5) : this.T1);
                s7(true);
                return;
            }
        }
        E7((TextUtils.isEmpty(this.T1) ? getString(R.string.v5) : this.T1) + "(" + ((LinkedList) this.S).size() + ")");
        int intExtra = getIntent().getIntExtra("min_limit_num", 0);
        if (!h5.d(this.E, 262144)) {
            s7(true);
        } else if (((LinkedList) this.S).size() >= intExtra) {
            s7(true);
        } else {
            s7(false);
        }
    }

    public final void E7(String str) {
        if (this.Y == 1) {
            updateOptionMenuText(1, str);
        } else {
            this.f193623s1.setText(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F7() throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.SelectContactUI.F7():void");
    }

    public final List G7(List list) {
        LinkedList linkedList = new LinkedList();
        if (!rg0.j1.a() || list == null) {
            return linkedList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strL2 = (String) it.next();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(strL2, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                strL2 = d3VarN.l2();
            }
            linkedList.add(strL2);
        }
        return linkedList;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            ((LinkedList) this.S).remove(str);
            if (S6() instanceof h6) {
                this.f193526i.getInputText().setText(((h6) S6()).x());
            } else if (S6() instanceof h0) {
                u7().s();
            } else {
                S6().notifyDataSetChanged();
            }
            D7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public synchronized z4 Q6() {
        i0 i0Var;
        i0Var = new i0();
        i0Var.f193861b = h5.d(this.E, 16);
        i0Var.f193860a = h5.d(this.E, 32);
        i0Var.f193864e = getIntent().getBooleanExtra("create_group_recommend", false);
        i0Var.f193862c = !h5.d(this.E, 4);
        i0Var.f193863d = !h5.d(this.E, 1);
        i0Var.f193865f = h5.d(this.E, 128);
        i0Var.f193866g = h5.d(this.E, 1048576);
        boolean zD = h5.d(this.E, 256);
        i0Var.f193870k = zD;
        if (zD) {
            i0Var.f193871l = getIntent().getStringExtra("custom_contact");
        }
        if (i0Var.f193865f) {
            this.L1 = true;
            i0Var.f193867h = getIntent().getStringExtra("wechat_sport_contact");
            i0Var.f193868i = getIntent().getStringExtra("wechat_sport_recent_like");
            this.M1 = i0Var.f193867h;
        }
        if (h5.f()) {
            i0Var.f193869j = "@all.contact.without.chatroom.without.openim";
        } else {
            i0Var.f193869j = "@all.contact.without.chatroom.without.openim.without.openimfavour";
        }
        int i16 = this.B;
        if (i16 == 6 || i16 == 5) {
            i0Var.f193869j = "@all.contact.without.chatroom.without.openim.without.openimfavour";
        }
        if (getIntent().getBooleanExtra("KBlockOpenImFav", false)) {
            i0Var.f193869j = "@all.contact.without.chatroom.without.openim.without.openimfavour";
        }
        return new h0(this, this.R, this.S, this.Q, h5.d(this.E, 1), h5.d(this.E, 64), i0Var, this.U == 15, getIntent().getBooleanExtra("KForceDarkMode", false), getIntent().getBooleanExtra("can_go_to_profile", false));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        if (this.L1) {
            return new g5(this, this.Q, h5.d(this.E, 64), this.M1);
        }
        if (getIntent().getBooleanExtra("create_group_recommend", false)) {
            return new h6(this, this.R, this.S, this.Q, h5.d(this.E, 64), this.B);
        }
        return new e5(this, this.Q, h5.d(this.E, 64), this.B, getIntent().getBooleanExtra("KForceDarkMode", false), getIntent().getBooleanExtra("can_go_to_profile", false) ? 1 : 0);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public o4 S6() {
        o4 o4VarS6 = super.S6();
        if (o4VarS6 != null) {
            return o4VarS6;
        }
        z4 z4VarQ6 = Q6();
        this.f193524g = z4VarQ6;
        this.f193522e.setAdapter((ListAdapter) z4VarQ6);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "getAdapter is null", null);
        return z4VarQ6;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(131072);
        if (!getIntent().getBooleanExtra("without_openim", false)) {
            arrayList.add(131081);
        }
        if (!h5.d(this.E, 1)) {
            arrayList.add(131076);
            arrayList.add(2097171);
        }
        if (!h5.d(this.E, 4)) {
            arrayList.add(131075);
        }
        int[] iArr = new int[arrayList.size()];
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            iArr[i16] = ((Integer) arrayList.get(i16)).intValue();
        }
        return iArr;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return this.F;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        com.tencent.mm.ui.contact.item.a aVar;
        com.tencent.mm.storage.d3 d3Var;
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null) {
            return;
        }
        if (item instanceof com.tencent.mm.ui.contact.item.d1) {
            if (h5.d(this.E, 16384)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "handleClickNonSelect, return the result", null);
                Intent intent = new Intent();
                intent.putExtra("Select_Contact", "");
                intent.putExtra("Select_Conv_User", "");
                intent.putExtra("Select_Contact", "");
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        if (!(item instanceof com.tencent.mm.ui.contact.item.a) || (d3Var = (aVar = (com.tencent.mm.ui.contact.item.a) item).A) == null || d3Var.L0() == 1) {
            return;
        }
        String strH1 = aVar.A.h1();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "ClickUser=%s", strH1);
        if (m5(item)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "handleItemClick() isItemAlwaysCheck", null);
            return;
        }
        if (!h5.d(this.E, 64)) {
            x7(com.tencent.mm.sdk.platformtools.x8.P1(new String[]{strH1}));
            return;
        }
        if (com.tencent.mm.storage.d3.E4(strH1) && getIntent().getBooleanExtra("create_group_recommend", false)) {
            Intent intent2 = new Intent(this, (Class<?>) ChattingUI.class);
            intent2.addFlags(67108864);
            intent2.putExtra("Chat_User", strH1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/contact/SelectContactUI", "handleItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/ui/contact/SelectContactUI", "handleItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            z7(3);
        }
        if (!h5.d(this.E, 131072) || ((LinkedList) this.S).size() < getIntent().getIntExtra("max_limit_num", Integer.MAX_VALUE)) {
            A7(strH1, item.f193925p);
        } else if (!((LinkedList) this.R).contains(strH1)) {
            P6();
            if (((LinkedList) this.S).contains(strH1)) {
                this.f193526i.d(strH1);
                ((LinkedList) this.S).remove(strH1);
            } else {
                String stringExtra = getIntent().getStringExtra("too_many_member_tip_string");
                String stringExtra2 = getIntent().getStringExtra("too_many_member_tip_ok_string");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    stringExtra = getString(R.string.ifp, Integer.valueOf(getIntent().getIntExtra("max_limit_num", 10)));
                }
                String str = stringExtra;
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    tw4.e1.s(getContext(), str, "", new t9(this));
                } else {
                    tw4.e1.D(getContext(), str, "", stringExtra2, true, new u9(this));
                }
            }
        }
        D7();
        p7();
        u7();
        u7().notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        Intent intent = getIntent();
        h5.e();
        this.E = intent.getIntExtra("list_attr", h5.f193825a);
        this.F = getIntent().getStringExtra("titile");
        this.G = getIntent().getStringExtra("sub_title");
        this.U = getIntent().getIntExtra("list_type", -1);
        this.J1 = getIntent().getBooleanExtra("show_too_many_member", true);
        this.N1 = getIntent().getStringExtra("label_source");
        if (h5.d(this.E, 256)) {
            ((ArrayList) nt0.b2.h()).size();
        }
        this.V = getIntent().getBooleanExtra("Add_SendCard", false);
        boolean booleanExtra = getIntent().getBooleanExtra("recommend_friends", false);
        if (this.V || booleanExtra) {
            String stringExtra = getIntent().getStringExtra("be_send_card_name");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.W = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("received_card_name");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.X = stringExtra2;
        }
        getIntent().getBooleanExtra("Forbid_SelectChatRoom", false);
        this.f193624t1 = getIntent().getBooleanExtra("is_select_record_msg_mode", false);
        this.Y = getIntent().getIntExtra("menu_mode", 1);
        String stringExtra3 = getIntent().getStringExtra("chatroomName");
        this.f193625u1 = stringExtra3;
        Object[] objArr = new Object[1];
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        objArr[0] = stringExtra3 != null ? stringExtra3 : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "mRoomId\uff1a%s", objArr);
        this.Q = new ArrayList();
        this.S = new LinkedList();
        this.R = new LinkedList();
        String stringExtra4 = getIntent().getStringExtra("always_select_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra4)) {
            ((LinkedList) this.R).addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra4.split(",")));
        }
        String stringExtra5 = getIntent().getStringExtra("already_select_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra5)) {
            ((LinkedList) this.S).addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra5.split(",")));
        }
        HashSet hashSet = new HashSet();
        String stringExtra6 = getIntent().getStringExtra("block_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra6)) {
            hashSet.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra6.split(",")));
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.addAll(h5.b());
        hashSet2.addAll(nt0.b2.g());
        hashSet2.addAll(((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).sa());
        if (!h5.d(this.E, 268435456)) {
            hashSet2.add(nt0.w1.s());
        }
        if (this.V) {
            hashSet2.removeAll(h5.b());
        }
        ((ArrayList) this.Q).addAll(com.tencent.mm.storage.d3.u3());
        ((ArrayList) this.Q).addAll(hashSet2);
        p7();
        this.P1 = "SelectContactUI-" + this.U;
        this.S1 = getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 10);
        this.T1 = getIntent().getStringExtra("menu_label");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean e7() {
        return !this.L1;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.mil;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void h7(String str) throws ClassNotFoundException {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11225, 1, 0);
        Intent intent = new Intent();
        intent.setClassName(this, "com.tencent.mm.ui.contact.SelectLabelContactUI");
        intent.putExtra("label", str);
        HashSet hashSet = new HashSet();
        hashSet.addAll(v7(h5.d(this.E, 8192)));
        hashSet.addAll(this.R);
        intent.putExtra("always_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(new ArrayList(hashSet), ","));
        intent.putExtra("always_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(new ArrayList(hashSet), ","));
        intent.putExtra("block_contact", getIntent().getStringExtra("block_contact"));
        if (h5.d(this.E, 64)) {
            intent.putExtra("list_attr", h5.g(16384, 64, 131072));
            if (this.U == 14) {
                intent.putExtra("max_limit_num", getIntent().getIntExtra("max_limit_num", Integer.MAX_VALUE));
            }
        } else {
            intent.putExtra("list_attr", 16384);
        }
        startActivityForResult(intent, 3);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
        TextView textView;
        TextView textView2;
        String strC1;
        if (h5.d(this.E, 256)) {
            if (this.H == null) {
                this.H = o7(listView, new ea(this), getString(this.U == 14 ? R.string.fo : R.string.f5));
            }
            this.H.setVisibility(i16);
        }
        if (h5.d(this.E, TPMediaCodecProfileLevel.HEVCHighTierLevel62)) {
            if (this.N == null) {
                this.N = o7(listView, new fa(this), getString(R.string.jbv));
            }
            this.N.setVisibility(i16);
        }
        if (h5.d(this.E, 67108864)) {
            if (this.P == null) {
                this.P = o7(listView, new ga(this), getString(R.string.jbu));
            }
            this.P.setVisibility(i16);
        }
        if (h5.d(this.E, 512)) {
            if (this.I == null) {
                this.I = o7(listView, new ha(this), getString(R.string.cfx));
            }
            this.I.setVisibility(i16);
        }
        if (h5.d(this.E, 1024)) {
            if (this.f193612J == null) {
                this.f193612J = o7(listView, new c9(this), getString(R.string.f6));
            }
            this.f193612J.setVisibility(i16);
        }
        if (h5.d(this.E, 2048)) {
            if (this.L == null) {
                this.L = o7(listView, new d9(this), getString(R.string.fj));
            }
            this.L.setVisibility(i16);
            TextView textView3 = this.L;
            textView3.setTextSize(is4.a.q(textView3.getContext()) * 16.0f);
        }
        if (h5.d(this.E, 524288)) {
            if (this.K == null) {
                int intExtra = getIntent().getIntExtra("topstory_import_type", 0);
                int i17 = R.string.fa;
                int i18 = R.string.f_;
                if (intExtra == 1) {
                    List listS0 = ((com.tencent.mm.plugin.sns.storage.m2) cw3.q0.f()).S0(5L);
                    size = com.tencent.mm.sdk.platformtools.x8.L0(listS0) ? 0 : ((ArrayList) listS0).size();
                    strC1 = com.tencent.mm.sdk.platformtools.x8.c1(listS0, ",");
                } else if (intExtra == 2) {
                    List listB = qp4.c.b();
                    size = com.tencent.mm.sdk.platformtools.x8.L0(listB) ? 0 : ((ArrayList) listB).size();
                    strC1 = com.tencent.mm.sdk.platformtools.x8.c1(listB, ",");
                    i18 = R.string.f8;
                    i17 = R.string.f9;
                } else {
                    strC1 = "";
                }
                TextView textViewO7 = o7(listView, new f9(this, i17, size, strC1), getString(i18));
                this.K = textViewO7;
                textViewO7.setTag(Integer.valueOf(size));
            }
            Object tag = this.K.getTag();
            if (!(tag instanceof Integer) || ((Integer) tag).intValue() <= 0) {
                this.K.setVisibility(8);
            } else {
                this.K.setVisibility(i16);
            }
        }
        if (h5.d(this.E, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
            if (this.M == null) {
                LinkedList linkedList = (LinkedList) ((com.tencent.mm.storage.o3) nt0.n8.b().r()).Q();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "setOpenIMHeaderView %s", Integer.valueOf(linkedList.size()));
                if (linkedList.size() != 0) {
                    this.M = o7(listView, new h9(this), "");
                    String strMa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma("3552365301", "openim_acct_type_title", mx0.a0.TYPE_WORDING);
                    this.M.setVisibility(i16);
                    this.M.setText(strMa);
                }
            }
            TextView textView4 = this.M;
            if (textView4 != null) {
                textView4.setVisibility(i16);
            }
        }
        if (h5.d(this.E, TPMediaCodecProfileLevel.HEVCMainTierLevel62) && (textView2 = this.M) != null) {
            textView2.setBackgroundResource(R.drawable.q6);
            return;
        }
        if (h5.d(this.E, 2048)) {
            TextView textView5 = this.L;
            if (textView5 != null) {
                textView5.setBackgroundResource(R.drawable.q6);
                return;
            }
            return;
        }
        if (h5.d(this.E, 1024)) {
            TextView textView6 = this.f193612J;
            if (textView6 != null) {
                textView6.setBackgroundResource(R.drawable.q6);
                return;
            }
            return;
        }
        if (h5.d(this.E, 512)) {
            TextView textView7 = this.I;
            if (textView7 != null) {
                textView7.setBackgroundResource(R.drawable.q6);
                return;
            }
            return;
        }
        if (!h5.d(this.E, 256) || (textView = this.H) == null) {
            return;
        }
        textView.setBackgroundResource(R.drawable.q6);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        View view;
        super.initView();
        this.f193619p0 = (RelativeLayout) findViewById(R.id.mjt);
        this.f193628x0 = (LinearLayout) findViewById(R.id.mjs);
        this.f193623s1 = (Button) findViewById(R.id.g6_);
        this.f193630y0 = (ImageView) findViewById(R.id.mjv);
        this.f193618l1 = (ImageView) findViewById(R.id.mjx);
        this.f193620p1 = (ImageView) findViewById(R.id.mju);
        this.f193621q1 = (ProgressBar) findViewById(R.id.lpj);
        this.f193622r1 = (TextView) findViewById(R.id.mjw);
        this.f193628x0.setOnClickListener(new ba(this));
        this.f193618l1.setOnClickListener(new ca(this));
        cp3.a.f205208n = new cp3.a();
        cp3.a aVarA = cp3.a.a();
        String str = this.f193625u1;
        ShareRoomHistoryStatStruct shareRoomHistoryStatStruct = aVarA.f205209a;
        shareRoomHistoryStatStruct.f57439d = shareRoomHistoryStatStruct.b("RoomId", str, true);
        shareRoomHistoryStatStruct.f57461z = nt0.b2.C(str) ? 1 : 0;
        if (!com.tencent.mm.storage.d3.A4(this.f193625u1) || nt0.b2.C(this.f193625u1) || ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().N2(this.f193625u1) <= 0) {
            this.f193628x0.setVisibility(8);
            cp3.a.a().f205209a.f57440e = 0;
        } else {
            this.f193628x0.setVisibility(0);
            cp3.a.a().f205209a.f57440e = 1;
        }
        if (this.Y == 2) {
            com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(this);
            this.Z = z3Var;
            z3Var.f197543b = this;
        }
        if (getIntent().getBooleanExtra("KForceDarkMode", false)) {
            setTheme(R.style.a3);
            setActionbarColor(getResources().getColor(R.color.u));
            setNavigationbarColor(getResources().getColor(R.color.u));
            setBackGroundColorResource(R.color.u);
            k7();
            MultiSelectContactView multiSelectContactView = this.f193526i;
            if (multiSelectContactView != null && (view = multiSelectContactView.f179495g) != null) {
                view.setBackgroundColor(multiSelectContactView.getResources().getColor(R.color.w));
            }
            this.f193522e.setBackgroundResource(R.color.w);
            if (getBounceView() != null) {
                getBounceView().setBgColor(getResources().getColor(R.color.w));
            }
            this.f193523f.setTextColor(getResources().getColor(R.color.BW_100_Alpha_0_2));
            this.f193523f.setBackgroundColor(getResources().getColor(R.color.oq));
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        if (!dVar.d() || !(dVar instanceof com.tencent.mm.ui.contact.item.a)) {
            return false;
        }
        com.tencent.mm.ui.contact.item.a aVar = (com.tencent.mm.ui.contact.item.a) dVar;
        if (aVar.A == null) {
            return false;
        }
        if (h5.d(this.E, 536870912)) {
            return aVar.A.B2();
        }
        return ((LinkedList) this.R).contains(aVar.A.h1());
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "height:%s", Integer.valueOf(i16));
        ObjectAnimator objectAnimator = this.Y1;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.Y1.cancel();
        }
        if (i16 > 0) {
            if (this.f193619p0.getTranslationY() != 0.0f) {
                this.f193619p0.setTranslationY(0.0f);
            }
            this.Y1 = ObjectAnimator.ofFloat(this.f193619p0, "translationY", 0.0f, -i16);
        } else {
            RelativeLayout relativeLayout = this.f193619p0;
            this.Y1 = ObjectAnimator.ofFloat(relativeLayout, "translationY", relativeLayout.getTranslationY(), 0.0f);
        }
        this.Y1.setDuration(200L);
        this.Y1.setInterpolator(new r4.b());
        this.Y1.addUpdateListener(new g9(this));
        this.Y1.start();
    }

    public final TextView o7(ListView listView, View.OnClickListener onClickListener, String str) {
        View viewInflate = ad.b(this).inflate(R.layout.bik, (ViewGroup) null);
        viewInflate.setOnClickListener(onClickListener);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ci2);
        textView.setText(str);
        listView.addHeaderView(viewInflate);
        return textView;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException, NoSuchAlgorithmException, UnsupportedEncodingException {
        super.onActivityResult(i16, i17, intent);
        this.f193613a2 = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "requestCode=%d | resultCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
        }
        switch (i16) {
            case 0:
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    x7(com.tencent.mm.sdk.platformtools.x8.P1(new String[]{stringExtra}));
                    break;
                }
                break;
            case 1:
                String stringExtra2 = intent.getStringExtra("Select_Contact");
                this.K1 = intent.getBooleanExtra("Select_From_Group", false);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    x7(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(",")));
                    break;
                }
                break;
            case 2:
                if (intent != null) {
                    String stringExtra3 = intent.getStringExtra("Select_Contact");
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
                        x7(com.tencent.mm.sdk.platformtools.x8.P1(new String[]{stringExtra3}));
                        break;
                    }
                }
                break;
            case 3:
                String stringExtra4 = intent.getStringExtra("Select_Contact");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra4)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "GET_LABEL_USERS return usernames is null or empty", null);
                    break;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "GET_LABEL_USERS select username=%s", stringExtra4);
                    if (h5.d(this.E, 64)) {
                        for (String str : stringExtra4.split(",")) {
                            if (((LinkedList) this.S).add(str)) {
                                this.f193526i.d(str);
                            }
                        }
                        D7();
                        S6().notifyDataSetChanged();
                        break;
                    } else {
                        x7(com.tencent.mm.sdk.platformtools.x8.P1(new String[]{stringExtra4}));
                        break;
                    }
                }
            case 4:
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                long jCurrentTimeMillis = l0Var.E().f58313J + (System.currentTimeMillis() - this.W1);
                l0Var.E().f58313J = jCurrentTimeMillis;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "setSelectFriGroupDuration %d", Long.valueOf(jCurrentTimeMillis));
                String stringExtra5 = intent.getStringExtra("select_chatrooms");
                if (getIntent().getBooleanExtra("snsPostWhoCanSee", false)) {
                    ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra5.split(","));
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    Iterator it = arrayListP1.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (nt0.s1.B(str2)) {
                            ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                            List listN = nt0.s1.n(str2);
                            if (listN != null) {
                                Iterator it5 = listN.iterator();
                                while (it5.hasNext()) {
                                    hashSet.add((String) it5.next());
                                }
                            }
                        } else {
                            hashSet.add(str2);
                        }
                    }
                    arrayList.addAll(hashSet);
                    if (getIntent().getBooleanExtra("without_openim", false)) {
                        Iterator it6 = arrayList.iterator();
                        while (it6.hasNext()) {
                            if (((String) it6.next()).contains("openim")) {
                                it6.remove();
                            }
                        }
                    }
                    x7(arrayList);
                    break;
                } else {
                    for (String str3 : this.S) {
                        MultiSelectContactView multiSelectContactView = this.f193526i;
                        if (str3 != null) {
                            multiSelectContactView.g(str3, false, false);
                        } else {
                            multiSelectContactView.getClass();
                        }
                    }
                    ((LinkedList) this.S).clear();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra5)) {
                        ((LinkedList) this.S).addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra5.split(",")));
                    }
                    Iterator it7 = this.S.iterator();
                    while (it7.hasNext()) {
                        this.f193526i.a((String) it7.next(), false);
                    }
                    D7();
                    break;
                }
            case 5:
                if (intent != null) {
                    String stringExtra6 = intent.getStringExtra("Select_Contact");
                    String stringExtra7 = intent.getStringExtra("Cancel_Select_Contact");
                    List<String> listO1 = com.tencent.mm.sdk.platformtools.x8.K0(stringExtra6) ? null : com.tencent.mm.sdk.platformtools.x8.O1(stringExtra6, ",");
                    List listO12 = com.tencent.mm.sdk.platformtools.x8.K0(stringExtra7) ? null : com.tencent.mm.sdk.platformtools.x8.O1(stringExtra7, ",");
                    if (listO1 != null) {
                        if (this.f193526i != null) {
                            for (String str4 : listO1) {
                                if (!((LinkedList) this.S).contains(str4)) {
                                    this.f193526i.d(str4);
                                }
                            }
                        }
                        ((LinkedList) this.S).addAll(listO1);
                    }
                    if (listO12 != null) {
                        if (this.f193526i != null) {
                            Iterator it8 = listO12.iterator();
                            while (it8.hasNext()) {
                                this.f193526i.d((String) it8.next());
                            }
                        }
                        this.S.removeAll(listO12);
                    }
                    S6().notifyDataSetChanged();
                    if (getIntent().getBooleanExtra("Add_SendCard", false)) {
                        x7(com.tencent.mm.sdk.platformtools.x8.P1(new String[]{stringExtra6}));
                    }
                }
                D7();
                break;
            case 6:
                if (intent != null) {
                    int intExtra = intent.getIntExtra("select_record_msg_num", 0);
                    this.f193626v1 = intExtra;
                    this.f193627w1 = intExtra;
                    this.f193629x1 = intent.getStringArrayListExtra("key_selected_record_msg_list");
                    this.C1 = null;
                    this.G1 = null;
                    this.A1 = false;
                    this.E1 = false;
                    if (this.f193626v1 == 0) {
                        this.f193632z1 = false;
                        this.D1 = false;
                        B7();
                    } else {
                        this.f193632z1 = true;
                        this.D1 = true;
                        this.f193631y1 = intent.getLongExtra("select_record_min_msg_id", -1L);
                        if (com.tencent.mm.ui.chatting.t3.g() > 0 && com.tencent.mm.ui.chatting.t3.g() < this.f193626v1) {
                            this.f193627w1 = com.tencent.mm.ui.chatting.t3.g();
                        }
                        B7();
                        cp3.a.a().f205214f = kc.a();
                        this.F1 = new ArrayList(com.tencent.mm.ui.chatting.t3.f190173a.f190124a);
                        Pair pairI = com.tencent.mm.ui.chatting.t3.i(this, "msginfo@fakeuser", true, this.f193625u1);
                        this.B1 = pairI;
                        if (((Boolean) pairI.second).booleanValue()) {
                            F7();
                        } else {
                            this.U1.alive();
                        }
                    }
                    cp3.a.a().f205209a.f57444i = this.f193627w1;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "GET_SELECT_RECORD_MSG selectMsgNum:%s actualSelectMsgNum:%s msgId:%s direct:%s", Integer.valueOf(this.f193626v1), Integer.valueOf(this.f193627w1), Long.valueOf(((g73.a) this.B1.first).f236580a), this.B1.second);
                    break;
                }
                break;
            case 7:
                com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                long jCurrentTimeMillis2 = l0Var2.E().K + (System.currentTimeMillis() - this.X1);
                l0Var2.E().K = jCurrentTimeMillis2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "setSelectFriLabelDuration %d", Long.valueOf(jCurrentTimeMillis2));
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
                if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    StringBuilder sb6 = new StringBuilder();
                    Iterator<String> it9 = stringArrayListExtra.iterator();
                    while (it9.hasNext()) {
                        String next = it9.next();
                        List listJ = ((kz2.b) lz2.a.a()).j(next);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "select label:%s count:%d", next, Integer.valueOf(listJ.size()));
                        sb6.append(next);
                        sb6.append("|");
                        sb6.append(listJ.size());
                        sb6.append(";");
                        arrayList2.addAll(listJ);
                    }
                    com.tencent.mm.plugin.sns.statistics.l0 l0Var3 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                    l0Var3.E().F = stringArrayListExtra.size();
                    TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStructE = l0Var3.E();
                    timelineGroupUserBehaviorStructE.G = timelineGroupUserBehaviorStructE.b("SelectFriLabelList", sb6.toString(), true);
                    ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("contact_select_label_id_list_from_search");
                    if (stringArrayListExtra2 != null) {
                        int size = stringArrayListExtra2.size();
                        SnsMethodCalculate.markStartTimeMs("addSearchLabelCntOfSelectFri", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = l0Var3.f155135m;
                        if (timelineGroupUserBehaviorStruct != null) {
                            int i18 = timelineGroupUserBehaviorStruct.N + size;
                            timelineGroupUserBehaviorStruct.N = i18;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsReportHelper", "addSearchLabelCntOfSelectFri: newCount=%d", Integer.valueOf(i18));
                        }
                        SnsMethodCalculate.markEndTimeMs("addSearchLabelCntOfSelectFri", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                    }
                    x7(arrayList2);
                    D7();
                    break;
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        MultiSelectContactView multiSelectContactView;
        this.R1 = kc.c();
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "create!", null);
        nt0.n8.e().a(30, this);
        nt0.n8.e().a(138, this);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.G)) {
            setMMSubTitle(this.G);
        }
        this.O1 = nt0.w1.s();
        int i16 = 0;
        if (h5.d(this.E, 64)) {
            if (this.Y == 1) {
                this.f193619p0.setVisibility(8);
                if (this.f193522e != null) {
                    this.f193619p0.post(new da(this));
                }
                addTextOptionMenu(1, getString(R.string.x1), new k9(this), null, getIntent().getBooleanExtra("KForceDarkMode", false) ? com.tencent.mm.ui.xa.FINDER_LIVE : com.tencent.mm.ui.xa.GREEN);
            } else {
                this.f193619p0.setVisibility(0);
                if (this.f193522e != null) {
                    this.f193619p0.post(new da(this));
                }
                this.f193623s1.setOnClickListener(new n9(this));
            }
        }
        D7();
        setBackBtn(new aa(this));
        if (this.U != 15 && (multiSelectContactView = this.f193526i) != null) {
            multiSelectContactView.e(this.S);
        }
        if (getIntent().getBooleanExtra("create_group_recommend", false)) {
            int i17 = this.B;
            if (i17 == 2) {
                i16 = 3;
            } else if (i17 == 3) {
                i16 = 2;
            } else if (i17 == 7) {
                i16 = 1;
            }
            i6.f193879a = i16;
        }
        if (getBounceView() != null) {
            getBounceView().setBgColor(getResources().getColor(R.color.c));
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.U1.dead();
        nt0.n8.e().s(30, this);
        nt0.n8.e().s(138, this);
        z7(1);
        i6.f193880b = null;
        i6.f193881c = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.Z;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.ui.tools.z3 z3Var = this.Z;
        if (z3Var != null) {
            z3Var.e();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.Q1)) {
            return;
        }
        MvvmOptimizeReportStruct mvvmOptimizeReportStruct = new MvvmOptimizeReportStruct();
        mvvmOptimizeReportStruct.f56710d = mvvmOptimizeReportStruct.b("Type", this.P1, true);
        mvvmOptimizeReportStruct.f56711e = mvvmOptimizeReportStruct.b("SessionId", this.Q1, true);
        mvvmOptimizeReportStruct.f56713g = 0L;
        mvvmOptimizeReportStruct.f56712f = kc.c() - this.R1;
        mvvmOptimizeReportStruct.k();
        mvvmOptimizeReportStruct.o();
        this.Q1 = "";
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ProgressDialog progressDialog = this.D;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.D = null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.U0(this) && !ic.a(this, i16, i17, str, 4)) {
            if (i16 == 0 && i17 == 0) {
                if (n1Var.getType() != 138) {
                    return;
                }
                S6().notifyDataSetChanged();
            } else if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        com.tencent.mm.ui.tools.z3 z3Var = this.Z;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }

    public final void p7() {
        if (this.J1) {
            int i16 = this.U;
            if (i16 == 1 || i16 == 0) {
                List list = this.R;
                int size = list != null ? ((LinkedList) list).size() : 0;
                List list2 = this.S;
                this.f193617e2.a(this, size + (list2 != null ? ((LinkedList) list2).size() : 0), com.tencent.mm.sdk.platformtools.x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("ChatRoomInviteStartCount"), 0));
            }
        }
    }

    public final void q7(com.tencent.mm.roomsdk.model.factory.a aVar) {
        aVar.f181771d = new r9(this, aVar);
        aVar.c(this, getString(R.string.yv), getString(R.string.gb2), true, true, new s9(this, aVar));
        z7(2);
    }

    public final boolean r7(List list, boolean z16) throws Resources.NotFoundException {
        Object obj;
        com.tencent.mm.storage.d3 d3VarN;
        if (getIntent().getBooleanExtra("Add_SendCard", false)) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.W)) {
                this.W = com.tencent.mm.sdk.platformtools.x8.c1(list, ",");
            } else {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectContactUI", "send card occur error: send:%s | receive:%s", this.W, this.X);
                    return false;
                }
                this.X = com.tencent.mm.sdk.platformtools.x8.c1(list, ",");
            }
            boolean zE4 = com.tencent.mm.storage.d3.E4(this.X);
            Intent intent = new Intent();
            intent.putExtra("be_send_card_name", this.W);
            intent.putExtra("received_card_name", this.X);
            intent.putExtra("Is_Chatroom", zE4);
            setResult(-1, intent);
            finish();
        } else if (getIntent().getBooleanExtra("snsPostWhoCanSee", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "sns post who can see scene,users=%s", list.toString());
            ArrayList arrayListV7 = v7(false);
            arrayListV7.remove(nt0.w1.s());
            Iterator it = list.iterator();
            boolean z17 = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !arrayListV7.contains(str) && !nt0.w1.s().equals(str) && (d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true)) != null && ((int) d3VarN.f61774x2) != 0 && d3VarN.u2()) {
                    A7(str, null);
                    arrayListV7.add(str);
                    z17 = true;
                }
            }
            if (z17) {
                D7();
                S6().notifyDataSetChanged();
            } else if (z16) {
                ArrayList arrayListV72 = v7(false);
                arrayListV72.remove(nt0.w1.s());
                String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayListV72, ",");
                if (com.tencent.mm.sdk.platformtools.x8.L0(arrayListV72)) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Select_Contact", strC1);
                    intent2.putExtra("Select_Conv_User", strC1);
                    intent2.putExtra("Select_Contact", strC1);
                    intent2.putExtra("Select_Contacts_To_Create_New_Label", strC1);
                    setResult(-1, intent2);
                    finish();
                } else {
                    tw4.e1.J(getContext(), true, getString(R.string.g9s), "", getString(R.string.g9r), getString(R.string.g9q), new p9(this, strC1), new q9(this, strC1));
                }
            }
        } else if (getIntent().getBooleanExtra("recommend_friends", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "Recommend Friends", null);
            AppCompatActivity context = getContext();
            String str2 = this.X;
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                String str3 = (String) it5.next();
                String strA = wa.a(str3, null);
                if (dv0.v1.a(str2)) {
                    dv0.t1 t1VarA = dv0.u1.a(str2);
                    t1VarA.h(str2);
                    t1VarA.e(strA);
                    t1VarA.i(com.tencent.mm.storage.d3.d4(str3) ? 66 : 42);
                    t1VarA.b();
                } else {
                    dv0.t1 t1VarA2 = dv0.u1.a(str2);
                    t1VarA2.h(str2);
                    t1VarA2.e(strA);
                    t1VarA2.i(com.tencent.mm.storage.d3.d4(str3) ? 66 : 42);
                    t1VarA2.f216435f = 0;
                    t1VarA2.f216438i = 4;
                    t1VarA2.a().a();
                }
            }
            com.tencent.mm.ui.widget.snackbar.j.b(context.getString(R.string.fw6), null, context, null, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11003, str2, 3, Integer.valueOf(list.size()));
            context.setResult(-1);
            com.tencent.mm.sdk.platformtools.x3.i(new va(context), 2000L);
        } else if (this.K1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "From Group choose", null);
            this.K1 = false;
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                String str4 = (String) it6.next();
                if (com.tencent.mm.sdk.platformtools.x8.L0(list)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectContactUI", "userName isNull Or Nil", null);
                } else {
                    rg0.j1.i();
                    com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(str4);
                    if (d3VarQ == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectContactUI", "contact is null", null);
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(d3VarQ.V0()) && d3VarQ.u2() && (com.tencent.mm.sdk.platformtools.x8.K0(this.O1) || !str4.equals(this.O1))) {
                        if (!((LinkedList) this.S).contains(str4)) {
                            A7(str4, null);
                        }
                    }
                }
            }
            D7();
            p7();
            u7().notifyDataSetChanged();
        } else if (h5.d(this.E, 16384)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "return the result", null);
            Intent intent3 = new Intent();
            String strC12 = com.tencent.mm.sdk.platformtools.x8.c1(list, ",");
            intent3.putExtra("Select_Contact", strC12);
            intent3.putExtra("Select_Conv_User", strC12);
            intent3.putExtra("Select_Contact", strC12);
            if (S6() instanceof h0) {
                Cursor cursor = ((h0) S6()).f193819z;
                intent3.putExtra("show_all_select_contact_count", cursor != null ? ((MergeCursor) cursor).getCount() : 0);
            }
            dm.g gVar = this.C1;
            if (gVar != null || this.G1 != null) {
                ChatroomInfoUI.LocalHistoryInfo localHistoryInfo = new ChatroomInfoUI.LocalHistoryInfo();
                if (gVar != null) {
                    localHistoryInfo.f60790d = gVar.field_fileId;
                    localHistoryInfo.f60791e = gVar.field_aesKey;
                    localHistoryInfo.f60792f = gVar.field_filemd5;
                    localHistoryInfo.f60793g = (int) gVar.field_fileLength;
                    localHistoryInfo.f60794h = this.f193627w1;
                }
                dm.g gVar2 = this.G1;
                if (gVar2 != null) {
                    localHistoryInfo.f60795i = gVar2.field_fileId;
                    localHistoryInfo.f60796m = gVar2.field_aesKey;
                    localHistoryInfo.f60797n = gVar2.field_filemd5;
                    localHistoryInfo.f60798o = (int) gVar2.field_fileLength;
                    localHistoryInfo.f60799p = this.f193627w1;
                }
                intent3.putExtra("select_record_msg_info", localHistoryInfo);
                Pair pair = this.B1;
                intent3.putExtra("select_record_fake_msg_id", (pair == null || (obj = pair.first) == null) ? 0L : ((g73.a) obj).f236580a);
            }
            intent3.putExtra("label_source", this.N1);
            intent3.putExtra("Is_Chatroom", this.f193613a2 == 1);
            intent3.putExtra("scene_from", 13);
            setResult(-1, intent3);
            finish();
        } else if (getIntent().getBooleanExtra("shareImage", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "Share Image", null);
            ArrayList arrayListV73 = v7(true);
            arrayListV73.remove(nt0.w1.s());
            if (arrayListV73.size() > 0) {
                this.D = tw4.e1.P(getContext(), null, getString(R.string.gqx), true, false, null);
                rg0.j1.e().j(new ma(this, arrayListV73, null));
            }
        } else if (list.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "Launch ChattingUI: users=%s", list.toString());
            finish();
            Intent intent4 = new Intent();
            intent4.setClass(this, ChattingUI.class);
            intent4.putExtra("Chat_User", (String) list.get(0));
            intent4.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent4);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/contact/SelectContactUI", "dohandleSelect", "(Ljava/util/List;Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/ui/contact/SelectContactUI", "dohandleSelect", "(Ljava/util/List;Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            z7(3);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectContactUI", "unkown action: User=%s", list.toString());
        }
        return true;
    }

    public final void s7(boolean z16) {
        if (this.Y == 1) {
            enableOptionMenu(1, z16);
        } else {
            this.f193623s1.setEnabled(z16);
        }
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(d35.x2.class);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        String str2;
        if (dVar.d() && (str2 = dVar.f193927r) != null) {
            return ((LinkedList) this.S).contains(str2);
        }
        if (dVar.f193917h && (str = dVar.f193927r) != null) {
            return ((LinkedList) this.S).contains(str);
        }
        if (dVar instanceof com.tencent.mm.ui.contact.item.d1) {
            return this.S.isEmpty();
        }
        return false;
    }

    public final ArrayList t7(boolean z16) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (String str : this.S) {
            if (z16 || !nt0.b2.K(str)) {
                hashSet.add(str);
            } else {
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                List listN = nt0.s1.n(str);
                if (listN != null) {
                    Iterator it = listN.iterator();
                    while (it.hasNext()) {
                        hashSet.add((String) it.next());
                    }
                }
            }
        }
        hashSet.addAll(this.R);
        arrayList.addAll(hashSet);
        return arrayList;
    }

    public z4 u7() {
        z4 z4Var = this.f193524g;
        if (z4Var != null) {
            return z4Var;
        }
        z4 z4VarQ6 = Q6();
        this.f193522e.setAdapter((ListAdapter) z4VarQ6);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "getInitAdapter is null", null);
        return z4VarQ6;
    }

    public final ArrayList v7(boolean z16) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (String str : this.S) {
            if (z16 || !nt0.b2.K(str)) {
                hashSet.add(str);
            } else {
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                List listN = nt0.s1.n(str);
                if (listN != null) {
                    Iterator it = listN.iterator();
                    while (it.hasNext()) {
                        hashSet.add((String) it.next());
                    }
                }
            }
        }
        arrayList.addAll(hashSet);
        return arrayList;
    }

    public final dm.l w7(String str, boolean z16) throws NoSuchAlgorithmException {
        dm.l lVar = new dm.l();
        lVar.f214948e = true;
        lVar.f214949f = this.f193616d2;
        StringBuilder sb6 = new StringBuilder("");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(", ");
        sb6.append(str);
        String strG = rj.k.g(sb6.toString().getBytes());
        lVar.field_mediaId = strG;
        lVar.field_fullpath = str;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 5;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 0;
        lVar.field_bzScene = 0;
        this.f193614b2.put(strG, str);
        HashMap map = this.f193615c2;
        String str2 = lVar.field_mediaId;
        map.put(str2, new na(this, str2, lVar.field_fullpath, z16));
        return lVar;
    }

    public final boolean x7(List list) {
        return y7(list, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean y7(java.util.List r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "handleSelect %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            java.lang.String r2 = "MicroMsg.SelectContactUI"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            int r0 = r8.E
            r1 = 65536(0x10000, float:9.1835E-41)
            boolean r0 = com.tencent.mm.ui.contact.h5.d(r0, r1)
            if (r0 == 0) goto Laf
            r0 = 1
            if (r9 == 0) goto L95
            int r1 = r9.size()
            r2 = 0
            java.lang.Class<p53.u0> r3 = p53.u0.class
            r4 = 2131775149(0x7f104ead, float:1.9181734E38)
            if (r1 != r0) goto L42
            bv4.m r1 = bv4.n0.c(r3)
            p53.u0 r1 = (p53.u0) r1
            java.lang.Object r2 = r9.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            o53.a r1 = (o53.a) r1
            r1.getClass()
            java.lang.String r1 = nt0.x1.c(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = r8.getString(r4, r1)
            goto L96
        L42:
            int r1 = r9.size()
            if (r1 <= r0) goto L95
            r1 = 2131756289(0x7f100501, float:1.9143481E38)
            java.lang.String r1 = r8.getString(r1)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L54:
            int r6 = r9.size()
            if (r2 >= r6) goto L88
            r6 = 3
            if (r2 != r6) goto L63
            java.lang.String r1 = "..."
            r5.append(r1)
            goto L88
        L63:
            bv4.m r6 = bv4.n0.c(r3)
            p53.u0 r6 = (p53.u0) r6
            java.lang.Object r7 = r9.get(r2)
            java.lang.String r7 = (java.lang.String) r7
            o53.a r6 = (o53.a) r6
            r6.getClass()
            java.lang.String r6 = nt0.x1.c(r7)
            r5.append(r6)
            int r6 = r9.size()
            int r6 = r6 - r0
            if (r2 >= r6) goto L85
            r5.append(r1)
        L85:
            int r2 = r2 + 1
            goto L54
        L88:
            java.lang.String r1 = r5.toString()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = r8.getString(r4, r1)
            goto L96
        L95:
            r1 = 0
        L96:
            r3 = r1
            r8.I1 = r0
            androidx.appcompat.app.AppCompatActivity r2 = r8.getContext()
            r4 = 0
            r5 = 1
            com.tencent.mm.ui.contact.i9 r6 = new com.tencent.mm.ui.contact.i9
            r6.<init>(r8, r9, r10)
            com.tencent.mm.ui.contact.j9 r7 = new com.tencent.mm.ui.contact.j9
            r7.<init>(r8)
            tw4.e1.G(r2, r3, r4, r5, r6, r7)
            boolean r9 = r8.I1
            return r9
        Laf:
            boolean r9 = r8.r7(r9, r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.SelectContactUI.y7(java.util.List, boolean):boolean");
    }

    public final void z7(int i16) {
        if (this.Z1) {
            return;
        }
        this.Z1 = true;
        int i17 = 0;
        if (getIntent().getBooleanExtra("create_group_recommend", false)) {
            int i18 = this.B;
            int i19 = i18 != 2 ? i18 != 3 ? i18 != 7 ? 0 : 1 : 2 : 3;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            for (String str : this.S) {
                Map map = this.T;
                if (((HashMap) map).containsKey(str)) {
                    int iIntValue = ((Integer) ((HashMap) map).get(str)).intValue();
                    if (iIntValue == 0) {
                        i17++;
                    } else if (iIntValue == 1) {
                        i26++;
                    } else if (iIntValue == 2) {
                        i27++;
                    } else if (iIntValue == 3) {
                        i28++;
                    } else if (iIntValue == 4) {
                        i29++;
                    }
                }
            }
            S6().m();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17535, Integer.valueOf(i19), Integer.valueOf(i17), Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(S6().m()), Integer.valueOf(i16), Integer.valueOf(i28), Integer.valueOf(i29));
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(this.R);
            linkedList.addAll(this.S);
            i6.a(linkedList);
        }
    }
}
