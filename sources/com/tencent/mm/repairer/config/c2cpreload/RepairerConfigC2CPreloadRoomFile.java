package com.tencent.mm.repairer.config.c2cpreload;

import com.tencent.mm.repairer.group.RepairerGroupC2CPreload;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/c2cpreload/RepairerConfigC2CPreloadRoomFile;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigC2CPreloadRoomFile extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Global_C2CPreload_RoomFile";
    }

    @Override // ur4.g
    public String c() {
        return "\u7fa4\u804a\u6587\u4ef6\u9884\u52a0\u8f7d\u7b56\u7565";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupC2CPreload.class;
    }

    @Override // ur4.d
    public Object h() {
        return super.h();
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_predownload_c2c_strategy_room_file_andr";
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u8001\u7b56\u7565", "\u540e\u53f0\u4f18\u5148\u7ea7", "\u5ba2\u6237\u7aef\u4f18\u5148\u7ea7", "\u8986\u5199\u4f18\u5148\u7ea7");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2", "3");
    }
}
