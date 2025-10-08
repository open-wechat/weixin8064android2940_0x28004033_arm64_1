package com.tencent.mm.repairer.config.albumpicker;

import com.tencent.mm.repairer.group.RepairerGroupAlbumPicker;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/albumpicker/RepairerConfigAlbumDiskCache;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigAlbumDiskCache extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_AlbumDiskCache";
    }

    @Override // ur4.g
    public String c() {
        return "\u76f8\u518c\u662f\u5426\u4f7f\u7528Disk\u7f13\u5b58";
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
        return "clicfg_album_disk_cache";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u4f7f\u7528", "\u4e0d\u4f7f\u7528");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1");
    }
}
