package com.tencent.mm.repairer.config.tools;

import com.tencent.mm.repairer.group.RepairerGroupTools;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/tools/RepairerConfigGlobalUiTool;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigGlobalUiTool extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_GlobalUiTool";
    }

    @Override // ur4.g
    public String c() {
        return "UI\u5de5\u5177";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTools.class;
    }

    @Override // ur4.g
    public int f() {
        return 1;
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "Debug", "\u8d70\u67e5", "\u6fc0\u6d3bCodeLocator");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2", "3");
    }
}
