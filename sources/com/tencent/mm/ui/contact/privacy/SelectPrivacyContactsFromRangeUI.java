package com.tencent.mm.ui.contact.privacy;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ContactsAuthorityManageOperateLogStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.x;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import com.tencent.mm.ui.xa;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import i05.j0;
import i05.k0;
import i05.m0;
import i05.n0;
import i05.p0;
import i05.q0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import je0.c;
import kz2.n;
import mh4.e3;
import oq4.l;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class SelectPrivacyContactsFromRangeUI extends MMBaseSelectContactUI implements u0 {
    public p0 D;
    public q0 E;
    public int F;
    public String G;
    public String H;
    public String[] I;

    /* renamed from: J */
    public String f194179J;
    public View K;
    public ImageView L;
    public boolean M;
    public boolean N;
    public boolean P = true;
    public final Set Q = new HashSet();
    public final Set R = new HashSet();
    public final j0 S = new j0(this);
    public boolean T = false;
    public boolean U;
    public boolean V;

    public static void n7(SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI) {
        int i16;
        selectPrivacyContactsFromRangeUI.getClass();
        ContactsAuthorityManageOperateLogStruct contactsAuthorityManageOperateLogStruct = new ContactsAuthorityManageOperateLogStruct();
        int i17 = 2;
        if ("@sns.black.android".equals(selectPrivacyContactsFromRangeUI.H)) {
            i16 = 1;
        } else if ("@sns.unlike.android".equals(selectPrivacyContactsFromRangeUI.H)) {
            i16 = 2;
        } else {
            if ("@werun.black.android".equals(selectPrivacyContactsFromRangeUI.H)) {
                i17 = 5;
            } else {
                int i18 = 4;
                if ("@tophistory.black.android".equals(selectPrivacyContactsFromRangeUI.H)) {
                    i16 = 1;
                    i17 = i18;
                } else {
                    if (!"@tophistory.unlike.android".equals(selectPrivacyContactsFromRangeUI.H)) {
                        i18 = 3;
                        if (!"@finder.block.his.liked.android".equals(selectPrivacyContactsFromRangeUI.H)) {
                            if (!"@finder.block.my.liked.android".equals(selectPrivacyContactsFromRangeUI.H)) {
                                if ("@social.black.android".equals(selectPrivacyContactsFromRangeUI.H)) {
                                    i17 = 1;
                                } else {
                                    i16 = -1;
                                    i17 = 0;
                                }
                            }
                            i16 = 1;
                            i17 = i18;
                        }
                    }
                    i16 = 2;
                    i17 = i18;
                }
            }
            i16 = 0;
        }
        contactsAuthorityManageOperateLogStruct.f53024e = i17;
        contactsAuthorityManageOperateLogStruct.f53023d = selectPrivacyContactsFromRangeUI.F != 16 ? 1L : 2L;
        contactsAuthorityManageOperateLogStruct.f53025f = i16;
        contactsAuthorityManageOperateLogStruct.f53026g = selectPrivacyContactsFromRangeUI.getIntent().getIntExtra("privacy_menu_enter_type", 0);
        contactsAuthorityManageOperateLogStruct.f53027h = selectPrivacyContactsFromRangeUI.getIntent().getIntExtra("privacy_select_chatroom_or_lebal_count", 0);
        contactsAuthorityManageOperateLogStruct.f53028i = (selectPrivacyContactsFromRangeUI.D.f266042n != null ? r1.getCount() : 0) - ((HashSet) selectPrivacyContactsFromRangeUI.Q).size();
        contactsAuthorityManageOperateLogStruct.f53030k = ((LinkedList) selectPrivacyContactsFromRangeUI.D.f266046r).size();
        contactsAuthorityManageOperateLogStruct.f53029j = selectPrivacyContactsFromRangeUI.D.f266042n != null ? r7.getCount() : 0;
        contactsAuthorityManageOperateLogStruct.k();
        e3.m(contactsAuthorityManageOperateLogStruct);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 != 1 || str == null) {
            return;
        }
        this.D.t(str);
        q7();
        this.D.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return this.D;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return this.E;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return x8.K0(this.f194179J) ? getString(R.string.fx) : this.f194179J;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            m2.j("MicroMsg.SelectPrivacyContactsFromRangeUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            return;
        }
        d item = S6().getItem(headerViewsCount);
        if (item == null || !(item instanceof u) || m5(item)) {
            return;
        }
        String str = item.f193927r;
        m2.j("MicroMsg.SelectPrivacyContactsFromRangeUI", "ClickUser=%s", str);
        this.D.t(str);
        q7();
        if (S6() instanceof q0) {
            P6();
            hideVKB();
        }
        if (this.V) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", str);
            intent.putExtra("Contact_Scene", 3);
            intent.putExtra("key_label_click_source", getIntent().getIntExtra("key_label_click_source", 0));
            intent.putExtra("CONTACT_INFO_UI_SOURCE", 4);
            if (x8.K0(str)) {
                return;
            }
            l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        boolean z16 = false;
        this.F = getIntent().getIntExtra("list_type", 0);
        this.G = getIntent().getStringExtra("filter_type");
        this.I = getIntent().getStringArrayExtra("already_select_contact");
        int intExtra = getIntent().getIntExtra("max_limit_num", 100);
        this.H = getIntent().getStringExtra("privacy_source_type");
        this.D = new p0(this, this, intExtra);
        boolean booleanExtra = getIntent().getBooleanExtra("only_show_contact", false);
        this.N = booleanExtra;
        this.D.f194114f = !booleanExtra;
        if (booleanExtra) {
            this.P = false;
        }
        if (!booleanExtra && ("@all.contact.android".equals(this.G) || "@all.contact.without.chatroom.without.openim".equals(this.G))) {
            h7 h7VarTa = l4.Ta();
            String[] strArr = this.I;
            if (strArr != null && strArr.length != 0) {
                int length = strArr.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        break;
                    }
                    if (((o3) h7VarTa).n(strArr[i16], true).u2()) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
            }
            this.T = !z16;
        }
        q0 q0Var = new q0(this, this, this.D);
        this.E = q0Var;
        q0Var.f194114f = true;
        this.D.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean b7() {
        return this.P;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ca0;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(d dVar) {
        d3 d3Var;
        return (dVar instanceof u) && (d3Var = ((u) dVar).A) != null && this.F != 16 && o7(d3Var);
    }

    public final boolean o7(d3 d3Var) {
        if (d3Var == null) {
            return false;
        }
        boolean z16 = this.F != 16;
        if ("@sns.black.android".equals(this.H)) {
            if (!z16 || !d3Var.A2()) {
                return false;
            }
        } else if ("@sns.unlike.android".equals(this.H)) {
            if (!z16) {
                return false;
            }
            if (!((d3Var.getType() & 1048576) != 0)) {
                return false;
            }
        } else if ("@werun.black.android".equals(this.H)) {
            if (!z16) {
                return false;
            }
            if (!((d3Var.getType() & 524288) != 0)) {
                return false;
            }
        } else if ("@tophistory.black.android".equals(this.H)) {
            if (!z16) {
                return false;
            }
            if (!((d3Var.getType() & 131072) != 0)) {
                return false;
            }
        } else if ("@tophistory.unlike.android".equals(this.H)) {
            if (!z16) {
                return false;
            }
            if (!((d3Var.getType() & 262144) != 0)) {
                return false;
            }
        } else if ("@social.black.android".equals(this.H)) {
            if (!z16 || !d3Var.B2()) {
                return false;
            }
        } else if ("@finder.block.his.liked.android".equals(this.H)) {
            if (!z16) {
                return false;
            }
            if (!((d3Var.getType() & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0)) {
                return false;
            }
        } else {
            if (!"@finder.block.my.liked.android".equals(this.H) || !z16) {
                return false;
            }
            if (!((d3Var.getType() & 134217728) != 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f194179J = getIntent().getStringExtra("titile");
        this.V = getIntent().getBooleanExtra("can_go_to_profile", false);
        setMMTitle(X6());
        setBackBtn(new k0(this));
        if (!this.N) {
            addTextOptionMenu(1, getString(R.string.v5), new m0(this), null, this.F == 16 ? xa.RED : xa.GREEN);
            enableOptionMenu(1, false);
        }
        j1.i();
        j1.n().f345592b.a(x.CTRL_INDEX, this);
        boolean booleanExtra = getIntent().getBooleanExtra("need_show_all_selected", false);
        this.U = booleanExtra;
        if (booleanExtra) {
            View viewFindViewById = findViewById(R.id.bsd);
            this.K = viewFindViewById;
            ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.bsc);
            this.L = imageView;
            imageView.setVisibility(0);
            this.M = true;
            p7();
            this.K.setOnClickListener(new n0(this));
            if (!this.T) {
                j1.i();
                Cursor cursorU = ((u1) ((i3) j1.s(i3.class))).fa().U(this.I, "", this.G, "", new ArrayList());
                Set set = this.R;
                if (cursorU != null) {
                    cursorU.moveToFirst();
                    while (!cursorU.isAfterLast()) {
                        d3 d3Var = new d3();
                        d3Var.convertFrom(cursorU);
                        if (o7(d3Var)) {
                            ((HashSet) this.Q).add(d3Var.h1());
                        } else {
                            ((HashSet) set).add(d3Var.h1());
                        }
                        cursorU.moveToNext();
                    }
                    cursorU.close();
                }
                ((LinkedList) this.D.f266046r).addAll(set);
                q7();
            }
        } else {
            View viewFindViewById2 = findViewById(R.id.bsd);
            this.K = viewFindViewById2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/contact/privacy/SelectPrivacyContactsFromRangeUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/ui/contact/privacy/SelectPrivacyContactsFromRangeUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (getIntent().getIntExtra("last_page_source_type", 0) == 1) {
            n.a(getIntent().getIntExtra("key_label_click_source", 0), 5L, 0L, 0L, 0L);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.i();
        j1.n().f345592b.s(x.CTRL_INDEX, this);
        this.D.k();
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.SelectPrivacyContactsFromRangeUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
    }

    public final void p7() {
        if (this.M) {
            ss1.n.a(this.L, "checkbox_cell_on");
        } else {
            ss1.n.a(this.L, "checkbox_cell_off");
        }
    }

    public final void q7() {
        if (this.N) {
            return;
        }
        if (((LinkedList) this.D.f266046r).size() > 0) {
            updateOptionMenuText(1, getString(R.string.v5) + "(" + ((LinkedList) this.D.f266046r).size() + ")");
            enableOptionMenu(1, true);
        } else {
            updateOptionMenuText(1, getString(R.string.v5));
            enableOptionMenu(1, false);
        }
        if (this.U) {
            int size = ((LinkedList) this.D.f266046r).size();
            Cursor cursor = this.D.f266042n;
            if (size == (cursor != null ? cursor.getCount() : 0)) {
                if (this.M) {
                    return;
                }
                this.M = true;
                p7();
                return;
            }
            if (this.M) {
                this.M = false;
                p7();
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(d dVar) {
        if (!(dVar instanceof u)) {
            return false;
        }
        return ((LinkedList) this.D.f266046r).contains(((u) dVar).f193896y);
    }
}
