package com.tencent.mm.repairer.config.ting.player;

import com.tencent.mm.repairer.config.ting.RepairerGroupTingPlayKernel;
import com.tencent.mm.sdk.platformtools.z;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/player/RepairerConfigTingRecLocalFile;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingRecLocalFile extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Ting_Rec_Local_File";
    }

    @Override // ur4.g
    public String c() {
        return "\u672c\u5730\u97f3\u4e50\u8bc6\u522b";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTingPlayKernel.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return (i16 == 788529167 || i16 == 788529166) || vs4.c.a() ? 1 : 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_rec_local_file";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u4e0d\u5f00\u542f\u8bc6\u522b", "\u5f00\u542f\u8bc6\u522b", "\u5f00\u542f\u8bc6\u522b\u4e0d\u7f13\u5b58\u8bc6\u522b\u7ed3\u679c");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "2");
    }
}
