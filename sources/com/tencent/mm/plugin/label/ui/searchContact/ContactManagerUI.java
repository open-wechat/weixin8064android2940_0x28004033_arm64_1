package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import dv0.j0;
import es2.x;
import ht4.x0;
import ht4.y0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import pb3.t0;
import r53.i3;
import rg0.j1;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0015\u0010\u0016R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000b\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/label/ui/searchContact/ContactManagerUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "Lht4/x0;", "Les2/x;", "Landroid/view/View;", "f", "Landroid/view/View;", "getMMainView", "()Landroid/view/View;", "setMMainView", "(Landroid/view/View;)V", "mMainView", "g", "getMEditFooter", "setMEditFooter", "mEditFooter", "i", "getMEmptyView", "setMEmptyView", "mEmptyView", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ContactManagerUI extends MMActivity implements u0, x0, x {
    public static final /* synthetic */ int A = 0;

    /* renamed from: f, reason: from kotlin metadata */
    public View mMainView;

    /* renamed from: g, reason: from kotlin metadata */
    public View mEditFooter;

    /* renamed from: h */
    public Button f134831h;

    /* renamed from: i, reason: from kotlin metadata */
    public View mEmptyView;

    /* renamed from: m */
    public WxRecyclerView f134833m;

    /* renamed from: n */
    public TextView f134834n;

    /* renamed from: q */
    public r3 f134837q;

    /* renamed from: s */
    public boolean f134839s;

    /* renamed from: w */
    public WxLinearLayoutManager f134843w;

    /* renamed from: e */
    public final int f134828e = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 50);

    /* renamed from: o */
    public String f134835o = "";

    /* renamed from: p */
    public final q3 f134836p = new q3();

    /* renamed from: r */
    public final HashSet f134838r = new HashSet();

    /* renamed from: t */
    public final q3 f134840t = new o(this);

    /* renamed from: u */
    public final oh5.g f134841u = oh5.h.a(new g(this));

    /* renamed from: v */
    public final oh5.g f134842v = oh5.h.a(new m(this));

    /* renamed from: x */
    public final oh5.g f134844x = oh5.h.a(new n(this));

    /* renamed from: y */
    public final oh5.g f134845y = oh5.h.a(new r(this));

    /* renamed from: z */
    public final MenuItem.OnMenuItemClickListener f134846z = new p(this);

    @Override // es2.x
    public void H0(fs2.u uVar) {
        M6();
    }

    public final f K6() {
        return (f) ((oh5.n) this.f134841u).getValue();
    }

    public final ContactDataItemList L6() {
        return (ContactDataItemList) ((oh5.n) this.f134842v).getValue();
    }

    public final void M6() {
        ArrayList arrayList;
        Button button = this.f134831h;
        kotlin.jvm.internal.o.d(button);
        ContactDataItemList contactDataItemListL6 = L6();
        kotlin.jvm.internal.o.d(contactDataItemListL6);
        button.setEnabled(contactDataItemListL6.A.size() > 0);
        ContactDataItemList contactDataItemListL62 = L6();
        kotlin.jvm.internal.o.d(contactDataItemListL62);
        if (contactDataItemListL62.A.size() > 0) {
            Button button2 = this.f134831h;
            kotlin.jvm.internal.o.d(button2);
            button2.setTextColor(getResources().getColor(R.color.v7));
        } else {
            Button button3 = this.f134831h;
            kotlin.jvm.internal.o.d(button3);
            button3.setTextColor(getResources().getColor(R.color.fb));
        }
        ContactDataItemList contactDataItemListL63 = L6();
        kotlin.jvm.internal.o.d(contactDataItemListL63);
        if (contactDataItemListL63.A.size() > 0) {
            Button button4 = this.f134831h;
            kotlin.jvm.internal.o.d(button4);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(getResources().getString(R.string.bod));
            sb6.append(" (");
            ContactDataItemList contactDataItemListL64 = L6();
            kotlin.jvm.internal.o.d(contactDataItemListL64);
            sb6.append(contactDataItemListL64.A.size());
            sb6.append(')');
            button4.setText(sb6.toString());
        } else {
            Button button5 = this.f134831h;
            kotlin.jvm.internal.o.d(button5);
            button5.setText(getResources().getString(R.string.bod));
        }
        TextView textView = this.f134834n;
        if (textView != null) {
            kotlin.jvm.internal.o.d(textView);
            textView.setVisibility(0);
            f fVarK6 = K6();
            ArrayList arrayList2 = fVarK6 != null ? fVarK6.f134878p : null;
            kotlin.jvm.internal.o.d(arrayList2);
            int size = arrayList2.size();
            if (size > 1) {
                TextView textView2 = this.f134834n;
                if (textView2 == null) {
                    return;
                }
                Resources resources = getResources();
                Object[] objArr = new Object[1];
                f fVarK62 = K6();
                arrayList = fVarK62 != null ? fVarK62.f134878p : null;
                kotlin.jvm.internal.o.d(arrayList);
                objArr[0] = arrayList.get(0);
                textView2.setText(resources.getString(R.string.bk6, objArr));
                return;
            }
            if (size != 1) {
                TextView textView3 = this.f134834n;
                if (textView3 == null) {
                    return;
                }
                textView3.setVisibility(8);
                return;
            }
            TextView textView4 = this.f134834n;
            if (textView4 == null) {
                return;
            }
            Resources resources2 = getResources();
            Object[] objArr2 = new Object[1];
            f fVarK63 = K6();
            arrayList = fVarK63 != null ? fVarK63.f134878p : null;
            kotlin.jvm.internal.o.d(arrayList);
            objArr2[0] = arrayList.get(0);
            textView4.setText(resources2.getString(R.string.bk9, objArr2));
        }
    }

    @Override // ht4.x0
    public void g(int i16, y0 stg, Object obj) {
        kotlin.jvm.internal.o.g(stg, "stg");
        kotlin.jvm.internal.o.g(obj, "obj");
        q3 q3Var = this.f134840t;
        if (q3Var != null) {
            q3Var.removeMessages(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT);
            q3Var.sendEmptyMessageDelayed(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, 400L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.cas;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2k;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String string;
        hideActionbarLine();
        String stringExtra = getIntent().getStringExtra("contact_search_query");
        this.f134835o = stringExtra;
        kotlin.jvm.internal.o.d(stringExtra);
        if (stringExtra.length() > 10) {
            String str = this.f134835o;
            kotlin.jvm.internal.o.d(str);
            String strSubstring = str.substring(0, 11);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            string = getString(R.string.bbd, strSubstring.concat("..."));
            kotlin.jvm.internal.o.d(string);
        } else {
            string = getString(R.string.bbd, this.f134835o);
            kotlin.jvm.internal.o.d(string);
        }
        setMMTitle(string);
        setBackBtn(this.f134846z, R.raw.actionbar_icon_dark_back);
        this.mMainView = findViewById(R.id.hsc);
        this.mEmptyView = findViewById(R.id.hs4);
        this.f134833m = (WxRecyclerView) findViewById(R.id.cas);
        this.f134834n = (TextView) findViewById(R.id.cej);
        this.f134843w = new WxLinearLayoutManager(this);
        WxRecyclerView wxRecyclerView = this.f134833m;
        kotlin.jvm.internal.o.d(wxRecyclerView);
        wxRecyclerView.setLayoutManager(this.f134843w);
        WxRecyclerView wxRecyclerView2 = this.f134833m;
        kotlin.jvm.internal.o.d(wxRecyclerView2);
        wxRecyclerView2.setHasFixedSize(true);
        this.mEditFooter = findViewById(R.id.d61);
        Button button = (Button) findViewById(R.id.ctd);
        this.f134831h = button;
        if (button != null) {
            button.setOnClickListener(new l(this));
        }
        WxRecyclerView wxRecyclerView3 = this.f134833m;
        kotlin.jvm.internal.o.d(wxRecyclerView3);
        oh5.g gVar = this.f134844x;
        wxRecyclerView3.setAdapter((t0) ((oh5.n) gVar).getValue());
        f fVarK6 = K6();
        if (fVarK6 != null) {
            fVarK6.f134872g = L6();
        }
        f fVarK62 = K6();
        if (fVarK62 != null) {
            fVarK62.f134873h = this;
        }
        t0 t0Var = (t0) ((oh5.n) gVar).getValue();
        if (t0Var != null) {
            t0Var.A = (q) ((oh5.n) this.f134845y).getValue();
        }
        Button button2 = this.f134831h;
        if (button2 != null) {
            button2.setEnabled(false);
        }
        kz2.n.a(getIntent().getIntExtra("key_label_click_source", 0), 1L, 0L, 0L, 0L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        removeAllOptionMenu();
        View view = this.mEditFooter;
        kotlin.jvm.internal.o.d(view);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/searchContact/ContactManagerUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/label/ui/searchContact/ContactManagerUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Button button = this.f134831h;
        kotlin.jvm.internal.o.d(button);
        button.setEnabled(false);
        Button button2 = this.f134831h;
        kotlin.jvm.internal.o.d(button2);
        button2.setTextColor(getResources().getColor(R.color.fb));
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
        j1.n().f345592b.a(3990, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((u1) ((i3) j1.s(i3.class))).fa().e(this);
        j1.n().f345592b.s(3990, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 != 4 || event.getAction() != 0) {
            return super.onKeyDown(i16, event);
        }
        finish();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        String errMsg;
        kotlin.jvm.internal.o.g(scene, "scene");
        m2.j("MicroMsg.Label.ContactLabelManagerUI", "cpan[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (scene instanceof j0) {
            r3 r3Var = this.f134837q;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f134837q = null;
            }
            if (i16 == 0 && i17 == 0) {
                co.a.makeText(this, getString(R.string.bbf), 0).show();
                HashSet hashSet = this.f134838r;
                List list = ((j0) scene).f216346e;
                hashSet.addAll(list);
                f fVarK6 = K6();
                if (fVarK6 != null) {
                    fVarK6.f134871f = hashSet;
                }
                kotlin.jvm.internal.o.f(list, "getNames(...)");
                ContactDataItemList contactDataItemListL6 = L6();
                kotlin.jvm.internal.o.d(contactDataItemListL6);
                contactDataItemListL6.A.removeAll(list);
                M6();
                this.f134839s = true;
                return;
            }
            if (i17 != -3503) {
                r1 r1Var = new r1(this);
                if (i17 == -3500) {
                    j0 j0Var = (j0) scene;
                    errMsg = getString(R.string.bba, Integer.valueOf(j0Var.f216352n - ((LinkedList) j0Var.f216346e).size()));
                } else {
                    errMsg = scene.getReqResp().getRespObj().getErrMsg();
                    if (x8.K0(errMsg)) {
                        errMsg = ((j0) scene).K() == null ? getString(R.string.bbb) : getString(R.string.bbc);
                    }
                }
                r1Var.g(errMsg);
                r1Var.m(R.string.x1);
                r1Var.l(t.f134893a);
                r1Var.o();
                return;
            }
            r1 r1Var2 = new r1(this);
            String errMsg2 = scene.getReqResp().getRespObj().getErrMsg();
            String string = getString(R.string.bbc);
            boolean z16 = x8.f182599a;
            if (errMsg2 == null) {
                errMsg2 = string;
            }
            r1Var2.g(errMsg2);
            r1Var2.a(true);
            r1Var2.j(getString(R.string.hmr));
            r1Var2.m(R.string.hms);
            r1Var2.b(new s(this));
            r1Var2.o();
        }
    }

    public final void setMEditFooter(View view) {
        this.mEditFooter = view;
    }

    public final void setMEmptyView(View view) {
        this.mEmptyView = view;
    }

    public final void setMMainView(View view) {
        this.mMainView = view;
    }
}
