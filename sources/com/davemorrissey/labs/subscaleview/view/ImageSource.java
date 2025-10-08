package com.davemorrissey.labs.subscaleview.view;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes13.dex */
public final class ImageSource {
    static final String ASSET_SCHEME = "assets:///";
    static final String FILE_SCHEME = "file:///";
    private final Bitmap bitmap;
    private boolean cached;
    private final r6 file;
    private final Integer resource;
    private int sHeight;
    private Rect sRegion;
    private int sWidth;
    private boolean tile;

    private ImageSource(Bitmap bitmap, boolean z16) {
        this.bitmap = bitmap;
        this.file = null;
        this.resource = null;
        this.tile = false;
        this.sWidth = bitmap.getWidth();
        this.sHeight = bitmap.getHeight();
        this.cached = z16;
    }

    public static ImageSource asset(String str) {
        if (str != null) {
            return uri(ASSET_SCHEME.concat(str));
        }
        throw new NullPointerException("Asset name must not be null");
    }

    public static ImageSource bitmap(Bitmap bitmap) {
        if (bitmap != null) {
            return new ImageSource(bitmap, false);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    public static ImageSource cachedBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            return new ImageSource(bitmap, true);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    public static ImageSource resource(int i16) {
        return new ImageSource(i16);
    }

    private void setInvariants() {
        Rect rect = this.sRegion;
        if (rect != null) {
            this.tile = true;
            this.sWidth = rect.width();
            this.sHeight = this.sRegion.height();
        }
    }

    public static ImageSource uri(String str) {
        if (str != null) {
            return new ImageSource(new r6(z7.a(str)));
        }
        throw new NullPointerException("Uri must not be null");
    }

    public ImageSource dimensions(int i16, int i17) {
        if (this.bitmap == null) {
            this.sWidth = i16;
            this.sHeight = i17;
        }
        setInvariants();
        return this;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final Integer getResource() {
        return this.resource;
    }

    public final int getSHeight() {
        return this.sHeight;
    }

    public final Rect getSRegion() {
        return this.sRegion;
    }

    public final int getSWidth() {
        return this.sWidth;
    }

    public final boolean getTile() {
        return this.tile;
    }

    public final Uri getUri() {
        r6 r6Var = this.file;
        if (r6Var == null) {
            return null;
        }
        return r6Var.f199852d.h();
    }

    public final boolean isCached() {
        return this.cached;
    }

    public ImageSource region(Rect rect) {
        this.sRegion = rect;
        setInvariants();
        return this;
    }

    public ImageSource tiling(boolean z16) {
        this.tile = z16;
        return this;
    }

    public ImageSource tilingDisabled() {
        return tiling(false);
    }

    public ImageSource tilingEnabled() {
        return tiling(true);
    }

    public static ImageSource uri(Uri uri) {
        if (uri != null) {
            return new ImageSource(new r6(uri));
        }
        throw new NullPointerException("Uri must not be null");
    }

    private ImageSource(r6 r6Var) {
        this.bitmap = null;
        this.file = r6Var;
        this.resource = null;
        this.tile = true;
    }

    private ImageSource(int i16) {
        this.bitmap = null;
        this.file = null;
        this.resource = Integer.valueOf(i16);
        this.tile = true;
    }
}
