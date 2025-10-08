package com.tencent.mm.plugin.game.ui.chat_tab;

import android.os.Bundle;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class GameChatTabUI2 extends GameChatRoomBaseUI {

    /* renamed from: h, reason: collision with root package name */
    public long f132683h;

    /* renamed from: i, reason: collision with root package name */
    public long f132684i;

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long K6() {
        return 10L;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long L6() {
        return this.f132684i;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long M6() {
        return this.f132683h;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long N6() {
        return 1099L;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.di9;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.plugin.game.model.e1 e1VarG1;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (!extras.containsKey("game_report_ssid")) {
            getIntent().putExtra("game_report_ssid", getIntent().getIntExtra("game_report_from_scene", 0));
        }
        if (!extras.containsKey("game_report_sourceid")) {
            getIntent().putExtra("game_report_sourceid", 0L);
        }
        this.f132683h = getIntent().getLongExtra("game_report_ssid", 0L);
        this.f132684i = getIntent().getLongExtra("game_report_sourceid", 0L);
        String str = "";
        com.tencent.mm.game.report.g.f64200d = "";
        String stringExtra = getIntent().getStringExtra("game_msg_ui_from_msgid");
        if (!x8.K0(stringExtra) && (e1VarG1 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().g1(stringExtra)) != null) {
            e1VarG1.y0();
            str = e1VarG1.E2.f131939b.f131881a;
            com.tencent.mm.game.report.g.f64200d = e1VarG1.M2;
        }
        i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.gd9, new GameRoomListFragment(str, true), null, 1);
        i2VarBeginTransaction.d();
        setMMTitle("\u804a\u5929");
        hideActionBarOperationArea();
        setBackBtn(new t(this));
    }
}
