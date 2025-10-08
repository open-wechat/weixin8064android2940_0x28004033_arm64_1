package com.tencent.mm.plugin.game.chatroom.ui;

import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.GameChatRoomReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public abstract class GameChatRoomBaseUI extends MMActivity {

    /* renamed from: e */
    public long f130343e = 0;

    /* renamed from: f */
    public long f130344f = 0;

    /* renamed from: g */
    public long f130345g = 0;

    public abstract long K6();

    public abstract long L6();

    public abstract long M6();

    public abstract long N6();

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f130344f != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f130344f;
            com.tencent.mm.plugin.game.commlib.util.i.f(this);
            m2.j("MicroMsg.GameChatRoomBaseUI", "visit page(%s), stayTime:%sms, foregroundTime:%sms", getClass().getSimpleName(), Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.f130343e));
            if (K6() != -1) {
                long jK6 = K6();
                long jN6 = N6();
                long jM6 = M6();
                long jL6 = L6();
                long j16 = this.f130343e / 1000;
                GameChatRoomReportStruct gameChatRoomReportStruct = new GameChatRoomReportStruct();
                gameChatRoomReportStruct.f55485d = jK6;
                gameChatRoomReportStruct.f55486e = jN6;
                gameChatRoomReportStruct.f55487f = 0L;
                gameChatRoomReportStruct.f55488g = 29L;
                gameChatRoomReportStruct.f55489h = 0L;
                gameChatRoomReportStruct.f55490i = jM6;
                gameChatRoomReportStruct.f55491j = jL6;
                gameChatRoomReportStruct.f55500s = x8.U(com.tencent.mm.game.report.g.f64200d, 0L);
                gameChatRoomReportStruct.f55502u = gameChatRoomReportStruct.b("session_id", com.tencent.mm.plugin.game.commlib.util.i.b().getString("session_id"), true);
                gameChatRoomReportStruct.f55503v = System.currentTimeMillis();
                gameChatRoomReportStruct.p(com.tencent.mm.game.report.g.f64198b);
                gameChatRoomReportStruct.f55498q = j16;
                gameChatRoomReportStruct.k();
            }
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f130343e += System.currentTimeMillis() - this.f130345g;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f130344f == 0) {
            this.f130344f = System.currentTimeMillis();
        }
        this.f130345g = System.currentTimeMillis();
        super.onResume();
    }
}
