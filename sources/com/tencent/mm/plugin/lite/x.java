package com.tencent.mm.plugin.lite;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f135908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135909e;

    public x(GalleryItem$MediaItem galleryItem$MediaItem, String str) {
        this.f135908d = galleryItem$MediaItem;
        this.f135909e = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        w.m(this.f135908d, this.f135909e);
    }
}
