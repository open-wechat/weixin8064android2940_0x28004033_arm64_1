package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavTagPanel;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.jm0;

/* loaded from: classes3.dex */
public class FavTagEditUI extends MMActivity {

    /* renamed from: t */
    public static final /* synthetic */ int f94867t = 0;

    /* renamed from: e */
    public vz1.d2 f94868e;

    /* renamed from: f */
    public List f94869f;

    /* renamed from: g */
    public FavTagPanel f94870g;

    /* renamed from: h */
    public FavTagPanel f94871h;

    /* renamed from: i */
    public ListView f94872i;

    /* renamed from: m */
    public ListView f94873m;

    /* renamed from: n */
    public TextView f94874n;

    /* renamed from: o */
    public com.tencent.mm.plugin.fav.ui.adapter.f f94875o;

    /* renamed from: p */
    public com.tencent.mm.plugin.fav.ui.adapter.g f94876p;

    /* renamed from: q */
    public boolean f94877q;

    /* renamed from: r */
    public final ArrayList f94878r = new ArrayList();

    /* renamed from: s */
    public boolean f94879s = false;

    public final void K6() {
        if (this.f94877q) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavTagEditUI", "match max length, disable finish button", null);
            if (isOptionMenuEnable(0)) {
                enableOptionMenu(0, false);
                return;
            }
            return;
        }
        vz1.d2 d2Var = this.f94868e;
        if (d2Var == null) {
            if (this.f94871h.getTagCount() > 0 || this.f94871h.getEditText().length() > 0) {
                if (isOptionMenuEnable(0)) {
                    return;
                }
                enableOptionMenu(0, true);
                return;
            } else {
                if (isOptionMenuEnable(0)) {
                    enableOptionMenu(0, false);
                    return;
                }
                return;
            }
        }
        if (d2Var.field_tagProto.f402530e.size() != this.f94871h.getTagCount() || this.f94871h.getEditText().length() > 0) {
            if (isOptionMenuEnable(0)) {
                return;
            }
            enableOptionMenu(0, true);
            return;
        }
        ArrayList<String> tagList = this.f94871h.getTagList();
        for (int i16 = 0; i16 < tagList.size(); i16++) {
            if (!tagList.get(i16).equals(this.f94868e.field_tagProto.f402530e.get(i16))) {
                if (isOptionMenuEnable(0)) {
                    return;
                }
                enableOptionMenu(0, true);
                return;
            }
        }
        if (isOptionMenuEnable(0)) {
            enableOptionMenu(0, false);
        }
    }

    public final void L6() {
        tw4.e1.z(getContext(), getString(R.string.cc0), "", getString(R.string.ib), getString(R.string.sg), new h6(this), null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.abx;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        long longExtra = getIntent().getLongExtra("key_fav_item_id", -1L);
        if (-1 != longExtra) {
            this.f94868e = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(longExtra);
        }
        this.f94869f = getIntent().getStringArrayListExtra("key_fav_result_list");
        ArrayList<Integer> integerArrayListExtra = getIntent().getIntegerArrayListExtra("key_fav_item_ids");
        if (integerArrayListExtra != null) {
            ArrayList arrayList = this.f94878r;
            arrayList.clear();
            for (int i16 = 0; i16 < integerArrayListExtra.size(); i16++) {
                arrayList.add(((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().z7(integerArrayListExtra.get(i16).intValue()));
            }
        }
        this.f94871h = (FavTagPanel) findViewById(R.id.dwl);
        this.f94872i = (ListView) findViewById(R.id.nx4);
        this.f94873m = (ListView) findViewById(R.id.mfk);
        this.f94874n = (TextView) findViewById(R.id.jdc);
        this.f94871h.k(true);
        this.f94871h.setTagEditTextBG(R.drawable.b4q);
        this.f94871h.setIsAllowEnterCharacter(true);
        this.f94871h.setCallBack(new i6(this));
        this.f94871h.postDelayed(new j6(this), 100L);
        vz1.d2 d2Var = this.f94868e;
        if (d2Var != null) {
            FavTagPanel favTagPanel = this.f94871h;
            LinkedList linkedList = d2Var.field_tagProto.f402530e;
            favTagPanel.r(linkedList, linkedList);
        } else {
            List list = this.f94869f;
            if (list != null) {
                this.f94871h.r(list, list);
            }
        }
        k6 k6Var = new k6(this, getContext());
        this.f94875o = k6Var;
        k6Var.f94937i = new l6(this);
        vz1.d2 d2Var2 = this.f94868e;
        LinkedList linkedList2 = d2Var2 == null ? null : d2Var2.field_tagProto.f402530e;
        Set set = k6Var.f94935g;
        ((HashSet) set).clear();
        if (linkedList2 != null) {
            set.addAll(linkedList2);
        }
        vz1.d2 d2Var3 = this.f94868e;
        if (d2Var3 != null && !d2Var3.field_tagProto.f402529d.isEmpty()) {
            View viewInflate = View.inflate(getContext(), R.layout.ac0, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.dve);
            textView.setText(getString(R.string.cc1));
            textView.setVisibility(0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f3);
            FavTagPanel favTagPanel2 = (FavTagPanel) viewInflate.findViewById(R.id.dwm);
            this.f94870g = favTagPanel2;
            favTagPanel2.setVisibility(0);
            FavTagPanel favTagPanel3 = this.f94870g;
            jm0 jm0Var = this.f94868e.field_tagProto;
            favTagPanel3.r(jm0Var.f402530e, jm0Var.f402529d);
            this.f94870g.setBackgroundResource(R.drawable.bfk);
            this.f94870g.setPadding(0, 0, 0, dimensionPixelSize);
            this.f94870g.setCallBack(new m6(this));
            this.f94872i.addHeaderView(viewInflate);
        }
        if (((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).sb().c() > 0) {
            this.f94872i.addHeaderView(View.inflate(getContext(), R.layout.abz, null));
        }
        this.f94872i.setAdapter((ListAdapter) this.f94875o);
        this.f94872i.setOnTouchListener(new n6(this));
        z5 z5Var = new z5(this, getContext());
        this.f94876p = z5Var;
        this.f94873m.setAdapter((ListAdapter) z5Var);
        this.f94873m.setOnTouchListener(new a6(this));
        boolean booleanExtra = getIntent().getBooleanExtra("key_fav_is_add_tag", false);
        this.f94879s = booleanExtra;
        if (booleanExtra) {
            setMMTitle(R.string.c_a);
        } else {
            setMMTitle(R.string.ca4);
        }
        setBackBtn(new f6(this));
        addTextOptionMenu(0, getString(R.string.v5), new g6(this), null, com.tencent.mm.ui.xa.GREEN);
        K6();
        if (this.f94868e != null) {
            ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(this.f94868e.field_localId));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        L6();
        return true;
    }
}
