package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigMediaGalleryUIRecord;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigMediaGalleryUIRecord extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MediaGalleryUI_Record";
    }

    @Override // ur4.g
    public String c() {
        return "\u804a\u5929\u6765\u6e90\u56fe\u7247\u89c6\u9891\u5bf9\u9f50\u804a\u5929-\u804a\u5929\u8bb0\u5f55 (by realhe)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        int i17 = 1;
        if (!((i16 == 788529167 || i16 == 788529166) || c.a()) && !y8.a(z.f182623h)) {
            i17 = 0;
        }
        return Integer.valueOf(i17);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_media_gallery_ui_record";
    }
}
