package com.tencent.mm.chatroom.ui;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class SelectMemberUI extends MMActivity implements com.tencent.mm.ui.contact.k4, com.tencent.mm.ui.contact.m4 {

    /* renamed from: e */
    public ListView f61031e;

    /* renamed from: f */
    public MMEditText f61032f;

    /* renamed from: g */
    public View f61033g;

    /* renamed from: h */
    public View f61034h;

    /* renamed from: i */
    public SelectMemberScrollBar f61035i;

    /* renamed from: m */
    public com.tencent.mm.ui.contact.d5 f61036m;

    /* renamed from: n */
    public ab f61037n;

    /* renamed from: o */
    public com.tencent.mm.storage.e2 f61038o;

    /* renamed from: p */
    public String f61039p;

    /* renamed from: q */
    public String f61040q;

    /* renamed from: r */
    public HashSet f61041r;

    /* renamed from: s */
    public final Map f61042s = new HashMap();

    /* renamed from: t */
    public boolean f61043t;

    /* renamed from: u */
    public boolean f61044u;

    /* renamed from: v */
    public TextView f61045v;

    public BaseAdapter K6() {
        return this.f61037n;
    }

    public HashSet L6() {
        return new HashSet();
    }

    @Override // com.tencent.mm.ui.contact.k4
    public ListView M3() {
        return this.f61031e;
    }

    public HashSet M6() {
        return new HashSet();
    }

    public void N6() {
        String stringExtra = getIntent().getStringExtra("RoomInfo_Id");
        this.f61039p = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectMemberUI", "[getIntentParams] roomId:%s", stringExtra);
        this.f61038o = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(this.f61039p);
        getIntent().getIntExtra("from_scene", 0);
        this.f61040q = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f61043t = getIntent().getBooleanExtra("is_show_owner", true);
        this.f61044u = getIntent().getBooleanExtra("is_mulit_select_mode", false);
        this.f61041r = new HashSet();
    }

    public boolean O6() {
        return this.f61044u;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        return null;
    }

    public boolean P6() {
        return !(this instanceof SelectDelMemberUI);
    }

    public List Q6() {
        return this.f61038o.J0();
    }

    public void R6(View view, int i16, long j16) {
    }

    public void S6(View view, LinearLayout linearLayout, ImageButton imageButton, int i16, String str) {
        if (M6().contains(str)) {
            return;
        }
        boolean zContains = this.f61041r.contains(str);
        Map map = this.f61042s;
        if (zContains) {
            ((HashMap) map).remove(str);
            this.f61041r.remove(str);
            imageButton.setImageResource(R.drawable.oo);
            linearLayout.setTag(R.id.cec, Boolean.FALSE);
            return;
        }
        String str2 = null;
        if (view != null) {
            Object tag = view.getTag(R.id.tz5);
            if (tag instanceof String) {
                str2 = (String) tag;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            ((HashMap) map).put(str, str2);
        }
        this.f61041r.add(str);
        imageButton.setImageResource(R.raw.checkbox_selected);
        linearLayout.setTag(R.id.cec, Boolean.TRUE);
    }

    public boolean T6() {
        return !(this instanceof SelectAddRoomManagerUI);
    }

    @Override // com.tencent.mm.ui.contact.m4
    public void d4(String str, int i16, boolean z16) {
        runOnUiThread(new qa(this, str, i16));
    }

    @Override // com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cjx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str = this.f61040q;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        setMMTitle(str);
        this.f61031e = (ListView) findViewById(R.id.jf5);
        this.f61033g = findViewById(R.id.mjj);
        this.f61034h = findViewById(R.id.mjl);
        this.f61045v = (TextView) findViewById(R.id.dg2);
        com.tencent.mm.storage.e2 e2Var = this.f61038o;
        this.f61037n = new ab(this, this, e2Var, this.f61039p, e2Var.field_roomowner);
        HashSet hashSet = new HashSet();
        if (!(this instanceof SeeMemberRecordUI)) {
            hashSet.add(nt0.w1.s());
        }
        com.tencent.mm.ui.contact.d5 d5Var = new com.tencent.mm.ui.contact.d5(this, this.f61039p, 0, O6(), hashSet);
        this.f61036m = d5Var;
        d5Var.f194091i = this;
        this.f61031e.setAdapter((ListAdapter) K6());
        SelectMemberScrollBar selectMemberScrollBar = (SelectMemberScrollBar) findViewById(R.id.jft);
        this.f61035i = selectMemberScrollBar;
        selectMemberScrollBar.setOnScrollBarTouchListener(new la(this));
        if (P6()) {
            this.f61035i.setVisibility(0);
        } else {
            this.f61035i.setVisibility(8);
        }
        MMEditText mMEditText = (MMEditText) findViewById(R.id.mjh);
        this.f61032f = mMEditText;
        mMEditText.addTextChangedListener(new na(this));
        ab abVar = this.f61037n;
        View view = abVar.f61105o.f61034h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter", "loadData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter", "loadData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rg0.j1.e().j(new ta(abVar));
        setBackBtn(new oa(this));
        if (T6()) {
            this.f61031e.setOnItemClickListener(new pa(this));
        }
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectMemberUI", "[onCreate]", null);
        N6();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f61036m.k();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(sm.c.class);
    }

    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }
}
