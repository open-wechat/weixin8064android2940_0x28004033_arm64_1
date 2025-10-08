package com.tencent.mm.ui.chatting;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class n8 extends HashMap {
    public n8(ChattingUIFragment chattingUIFragment, long j16, int i16, com.tencent.mm.storage.d3 d3Var) {
        put("conversation_session_id", String.valueOf(j16));
        put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(i16));
        put(gl.d4.COL_USERNAME, d3Var.h1());
    }
}
