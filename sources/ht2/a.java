package ht2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f264802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f264802d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f264802d;
        return Long.valueOf(bVar.f264804b.isEmpty() ? 0L : ((GalleryItem$MediaItem) bVar.f264804b.get(0)).f130048i);
    }
}
