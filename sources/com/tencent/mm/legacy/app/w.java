package com.tencent.mm.legacy.app;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.HashSet;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final com.tencent.mm.splash.c f64526a = new v();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f64527b;

    static {
        HashSet hashSet = new HashSet();
        f64527b = hashSet;
        hashSet.addAll(Arrays.asList("com.tencent.mm.plugin.card.ui.CardHomePageUI", "com.tencent.mm.plugin.card.ui.CardHomePageNewUI", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI", "com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2UI", "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI", "com.tencent.mm.ui.chatting.ChattingUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsUI", "com.tencent.mm.plugin.scanner.ui.BaseScanUI", "com.tencent.mm.plugin.readerapp.ui.ReaderAppUI", "com.tencent.mm.ui.SingleChatInfoUI", "com.tencent.mm.plugin.sns.ui.SnsUploadUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalInfoUI", "com.tencent.mm.plugin.exdevice.ui.ExdeviceRankInfoUI", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI", "com.tencent.mm.chatroom.ui.ChatroomInfoUI"));
    }

    public static boolean a(boolean z16) {
        if (!((vg0.c) j1.p().a()).a()) {
            if (z16) {
                m2.j("MicroMsg.PreventAccountNotReady", "not main process", null);
            }
            return true;
        }
        if (!j1.i().f345523k || !j1.b().m()) {
            return false;
        }
        if (z16) {
            m2.j("MicroMsg.PreventAccountNotReady", "account hasInitialized", null);
        }
        return true;
    }
}
