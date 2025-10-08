package com.tencent.mm.repairer.config.mjpublisher;

import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/RepairerConfigShowAlbumQuickCreationButton;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigShowAlbumQuickCreationButton extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ShowAlbumQuickCreationButton";
    }

    @Override // ur4.g
    public String c() {
        return "\u89c6\u9891\u53f7\u76f8\u518c\u9875\u663e\u793a\u4e00\u952e\u6210\u7247\u6309\u94ae";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisherAlbum.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_maas_show_quick_creation_button";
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
