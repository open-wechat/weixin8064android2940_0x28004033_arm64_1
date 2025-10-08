package com.tencent.mm.repairer.config.albumpicker;

import com.tencent.mm.repairer.group.RepairerGroupAlbumPicker;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/albumpicker/RepairerConfigAlbumConfirmButton;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigAlbumConfirmButton extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_AlbumConfirmButton";
    }

    @Override // ur4.g
    public String c() {
        return "\u76f8\u518c\u786e\u8ba4\u6309\u94ae\u79fb\u5230\u53f3\u4e0b(\u5df2\u56fa\u5316)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupAlbumPicker.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_album_confirm_btn_bottom";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u9ed8\u8ba4(\u8d70X\u5b9e\u9a8c)", "\u6253\u5f00", "\u5173\u95ed");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "2");
    }
}
