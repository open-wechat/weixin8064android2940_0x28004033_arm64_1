package com.tencent.mm.plugin.game.ui.message;

import android.content.res.Resources;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import vt2.s1;

/* loaded from: classes9.dex */
public class GameMsgCenterUI extends MMActivity {

    /* renamed from: e */
    public int f133040e;

    /* renamed from: g */
    public TextView f133042g;

    /* renamed from: h */
    public TabItemView f133043h;

    /* renamed from: i */
    public TabItemView f133044i;

    /* renamed from: m */
    public CustomViewPager f133045m;

    /* renamed from: n */
    public c f133046n;

    /* renamed from: o */
    public r f133047o;

    /* renamed from: p */
    public int f133048p;

    /* renamed from: q */
    public int f133049q;

    /* renamed from: f */
    public int f133041f = 0;

    /* renamed from: r */
    public int f133050r = 0;

    public static class GameMsgCenterFragment extends HellAndroidXFragment {

        /* renamed from: d */
        public View f133051d;

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            return this.f133051d;
        }
    }

    public void K6(int i16) throws Resources.NotFoundException {
        int i17 = i16 % 2;
        this.f133050r = i17;
        if (i17 == 0) {
            this.f133043h.setSelected(true);
            this.f133044i.setSelected(false);
            c cVar = this.f133046n;
            if (cVar != null) {
                cVar.getClass();
                HashMap map = new HashMap();
                map.put("tab", "1");
                map.put("newmsg", String.valueOf(cVar.f133089g));
                com.tencent.mm.game.report.l.c(cVar.getContext(), 13, 1300, 0, 1, cVar.f133086d, com.tencent.mm.game.report.l.b(map));
                cVar.f133089g = 0;
            }
        } else {
            this.f133043h.setSelected(false);
            this.f133044i.setSelected(true);
            r rVar = this.f133047o;
            if (rVar != null) {
                rVar.getClass();
                HashMap map2 = new HashMap();
                map2.put("tab", "2");
                map2.put("newnotice", String.valueOf(rVar.f133175g));
                com.tencent.mm.game.report.l.c(rVar.getContext(), 13, 1300, 0, 1, rVar.f133172d, com.tencent.mm.game.report.l.b(map2));
                rVar.f133175g = 0;
            }
        }
        this.f133045m.setCurrentItem(this.f133050r);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.jia;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bh7;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        getSupportActionBar().o();
        s35.a.a(getContentView(), getResources().getColor(R.color.aaw), !gk.g(getResources().getColor(R.color.aaw)));
        this.f133040e = getIntent().getIntExtra("game_report_from_scene", 0);
        String stringExtra = getIntent().getStringExtra("game_msg_ui_from_msgid");
        int intExtra = getIntent().getIntExtra("game_msg_center_tab_type", 0);
        if (intExtra == 1) {
            this.f133041f = 1;
        } else if (intExtra == 2) {
            this.f133041f = 2;
        } else {
            com.tencent.mm.plugin.game.model.e1 e1VarG1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().g1(stringExtra);
            if (e1VarG1 != null) {
                this.f133041f = e1VarG1.field_showType;
            }
        }
        if (this.f133041f == 0) {
            this.f133048p = ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(1);
            int iX1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(2);
            this.f133049q = iX1;
            if (this.f133048p <= 0 && iX1 > 0) {
                this.f133041f = 2;
            } else {
                this.f133041f = 1;
            }
        }
        findViewById(R.id.gi).setOnClickListener(new d(this));
        findViewById(R.id.h3).setOnClickListener(new l(this));
        TextView textView = (TextView) findViewById(R.id.h9);
        this.f133042g = textView;
        com.tencent.mm.ui.f.b(textView, R.dimen.r);
        View viewFindViewById = findViewById(R.id.h8);
        this.f133042g.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f133041f == 2) {
            this.f133042g.setText(R.string.fny);
            ((p1) ((s1) bv4.n0.c(s1.class))).ga().J2(2);
        } else {
            this.f133042g.setText(R.string.fnx);
        }
        TabItemView tabItemView = (TabItemView) findViewById(R.id.nvr);
        this.f133043h = tabItemView;
        tabItemView.setShowType(1);
        TabItemView tabItemView2 = (TabItemView) findViewById(R.id.nvs);
        this.f133044i = tabItemView2;
        tabItemView2.setShowType(2);
        this.f133045m = (CustomViewPager) findViewById(R.id.jia);
        p pVar = new p(getSupportFragmentManager());
        GameMsgCenterFragment gameMsgCenterFragment = new GameMsgCenterFragment();
        c cVar = new c(this, this.f133040e, this.f133041f == 1);
        this.f133046n = cVar;
        cVar.setNewMessageCount(this.f133048p);
        gameMsgCenterFragment.f133051d = this.f133046n;
        List list = pVar.f133167i;
        ((ArrayList) list).add(gameMsgCenterFragment);
        GameMsgCenterFragment gameMsgCenterFragment2 = new GameMsgCenterFragment();
        r rVar = new r(this, this.f133040e, this.f133041f == 2);
        this.f133047o = rVar;
        rVar.setNewMessageCount(this.f133049q);
        gameMsgCenterFragment2.f133051d = this.f133047o;
        ((ArrayList) list).add(gameMsgCenterFragment2);
        this.f133045m.setCanSlide(false);
        this.f133045m.setAdapter(pVar);
        this.f133043h.setOnClickListener(new m(this));
        this.f133044i.setOnClickListener(new n(this));
        this.f133045m.setOnPageChangeListener(new o(this));
        if (this.f133041f == 2) {
            this.f133043h.setUnreadCount(((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(1));
            K6(1);
        } else {
            this.f133044i.setUnreadCount(((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(2));
            K6(0);
        }
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        c1 c1Var;
        Cursor cursor;
        t0 t0Var;
        Cursor cursor2;
        super.onDestroy();
        c cVar = this.f133046n;
        if (cVar != null && (t0Var = cVar.f133087e) != null && (cursor2 = t0Var.W1.f133140e) != null) {
            cursor2.close();
        }
        r rVar = this.f133047o;
        if (rVar != null && (c1Var = rVar.f133173e) != null && (cursor = c1Var.W1.f133140e) != null) {
            cursor.close();
        }
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        m2.j("MicroMsg.GameMessageStorage", "clearMessageStorage: [%b], [%s]", Boolean.valueOf(((p1) ((s1) bv4.n0.c(s1.class))).ga().execSQL("GameRawMessage", "delete from GameRawMessage where createTime < (select createTime from GameRawMessage order by createTime desc limit 100000,1)")), "delete from GameRawMessage where createTime < (select createTime from GameRawMessage order by createTime desc limit 100000,1)");
    }
}
