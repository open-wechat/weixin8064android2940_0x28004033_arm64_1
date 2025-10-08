package com.tencent.mm.repairer.config.mjtemplate;

import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zr4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjtemplate/RepairerConfigSnsAlbumActivityTemplateTipForStartTime;", "Lzr4/a;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RepairerConfigSnsAlbumActivityTemplateTipForStartTime extends a {
    @Override // ur4.g
    public String c() {
        return "\u8d77\u59cb\u65f6\u95f4(\u79d2\uff0c\u9ed8\u8ba4\u4e3a\u4eca\u59290\u70b9)";
    }

    @Override // ur4.d
    public Object h() {
        Calendar calendar = Calendar.getInstance();
        o.f(calendar, "getInstance(...)");
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return String.valueOf(calendar.getTimeInMillis() / 1000);
    }
}
