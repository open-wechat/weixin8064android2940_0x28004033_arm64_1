package com.tencent.mm.emoji.sync;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bq.t;
import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.sdk.platformtools.m2;
import jq.b1;
import jq.k0;
import jq.q0;
import jq.z;

/* loaded from: classes10.dex */
public class EmojiUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final /* synthetic */ int f61825a = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        q0 q0Var;
        String action = intent.getAction();
        if ("com.tencent.mm.Emoji_Update".equals(action)) {
            String stringExtra = intent.getStringExtra("type");
            m2.j("MicroMsg.EmojiUpdateReceiver", "receive %s, %s", action, stringExtra);
            if ("update_all_custom_emoji".equals(stringExtra)) {
                t.g().l(false);
                new RefreshSmileyPanelEvent().e();
                return;
            }
            if ("update_download_custom_emoji".equals(stringExtra)) {
                t.g().n(false);
                new RefreshSmileyPanelEvent().e();
                return;
            }
            if ("update_store_emoji".equals(stringExtra)) {
                t.g().f17340c = true;
                new RefreshSmileyPanelEvent().e();
                return;
            }
            if ("update_group_info".equals(stringExtra)) {
                t.g().o(false);
                new RefreshSmileyPanelEvent().e();
                return;
            }
            if ("update_capture_emoji".equals(stringExtra)) {
                t.g().m(false);
                new RefreshSmileyPanelEvent().e();
                return;
            }
            if ("TYPE_UPDATE_EMOJI_SYNC".equals(stringExtra)) {
                EmojiSyncLoaderIPC$EmojiSyncData emojiSyncLoaderIPC$EmojiSyncData = (EmojiSyncLoaderIPC$EmojiSyncData) intent.getParcelableExtra("data");
                z zVar = k0.f281943q;
                if (emojiSyncLoaderIPC$EmojiSyncData == null) {
                    return;
                }
                if (emojiSyncLoaderIPC$EmojiSyncData.f61820d == 1) {
                    b1 b1VarA = zVar.a(false);
                    q0Var = b1VarA instanceof q0 ? (q0) b1VarA : null;
                    if (q0Var != null) {
                        q0Var.h(emojiSyncLoaderIPC$EmojiSyncData);
                        return;
                    }
                    return;
                }
                b1 b1VarB = zVar.b(false);
                q0Var = b1VarB instanceof q0 ? (q0) b1VarB : null;
                if (q0Var != null) {
                    q0Var.h(emojiSyncLoaderIPC$EmojiSyncData);
                }
            }
        }
    }
}
