package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.listview.AnimatedExpandableListView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class SnsLabelUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int D = 0;
    public ArrayList A;
    public ArrayList B;
    public ArrayList C;

    /* renamed from: e, reason: collision with root package name */
    public AnimatedExpandableListView f157447e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f157448f;

    /* renamed from: g, reason: collision with root package name */
    public String f157449g;

    /* renamed from: h, reason: collision with root package name */
    public String f157450h;

    /* renamed from: i, reason: collision with root package name */
    public String f157451i;

    /* renamed from: m, reason: collision with root package name */
    public String f157452m;

    /* renamed from: n, reason: collision with root package name */
    public q04.a f157453n;

    /* renamed from: o, reason: collision with root package name */
    public int f157454o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f157455p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f157456q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f157457r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f157458s = false;

    /* renamed from: t, reason: collision with root package name */
    public int f157459t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f157460u;

    /* renamed from: v, reason: collision with root package name */
    public String f157461v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayList f157462w;

    /* renamed from: x, reason: collision with root package name */
    public int f157463x;

    /* renamed from: y, reason: collision with root package name */
    public int f157464y;

    /* renamed from: z, reason: collision with root package name */
    public ArrayList f157465z;

    public static /* synthetic */ q04.a K6(SnsLabelUI snsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        q04.a aVar = snsLabelUI.f157453n;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return aVar;
    }

    public static void L6(SnsLabelUI snsLabelUI, int i16, ArrayList arrayList, String str, View view) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        snsLabelUI.getClass();
        SnsMethodCalculate.markStartTimeMs("insertOrRemove", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        q04.a aVar = snsLabelUI.f157453n;
        if (aVar == null || aVar.f332099g != 1) {
            if (arrayList.contains(str)) {
                arrayList.remove(str);
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.drawable.f38060oo);
            } else {
                arrayList.add(str);
                if (i16 == 1) {
                    ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.checkbox_selected);
                } else {
                    ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.checkbox_selected_red);
                }
            }
        } else if (arrayList.contains(str)) {
            arrayList.remove(str);
            if (i16 == 1) {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_unselected);
            } else {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_unselected_red);
            }
        } else {
            arrayList.add(str);
            if (i16 == 1) {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_selected);
            } else {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_selected_red);
            }
        }
        SnsMethodCalculate.markEndTimeMs("insertOrRemove", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    public static /* synthetic */ ArrayList M6(SnsLabelUI snsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        ArrayList arrayList = snsLabelUI.f157448f;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return arrayList;
    }

    public static /* synthetic */ ArrayList N6(SnsLabelUI snsLabelUI, ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        snsLabelUI.f157448f = arrayList;
        SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return arrayList;
    }

    public static /* synthetic */ ArrayList O6(SnsLabelUI snsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        ArrayList arrayList = snsLabelUI.A;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return arrayList;
    }

    public static /* synthetic */ int P6(SnsLabelUI snsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        int i16 = snsLabelUI.f157459t;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return i16;
    }

    public static /* synthetic */ int Q6(SnsLabelUI snsLabelUI, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        snsLabelUI.f157459t = i16;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return i16;
    }

    public static /* synthetic */ AnimatedExpandableListView R6(SnsLabelUI snsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        AnimatedExpandableListView animatedExpandableListView = snsLabelUI.f157447e;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return animatedExpandableListView;
    }

    public final void S6() {
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("checkInnerSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        ArrayList arrayList2 = this.f157448f;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            ArrayList arrayList3 = this.f157453n.f332103k;
            if (arrayList3 != null) {
                arrayList3.clear();
            }
            ArrayList arrayList4 = this.f157453n.f332104l;
            if (arrayList4 != null) {
                arrayList4.clear();
            }
            SnsMethodCalculate.markEndTimeMs("checkInnerSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        int i16 = this.f157454o;
        if (i16 == 2 && (arrayList = this.f157453n.f332103k) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!this.f157448f.contains(str)) {
                    arrayList5.add(str);
                }
            }
            this.f157453n.f332103k.removeAll(arrayList5);
        } else if (i16 == 3) {
            Iterator it5 = this.f157453n.f332104l.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (!this.f157448f.contains(str2)) {
                    arrayList5.add(str2);
                }
            }
            this.f157453n.f332104l.removeAll(arrayList5);
        }
        SnsMethodCalculate.markEndTimeMs("checkInnerSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    public final void T6() {
        ArrayList arrayListP1;
        SnsMethodCalculate.markStartTimeMs("checkOuterSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        ArrayList arrayList = this.f157448f;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f157449g = "";
            SnsMethodCalculate.markEndTimeMs("checkOuterSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        String str = this.f157449g;
        if (str != null && (arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(str.split(","))) != null) {
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!this.f157448f.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            arrayListP1.removeAll(arrayList2);
            this.f157449g = com.tencent.mm.sdk.platformtools.x8.c1(arrayListP1, ",");
        }
        SnsMethodCalculate.markEndTimeMs("checkOuterSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    public final int U6() {
        SnsMethodCalculate.markStartTimeMs("getTagToLabelFailedTime", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().l(335874, 0)).intValue();
        SnsMethodCalculate.markEndTimeMs("getTagToLabelFailedTime", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return iIntValue;
    }

    public final void V6() {
        SnsMethodCalculate.markStartTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsMethodCalculate.markStartTimeMs("isSelectChange", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        q04.a aVar = this.f157453n;
        int i16 = aVar.f332100h;
        boolean z16 = true;
        if (i16 == this.f157454o ? (i16 != 2 || (com.tencent.mm.sdk.platformtools.x8.c1(aVar.f332103k, ",").equals(this.f157449g) && com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332105m, ",").equals(this.f157450h) && com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332107o, ",").equals(this.f157451i))) && (i16 != 3 || (com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332104l, ",").equals(this.f157449g) && com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332106n, ",").equals(this.f157450h) && com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332108p, ",").equals(this.f157451i))) : (i16 != 2 || (aVar.f332103k.size() == 0 && this.f157453n.f332105m.size() == 0)) && ((i16 != 3 || (this.f157453n.f332104l.size() == 0 && this.f157453n.f332106n.size() == 0)) && i16 != 1 && i16 != 0)) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isSelectChange", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        if (z16) {
            tw4.e1.J(this, true, getString(R.string.jbg), "", getString(R.string.jbf), getString(R.string.jbe), new vi(this), new wi(this));
        } else {
            W6();
        }
        SnsMethodCalculate.markEndTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    public final void W6() {
        SnsMethodCalculate.markStartTimeMs("goBackWithStates", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        Intent intent = new Intent();
        intent.putExtra("Ktag_range_index", this.f157454o);
        int i16 = this.f157454o;
        if (i16 == 2 || i16 == 3) {
            T6();
            intent.putExtra("Klabel_name_list", this.f157449g);
            intent.putExtra("Kother_user_name_list", this.f157450h);
            intent.putExtra("Kchat_room_name_list", this.f157451i);
        }
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("goBackWithStates", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    public final void X6() {
        SnsMethodCalculate.markStartTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11455, "", "", Integer.valueOf(this.f157463x), 0);
        SnsMethodCalculate.markStartTimeMs("RecordTagToLabelFailed", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().l(335874, 0)).intValue() + 1;
        rg0.j1.i();
        rg0.j1.u().d().w(335874, Integer.valueOf(iIntValue));
        SnsMethodCalculate.markEndTimeMs("RecordTagToLabelFailed", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        this.A = null;
        this.f157458s = false;
        this.f157457r = false;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157460u;
        if (r3Var != null && r3Var.isShowing()) {
            this.f157460u.dismiss();
        }
        if (this.f157456q) {
            this.f157456q = false;
            SnsMethodCalculate.markEndTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        } else {
            tw4.e1.m(this, U6() > 1 ? R.string.f48986jc2 : R.string.f48987jc3, R.string.f46478x1, new mi(this));
            SnsMethodCalculate.markEndTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        }
    }

    public final void Y6() {
        SnsMethodCalculate.markStartTimeMs("saveAndExit", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        Intent intent = new Intent();
        q04.a aVar = this.f157453n;
        int i16 = aVar.f332100h;
        if (i16 == 2) {
            this.f157449g = com.tencent.mm.sdk.platformtools.x8.c1(aVar.f332103k, ",");
            this.f157450h = com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332105m, ",");
            this.f157451i = com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332107o, ",");
            this.f157452m = com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332109q, ",");
            T6();
            intent.putExtra("Klabel_name_list", this.f157449g);
            intent.putExtra("Kother_user_name_list", this.f157450h);
            intent.putExtra("Kchat_room_name_list", this.f157451i);
            intent.putExtra("KNew_label_name_list", this.f157452m);
        } else if (i16 == 3) {
            this.f157449g = com.tencent.mm.sdk.platformtools.x8.c1(aVar.f332104l, ",");
            this.f157450h = com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332106n, ",");
            this.f157451i = com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332108p, ",");
            this.f157452m = com.tencent.mm.sdk.platformtools.x8.c1(this.f157453n.f332110r, ",");
            T6();
            intent.putExtra("Klabel_name_list", this.f157449g);
            intent.putExtra("Kother_user_name_list", this.f157450h);
            intent.putExtra("Kchat_room_name_list", this.f157451i);
            intent.putExtra("KNew_label_name_list", this.f157452m);
        }
        intent.putExtra("Ktag_range_index", this.f157453n.f332100h);
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("saveAndExit", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            V6();
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return zDispatchKeyEvent;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        return R.layout.cs8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        boolean booleanExtra = getIntent().getBooleanExtra("KLabel_is_filter_private", false);
        this.f157447e = (AnimatedExpandableListView) findViewById(R.id.n9k);
        ArrayList arrayList = (ArrayList) ((kz2.b) lz2.a.a()).d();
        this.f157448f = arrayList;
        q04.a aVar = this.f157453n;
        aVar.f332102j = booleanExtra;
        aVar.h(arrayList);
        S6();
        AbsListView.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, -2);
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.f36680hi);
        View view = new View(this);
        view.setLayoutParams(layoutParams);
        this.f157447e.addHeaderView(view);
        this.f157447e.setAdapter(this.f157453n);
        int i16 = this.f157453n.f332100h;
        if (i16 == 2) {
            this.f157447e.expandGroup(2);
        } else if (i16 == 3) {
            this.f157447e.expandGroup(3);
        }
        this.f157447e.setOnGroupClickListener(new pi(this));
        this.f157447e.setOnChildClickListener(new qi(this));
        setBackBtn(new ri(this));
        addTextOptionMenu(0, getString(R.string.jbc), new si(this), null, com.tencent.mm.ui.xa.GREEN);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "requestCode:%d resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == -1 && i16 == 4003) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "the Activity completed", null);
            String stringExtra = intent.getStringExtra("Select_Contacts_To_Create_New_Label");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                Intent intent2 = new Intent();
                intent2.putExtra("Select_Contact", stringExtra);
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "startActivity ContactEditLabel ", null);
                    oq4.l.n(getContext(), "label", ".ui.ContactEditLabel", intent2, 4002);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "startActivity ContactLabelEditUI ", null);
                    oq4.l.n(getContext(), "label", ".ui.ContactLabelEditUI", intent2, 4002);
                }
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                return;
            }
            String stringExtra2 = intent.getStringExtra("Select_Contact");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "dz[onActivityResult] %s", stringExtra2 + "");
            int i18 = this.f157459t;
            if (i18 == 2) {
                this.f157453n.f332105m.clear();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    this.f157453n.f332105m.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(",")));
                    this.f157453n.f332100h = this.f157459t;
                }
            } else if (i18 == 3) {
                this.f157453n.f332106n.clear();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    this.f157453n.f332106n.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(",")));
                    this.f157453n.f332100h = this.f157459t;
                }
            }
            this.f157453n.notifyDataSetChanged();
            this.f157447e.expandGroup(this.f157459t);
            str = "onActivityResult";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsLabelUI";
        } else {
            if (i17 == -1 && i16 == 4001) {
                String stringExtra3 = intent.getStringExtra("Select_Contact");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "dz[onActivityResult] %s", stringExtra3 + "");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
                    Intent intent3 = new Intent();
                    intent3.putExtra("Select_Contact", stringExtra3);
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "startActivity ContactEditLabel ", null);
                        oq4.l.n(getContext(), "label", ".ui.ContactEditLabel", intent3, 4002);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "startActivity ContactLabelEditUI ", null);
                        oq4.l.n(getContext(), "label", ".ui.ContactLabelEditUI", intent3, 4002);
                    }
                }
            } else if (i17 == 0 && i16 == 4002 && intent != null) {
                String stringExtra4 = intent.getStringExtra("k_sns_label_add_label");
                this.f157461v = intent.getStringExtra("k_sns_label_add_label");
                this.f157462w = intent.getStringArrayListExtra("k_sns_label_add_label_usernames");
                this.f157447e.postDelayed(new ui(this, stringExtra4), 600L);
            } else if (i17 == -1 && i16 == 4004) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "the Activity completed", null);
                String stringExtra5 = intent.getStringExtra("select_chatrooms");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "dz[onActivityResult] %s", stringExtra5 + "");
                int i19 = this.f157459t;
                if (i19 == 2) {
                    this.f157453n.f332107o.clear();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra5)) {
                        this.f157453n.f332107o.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra5.split(",")));
                        this.f157453n.f332100h = this.f157459t;
                    }
                } else if (i19 == 3) {
                    this.f157453n.f332108p.clear();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra5)) {
                        this.f157453n.f332108p.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra5.split(",")));
                        this.f157453n.f332100h = this.f157459t;
                    }
                }
                this.f157453n.notifyDataSetChanged();
                this.f157447e.expandGroup(this.f157459t);
            }
            str = "onActivityResult";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsLabelUI";
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "onCreate", null);
        super.onCreate(bundle);
        setMMTitle(R.string.f49012jg0);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(292, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(g61.c.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(638, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        q04.a aVar = new q04.a(this);
        this.f157453n = aVar;
        ni niVar = new ni(this);
        SnsMethodCalculate.markStartTimeMs("setInnerClickListener", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        aVar.f332111s = niVar;
        SnsMethodCalculate.markEndTimeMs("setInnerClickListener", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        Intent intent = getIntent();
        if (intent == null) {
            this.f157454o = 0;
            this.f157453n.f332099g = 0;
            this.f157449g = null;
            this.f157450h = null;
            this.f157451i = null;
        } else {
            this.f157455p = intent.getBooleanExtra("Kis_from_text_status", false);
            this.f157454o = intent.getIntExtra("KLabel_range_index", 0);
            this.f157453n.f332099g = intent.getIntExtra("k_sns_label_ui_style", 0);
            this.f157449g = intent.getStringExtra("Klabel_name_list");
            this.f157450h = intent.getStringExtra("Kother_user_name_list");
            this.f157451i = intent.getStringExtra("Kchat_room_name_list");
            this.f157464y = getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 10);
            if (!TextUtils.isEmpty(intent.getStringExtra("k_sns_label_ui_title"))) {
                setMMTitle(intent.getStringExtra("k_sns_label_ui_title"));
            }
        }
        q04.a aVar2 = this.f157453n;
        aVar2.f332100h = this.f157454o;
        aVar2.f332101i = this.f157455p;
        if (aVar2.f332099g == 1) {
            findViewById(R.id.n9l).setBackgroundResource(R.color.f35550f3);
        }
        int i16 = this.f157454o;
        if (i16 == 2) {
            if (!TextUtils.isEmpty(this.f157449g)) {
                this.f157453n.f332103k = com.tencent.mm.sdk.platformtools.x8.P1(this.f157449g.split(","));
            }
            if (!TextUtils.isEmpty(this.f157450h)) {
                this.f157453n.f332105m = com.tencent.mm.sdk.platformtools.x8.P1(this.f157450h.split(","));
            }
            String str = this.f157451i;
            if (str != null && !str.isEmpty()) {
                this.f157453n.f332107o = com.tencent.mm.sdk.platformtools.x8.P1(this.f157451i.split(","));
            }
        } else if (i16 == 3) {
            if (!TextUtils.isEmpty(this.f157449g)) {
                this.f157453n.f332104l = com.tencent.mm.sdk.platformtools.x8.P1(this.f157449g.split(","));
            }
            if (!TextUtils.isEmpty(this.f157450h)) {
                this.f157453n.f332106n = com.tencent.mm.sdk.platformtools.x8.P1(this.f157450h.split(","));
            }
            String str2 = this.f157451i;
            if (str2 != null && !str2.isEmpty()) {
                this.f157453n.f332108p = com.tencent.mm.sdk.platformtools.x8.P1(this.f157451i.split(","));
            }
        }
        SnsMethodCalculate.markStartTimeMs("getTagNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        rg0.j1.i();
        if (((Boolean) rg0.j1.u().d().l(335873, Boolean.TRUE)).booleanValue()) {
            this.f157457r = true;
            this.f157458s = true;
            if (U6() >= 1) {
                this.f157456q = true;
            }
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.d3(1));
        }
        SnsMethodCalculate.markEndTimeMs("getTagNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        initView();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        rg0.j1.i();
        rg0.j1.n().f345592b.s(292, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(g61.c.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(638, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        super.onDestroy();
        lp1.g.f299044a.j("SnsPublishProcess", "privacyPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), jp1.u.f281697e);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        AnimatedExpandableListView animatedExpandableListView;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "onResume", null);
        if (this.f157453n != null && this.f157461v == null && (animatedExpandableListView = this.f157447e) != null) {
            animatedExpandableListView.postDelayed(new ki(this), 600L);
        }
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x024f  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r17, int r18, java.lang.String r19, com.tencent.mm.modelbase.n1 r20) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsLabelUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
