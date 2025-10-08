package com.tencent.mm.repairer.config.mjpublisher;

import com.tencent.mm.repairer.group.RepairerGroupMJPublisher;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/RepairerConfigFinderExportHdr2Sdr;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigFinderExportHdr2Sdr extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FinderExportHdr2Sdr";
    }

    @Override // ur4.g
    public String c() {
        return "\u89c6\u9891\u53f7\u5355\u6bb5 HDR \u89c6\u9891\u5bfc\u51fa\u65f6\u8f6c\u6210 SDR";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisher.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_finder_export_hdr_to_sdr";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u5173\u95ed", "\u6253\u5f00");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1");
    }
}
