package com.tencent.mm.repairer.config.albumpicker;

import com.tencent.mm.repairer.group.RepairerGroupAlbumPicker;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/albumpicker/RepairerConfigAlbumThumbnailResolver;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigAlbumThumbnailResolver extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_AlbumThumbnailResolver";
    }

    @Override // ur4.g
    public String c() {
        return "\u83b7\u53d6\u7f29\u7565\u56fe\u65b9\u5f0f";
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
        return "clicfg_album_thumbnail_resolver";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("Custom\uff08\u538b\u7f29\u5927\u56fe\u6587\u4ef6\uff09", "getContentResolver().loadThumbnail", "\u56fe\u7247loadThumbnail, \u89c6\u9891\u4f7f\u7528getThumbnail");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "2");
    }
}
