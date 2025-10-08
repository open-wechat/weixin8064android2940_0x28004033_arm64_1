package com.tencent.mm.repairer.config.flutter;

import com.tencent.mm.repairer.group.RepairerGroupFlutter;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/flutter/RepairerConfigFlutterSurfaceControlMaxBufferNum;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigFlutterSurfaceControlMaxBufferNum extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Flutter_SurfaceControlMaxNum_Int";
    }

    @Override // ur4.g
    public String c() {
        return "SurfaceControl\u6700\u5927\u7f13\u51b2\u533a\u6570\u91cf(\u91cd\u542f\u751f\u6548)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupFlutter.class;
    }

    @Override // ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return 6;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_flutter_surface_control_buffer_num";
    }

    @Override // ur4.c
    public List n() {
        return c0.i("1", "2", "3", "4", "5", "6");
    }
}
