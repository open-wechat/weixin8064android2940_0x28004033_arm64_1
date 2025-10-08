package com.tencent.mm.chatroom.ui;

import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes.dex */
public class ModRemarkRoomNameUI extends MMActivity implements y45.v {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f60885s = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMClearEditText f60886e;

    /* renamed from: f, reason: collision with root package name */
    public View f60887f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f60888g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f60889h;

    /* renamed from: i, reason: collision with root package name */
    public Button f60890i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f60891m;

    /* renamed from: n, reason: collision with root package name */
    public ScrollView f60892n;

    /* renamed from: o, reason: collision with root package name */
    public InputPanelLinearLayout f60893o;

    /* renamed from: p, reason: collision with root package name */
    public String f60894p;

    /* renamed from: q, reason: collision with root package name */
    public int f60895q;

    /* renamed from: r, reason: collision with root package name */
    public String f60896r;

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRoomNameUI", "keyboard show %s, keyboardHeight %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (!z16) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f60890i.getLayoutParams();
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36474bu);
            layoutParams.topMargin = 0;
            this.f60890i.setLayoutParams(layoutParams);
            InputPanelLinearLayout inputPanelLinearLayout = this.f60893o;
            inputPanelLinearLayout.setPadding(inputPanelLinearLayout.getPaddingLeft(), this.f60893o.getPaddingTop(), this.f60893o.getPaddingRight(), 0);
            this.f60892n.scrollBy(0, 0);
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f60890i.getLayoutParams();
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36506cn);
        layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.f36506cn);
        this.f60890i.setLayoutParams(layoutParams2);
        InputPanelLinearLayout inputPanelLinearLayout2 = this.f60893o;
        inputPanelLinearLayout2.setPadding(inputPanelLinearLayout2.getPaddingLeft(), this.f60893o.getPaddingTop(), this.f60893o.getPaddingRight(), i16);
        int height = this.f60892n.getHeight();
        this.f60893o.requestLayout();
        this.f60893o.post(new p4(this, height));
    }

    public final void K6(boolean z16) {
        if (this.f60887f == null) {
            return;
        }
        if (z16 && dw4.b.f216875a.g(true)) {
            View view = this.f60887f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI", "updateClearBtnVisable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI", "updateClearBtnVisable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f60887f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI", "updateClearBtnVisable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI", "updateClearBtnVisable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c2e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View view;
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f60892n = (ScrollView) findViewById(R.id.mcm);
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.hdf);
        this.f60893o = inputPanelLinearLayout;
        inputPanelLinearLayout.a(this);
        this.f60886e = (MMClearEditText) findViewById(R.id.jpm);
        this.f60887f = findViewById(R.id.d9a);
        this.f60888g = (TextView) findViewById(R.id.jpo);
        this.f60889h = (TextView) findViewById(R.id.jpn);
        this.f60890i = (Button) findViewById(R.id.kao);
        this.f60891m = (TextView) findViewById(R.id.dhj);
        ImageView imageView = (ImageView) findViewById(R.id.bgj);
        View viewFindViewById = findViewById(R.id.f40308bh1);
        this.f60895q = getIntent().getIntExtra("Key_Scenen", 0);
        this.f60894p = getIntent().getStringExtra("Key_Room_Id");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRoomNameUI", "scene %d, roomId %s", Integer.valueOf(this.f60895q), this.f60894p);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f60894p)) {
            finish();
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f60894p, true);
        if (((int) d3VarN.f61774x2) > 0) {
            if (this.f60895q == 3) {
                x05.a.a(imageView, nt0.w1.s());
            } else {
                x05.a.a(imageView, d3VarN.h1());
            }
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strS0 = d3VarN.S0();
        if (strS0 == null) {
            strS0 = "";
        }
        ((w90.e) xVar).getClass();
        CharSequence charSequenceI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, strS0);
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        String strF0 = d3VarN.F0();
        if (strF0 == null) {
            strF0 = "";
        }
        ((w90.e) xVar2).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, strF0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRoomNameUI", "roomName %s, remarkName %s", charSequenceI, spannableStringI);
        int i16 = this.f60895q;
        if (i16 == 1) {
            this.f60888g.setText(R.string.i3r);
            this.f60889h.setText(R.string.gy_);
            this.f60886e.setText(charSequenceI);
            if (com.tencent.mm.sdk.platformtools.x8.J0(charSequenceI)) {
                this.f60886e.setHint(getString(R.string.i4x));
            }
            getString(R.string.f48673i40);
            getString(R.string.f48675i42);
        } else if (i16 == 2) {
            this.f60888g.setText(R.string.f48686i61);
            this.f60889h.setText(R.string.gya);
            this.f60886e.setText(spannableStringI);
            this.f60886e.setHint(R.string.f48686i61);
            CharSequence string = com.tencent.mm.sdk.platformtools.x8.J0(charSequenceI) ? getString(R.string.i4x) : charSequenceI;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) findViewById(R.id.f40309bh2);
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            String string2 = getString(R.string.gy9, string);
            ((w90.e) xVar3).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string2));
            TextView textView2 = (TextView) findViewById(R.id.f40310bh3);
            if (com.tencent.mm.sdk.platformtools.x8.J0(charSequenceI)) {
                textView2.setVisibility(8);
            } else {
                textView2.setOnClickListener(new k4(this, charSequenceI, textView2));
            }
            getString(R.string.itd);
        } else if (i16 != 3) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemarkRoomNameUI", "unknown scene %d, finish()", Integer.valueOf(i16));
            finish();
        } else {
            this.f60888g.setText(R.string.i5k);
            this.f60889h.setText(R.string.gy8);
            MMClearEditText mMClearEditText = this.f60886e;
            x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60894p);
            String strM = e2VarG0 != null ? e2VarG0.field_selfDisplayName : "";
            if (com.tencent.mm.sdk.platformtools.x8.K0(strM)) {
                strM = nt0.w1.m();
            }
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            SpannableString spannableStringI2 = com.tencent.mm.pluginsdk.ui.span.a0.i(this, strM);
            ((w90.e) xVar4).getClass();
            mMClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, spannableStringI2));
            getString(R.string.f48674i41);
            getString(R.string.i3z);
        }
        this.f60896r = this.f60886e.getText().toString();
        MMClearEditText mMClearEditText2 = this.f60886e;
        mMClearEditText2.setSelection(mMClearEditText2.getText().length());
        if (dw4.b.f216875a.g(true) && (view = this.f60887f) != null) {
            view.setOnClickListener(new l4(this));
            K6(this.f60886e.getText().length() > 0);
        }
        this.f60886e.addTextChangedListener(new m4(this));
        if (this.f60895q == 2) {
            a45.f fVarB = a45.f.b(this.f60886e);
            fVarB.f1004f = 0;
            fVarB.f1003e = 64;
            fVarB.f999a = false;
            fVarB.d(null);
        } else {
            a45.f fVarB2 = a45.f.b(this.f60886e);
            fVarB2.f1004f = 0;
            fVarB2.f1003e = 32;
            fVarB2.f999a = false;
            fVarB2.d(null);
        }
        this.f60886e.requestFocus();
        setBackBtn(new n4(this));
        this.f60890i.setOnClickListener(new o4(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f60894p = getIntent().getStringExtra("RoomInfo_Id");
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(t4.class);
    }
}
