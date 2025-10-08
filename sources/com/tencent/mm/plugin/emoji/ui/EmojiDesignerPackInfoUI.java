package com.tencent.mm.plugin.emoji.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.v3.model.EmojiDesignerPackForFinderPageSource;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/EmojiDesignerPackInfoUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes9.dex */
public final class EmojiDesignerPackInfoUI extends VASActivity {

    /* renamed from: g, reason: collision with root package name */
    public mu1.b0 f92365g;

    /* renamed from: i, reason: collision with root package name */
    public int f92367i;

    /* renamed from: n, reason: collision with root package name */
    public boolean f92369n;

    /* renamed from: p, reason: collision with root package name */
    public int f92371p;

    /* renamed from: r, reason: collision with root package name */
    public ot1.e f92373r;

    /* renamed from: s, reason: collision with root package name */
    public Map f92374s;

    /* renamed from: e, reason: collision with root package name */
    public final String f92363e = "MicroMsg.EmojiDesignerPackInfoUI";

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f92364f = oh5.h.a(new w0(this));

    /* renamed from: h, reason: collision with root package name */
    public final int f92366h = 69;

    /* renamed from: m, reason: collision with root package name */
    public String f92368m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f92370o = "";

    /* renamed from: q, reason: collision with root package name */
    public final com.tencent.wechat.aff.emoticon.i f92372q = new com.tencent.wechat.aff.emoticon.i();

    public final Map L6() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        qq1.c cVar = qq1.c.MainUI;
        map2.put("page_id", 50103);
        map2.put("page_name", "FinderProfileEmoticonTabAll");
        map.put("cur_page", map2);
        map.put("designer_uin", Integer.valueOf(this.f92367i));
        map.put("emoticon_sessionid", this.f92370o);
        map.put("emoticon_enter_scene", Integer.valueOf(this.f92371p));
        return map;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bvl;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        mu1.b0 b0Var = this.f92365g;
        if (b0Var != null) {
            b0Var.a(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Map linkedHashMap;
        String stringExtra;
        Intent intent;
        super.onCreate(bundle);
        setMMTitle(getContext().getString(R.string.f47065c05));
        setActionbarColor(getColor(R.color.aaw));
        this.f92367i = getIntent().getIntExtra("uin", 0);
        String stringExtra2 = getIntent().getStringExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        if (stringExtra2 == null) {
            stringExtra2 = this.f92368m;
        }
        this.f92368m = stringExtra2;
        this.f92369n = getIntent().getBooleanExtra("needStaticsInfo", false);
        try {
            AppCompatActivity context = getContext();
            if (!(context instanceof Activity)) {
                context = null;
            }
            if (context == null || (intent = context.getIntent()) == null || (stringExtra = intent.getStringExtra("key_biz_passthrough_info")) == null) {
                stringExtra = "{}";
            }
            linkedHashMap = zs4.b.e(new JSONObject(stringExtra), q0.f92679d);
        } catch (Exception unused) {
            linkedHashMap = new LinkedHashMap();
        }
        this.f92374s = linkedHashMap;
        Object obj = linkedHashMap.get("sdkRequestID");
        String strValueOf = obj instanceof String ? (String) obj : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        this.f92370o = strValueOf;
        Map map = this.f92374s;
        if (map == null) {
            kotlin.jvm.internal.o.o("passthroughInfo");
            throw null;
        }
        Object obj2 = map.get("emoticonEnterScene");
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        this.f92371p = iIntValue;
        ot1.e eVar = new ot1.e(this.f92368m, this.f92370o, iIntValue, this.f92369n);
        this.f92373r = eVar;
        eVar.f322267h = new v0(this);
        mu1.b0 b0Var = new mu1.b0();
        this.f92365g = b0Var;
        b0Var.f306980c = getContext();
        mu1.b0 b0Var2 = this.f92365g;
        if (b0Var2 != null) {
            b0Var2.f306983f = this.f92366h;
        }
        oh5.g gVar = this.f92364f;
        ((RecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) gVar).getValue();
        ot1.e eVar2 = this.f92373r;
        if (eVar2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        recyclerView.setAdapter(eVar2);
        u0 u0Var = new u0(this);
        int i16 = this.f92367i;
        com.tencent.wechat.aff.emoticon.i iVar = this.f92372q;
        iVar.d(i16);
        iVar.f202711b = this.f92369n;
        EmojiDesignerPackForFinderPageSource emojiDesignerPackForFinderPageSource = new EmojiDesignerPackForFinderPageSource(iVar, u0Var);
        emojiDesignerPackForFinderPageSource.a();
        ot1.e eVar3 = this.f92373r;
        if (eVar3 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        eVar3.f322268i = new r0(emojiDesignerPackForFinderPageSource);
        com.tencent.mm.plugin.emoji.model.q.f92199c.c();
        setBackBtn(new s0(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f92372q.c();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("page_out", this, L6(), 10, false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("page_in", this, L6(), 10, false);
    }
}
