package com.tencent.mm.repairer.config.msgsend;

import com.tencent.mm.repairer.group.RepairerGroupMsgSend;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsend/RepairerConfigImgThumbCompress;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigImgThumbCompress extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ImgThumbCompress";
    }

    @Override // ur4.g
    public String c() {
        return "\u53d1\u9001\u56fe\u7247\u4f7f\u7528\u65b0\u7f29\u7565\u56fe";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgSend.class;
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
        return "clicfg_img_thumb_compress";
    }
}
