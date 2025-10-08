package com.tencent.mm.repairer.config.msgsend;

import com.tencent.mm.repairer.group.RepairerGroupMsgSend;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsend/RepairerConfigImgThumbLongSideLimit;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigImgThumbLongSideLimit extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ImgThumbLongSideLimit";
    }

    @Override // ur4.g
    public String c() {
        return "\u53d1\u9001\u56fe\u7247\u7f29\u7565\u56fe\u8d28\u91cf\u9650\u5236";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgSend.class;
    }

    @Override // ur4.d
    public String g() {
        return "String";
    }

    @Override // ur4.d
    public Object h() {
        return "180:70";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_img_thumb_long_side_limit";
    }

    @Override // ur4.c
    public List n() {
        return c0.i("120:85", "150:80", "180:70", "200:70");
    }
}
