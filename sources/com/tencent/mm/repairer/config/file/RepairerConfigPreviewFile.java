package com.tencent.mm.repairer.config.file;

import com.tencent.mm.repairer.group.RepairerGroupFile;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.e;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/file/RepairerConfigPreviewFile;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RepairerConfigPreviewFile extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_PreviewFile";
    }

    @Override // ur4.g
    public String c() {
        return "\u6587\u4ef6\u9884\u89c8";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupFile.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return (i16 == 788529167 || i16 == 788529166) || c.a() ? "pdf/ppt/pptx/doc/docx/xls/xlsx/rar/zip/7z/jpg/jpeg" : "";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_enable_file_preview_support_extensions";
    }
}
