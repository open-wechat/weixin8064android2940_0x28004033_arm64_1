package com.tencent.mm.plugin.finder.edit;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout;
import f42.a;
import f42.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ui3.y;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/edit/FinderFixPhotoEditPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditPhotoPluginLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderFixPhotoEditPluginLayout extends EditPhotoPluginLayout {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f99535w = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFixPhotoEditPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        ArtistCacheManager.a().b();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, ui3.z
    public void l(y status, Bundle bundle) {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 32) {
            onBackPress();
            return;
        }
        if (iOrdinal == 65) {
            postDelayed(new c(this), 300L);
        } else if (iOrdinal != 72) {
            super.l(status, bundle);
        } else {
            super.l(status, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        postDelayed(new a(this), 300L);
        return true;
    }
}
