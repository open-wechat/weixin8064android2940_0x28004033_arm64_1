package com.tencent.mm.pluginsdk.ui;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;

/* loaded from: classes10.dex */
public final class v0 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.tools.c2 f181565d;

    /* renamed from: e, reason: collision with root package name */
    public final GalleryItem$MediaItem f181566e;

    public v0(com.tencent.mm.pluginsdk.ui.tools.c2 c2Var, GalleryItem$MediaItem galleryItem$MediaItem, com.tencent.mm.pluginsdk.ui.tools.b2 b2Var, int i16, kotlin.jvm.internal.i iVar) {
        c2Var = (i16 & 1) != 0 ? null : c2Var;
        galleryItem$MediaItem = (i16 & 2) != 0 ? null : galleryItem$MediaItem;
        this.f181565d = c2Var;
        this.f181566e = galleryItem$MediaItem;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && getItemId() == ((v0) obj).getItemId();
    }

    @Override // c75.c
    public long getItemId() {
        if (h() == 1) {
            return this.f181565d != null ? r0.hashCode() : hashCode();
        }
        if (h() != 2) {
            return hashCode();
        }
        return this.f181566e != null ? r0.hashCode() : hashCode();
    }

    @Override // c75.c
    public int h() {
        if (this.f181565d != null) {
            return 1;
        }
        return this.f181566e != null ? 2 : 0;
    }
}
