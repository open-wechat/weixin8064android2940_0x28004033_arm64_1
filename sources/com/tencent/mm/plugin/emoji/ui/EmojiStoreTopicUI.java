package com.tencent.mm.plugin.emoji.ui;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public class EmojiStoreTopicUI extends BaseEmojiStoreUI {

    /* renamed from: J, reason: collision with root package name */
    public int f92444J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String P;

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity
    public void L6(Message message) {
        super.L6(message);
        if (message.what == 1009) {
            k7(this.N);
        }
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void O6(boolean z16, com.tencent.mm.plugin.emoji.model.v vVar, boolean z17, boolean z18) {
        com.tencent.mm.plugin.emoji.model.v vVar2 = this.f92290z;
        super.O6(z16, vVar, z17, z18);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int P6() {
        return 11;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int T6() {
        return 7;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int U6() {
        return 14;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int V6() {
        return this.f92444J;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void X6() {
        super.X6();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void Y6(com.tencent.mm.plugin.emoji.model.v vVar, boolean z16, boolean z17) {
        super.Y6(vVar, z16, z17);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public boolean a7() {
        return false;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public boolean b7() {
        return !x8.K0(this.N);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public pt1.b c7() {
        return new ot1.m(getContext());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f92444J = getIntent().getIntExtra("topic_id", -1);
        this.K = getIntent().getStringExtra("topic_name");
        this.N = getIntent().getStringExtra("topic_ad_url");
        this.L = getIntent().getStringExtra("topic_icon_url");
        this.M = getIntent().getStringExtra("topic_desc");
        this.P = getIntent().getStringExtra("sns_object_data");
        getIntent().getIntExtra("extra_scence", 0);
        if (!x8.K0(this.P)) {
            this.f92444J = EmojiLogic.i(this.P);
            this.K = EmojiLogic.j(this.P);
            this.L = EmojiLogic.g(this.P);
            this.M = EmojiLogic.f(this.P);
            this.N = EmojiLogic.h(this.P);
        }
        setMMTitle(this.K);
        super.initView();
        addIconOptionMenu(0, R.raw.icons_outlined_share, new b3(this));
        showOptionMenu(0, false);
        k7(this.N);
    }

    public void k7(String str) {
        if (this.f92275h == null || this.f92276i == null || x8.K0(str)) {
            return;
        }
        EmojiInfo emojiInfoE = EmojiLogic.e("Toptic", 8, str, is4.a.g(this), true);
        if (emojiInfoE == null) {
            vu0.a.b().j(str, null, cu1.f.c("Toptic", str, false, "Toptic", "BANNER"), new c3(this));
        } else {
            this.f92276i.setImageFilePath(emojiInfoE.X0());
        }
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (EmojiLogic.t().booleanValue()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12740, 3, "", "", Integer.valueOf(this.f92444J), 11, 11);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStoreTopicUI", "exit in teen mode", null);
        ((l44.a0) bv4.n0.c(l44.a0.class)).b8(this);
        finish();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (this.f92282r) {
            showOptionMenu(0, false);
        } else {
            showOptionMenu(0, true);
        }
    }
}
