package com.tencent.mm.repairer.config.albumpicker;

import com.tencent.mm.repairer.group.RepairerGroupAlbumPicker;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/albumpicker/RepairerConfigAlbumMediaStoreQuery_IS_FAVORITE;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigAlbumMediaStoreQuery_IS_FAVORITE extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_AlbumMediaStoreQuery_IS_FAVORITE";
    }

    @Override // ur4.g
    public String c() {
        return "\u76f8\u518cMedia\u67e5\u8be2IS_FAVORITE(R\u53ca\u4ee5\u4e0a)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupAlbumPicker.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_album_media_query_is_favorite";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.k("\u9ed8\u8ba4(x\u5b9e\u9a8c)", "\u4f7f\u7528", "\u4e0d\u4f7f\u7528");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.k("1", "2", "3");
    }
}
