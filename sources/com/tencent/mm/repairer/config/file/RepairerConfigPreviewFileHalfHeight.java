package com.tencent.mm.repairer.config.file;

import com.tencent.mm.repairer.group.RepairerGroupFile;
import com.tencent.mm.sdk.platformtools.z;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/file/RepairerConfigPreviewFileHalfHeight;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class RepairerConfigPreviewFileHalfHeight extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_PreviewFileHalfHeight";
    }

    @Override // ur4.g
    public String c() {
        return "\u6587\u4ef6\u9884\u89c8\u534a\u5c4f\u9ad8\u5ea6(0-100)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupFile.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        if (!(i16 == 788529167 || i16 == 788529166)) {
            c.a();
        }
        return 85;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_preview_file_half_height";
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("1", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", "40", "60", "65", "70", "75", "80", "85", "90", "95", "100");
    }
}
