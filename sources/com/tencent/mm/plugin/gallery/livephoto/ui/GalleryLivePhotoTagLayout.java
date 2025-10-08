package com.tencent.mm.plugin.gallery.livephoto.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.autogen.events.LivePhotoUseStateEvent;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import ct2.a;
import ct2.b;
import ct2.f;
import ct2.g;
import ct2.h;
import ct2.j;
import dl.aj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/gallery/livephoto/ui/GalleryLivePhotoTagLayout;", "Landroid/widget/LinearLayout;", "Lct2/g;", "callback", "Loh5/f0;", "setLivePhotoTagClickCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GalleryLivePhotoTagLayout extends LinearLayout {

    /* renamed from: n */
    public static final /* synthetic */ int f130019n = 0;

    /* renamed from: d */
    public int f130020d;

    /* renamed from: e */
    public boolean f130021e;

    /* renamed from: f */
    public f f130022f;

    /* renamed from: g */
    public GalleryItem$LivePhotoMediaItem f130023g;

    /* renamed from: h */
    public long f130024h;

    /* renamed from: i */
    public int f130025i;

    /* renamed from: m */
    public g f130026m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryLivePhotoTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f130025i = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, at2.o.f9151a);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f130020d = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(GalleryItem$LivePhotoMediaItem mediaItem) {
        o.g(mediaItem, "mediaItem");
        m2.j("MicroMsg.GalleryLivePhotoTagLayout", "init " + hashCode() + ", mediaId: " + mediaItem.f130047h, null);
        if (!this.f130021e) {
            int i16 = this.f130020d;
            if (i16 == 0) {
                this.f130022f = new a(this);
            } else if (i16 == 1) {
                j jVar = new j(this);
                this.f130022f = jVar;
                jVar.b(new b(this));
            } else if (i16 == 2) {
                this.f130022f = new h(this);
            }
            this.f130021e = true;
        }
        this.f130023g = mediaItem;
        this.f130024h = mediaItem.f130047h;
    }

    public final void b(int i16) {
        String str;
        if (this.f130024h == 0) {
            return;
        }
        m2.j("MicroMsg.GalleryLivePhotoTagLayout", "showLayoutInState >> " + hashCode() + " mediaId: " + this.f130024h + ", state: " + i16 + " showCurrentState: " + this.f130025i, null);
        if (this.f130025i == i16) {
            return;
        }
        if (i16 == 0) {
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = this.f130023g;
            int i17 = galleryItem$LivePhotoMediaItem != null ? galleryItem$LivePhotoMediaItem.E : 1;
            LivePhotoUseStateEvent livePhotoUseStateEvent = new LivePhotoUseStateEvent();
            aj ajVar = livePhotoUseStateEvent.f51823g;
            ajVar.f212321b = true;
            if (i17 != 1) {
                ajVar.f212321b = false;
                i16 = 2;
            } else {
                i16 = 1;
            }
            ajVar.f212320a = this.f130024h;
            ajVar.f212322c = this.f130020d;
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem2 = this.f130023g;
            if (galleryItem$LivePhotoMediaItem2 == null || (str = galleryItem$LivePhotoMediaItem2.f130043d) == null) {
                str = "";
            }
            ajVar.f212323d = str;
            m2.j("MicroMsg.GalleryLivePhotoTagLayout", "pickDefaultState >> " + hashCode() + " mediaId: " + this.f130024h + ", isUseLivePhoto: " + ajVar.f212321b + " showCurrentState: " + this.f130025i, null);
            livePhotoUseStateEvent.e();
            m2.j("MicroMsg.GalleryLivePhotoTagLayout", "pickDefaultState >> " + hashCode() + " mediaId: " + this.f130024h + ", state: " + i16 + " showCurrentState: " + this.f130025i, null);
        }
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem3 = this.f130023g;
        o.d(galleryItem$LivePhotoMediaItem3);
        galleryItem$LivePhotoMediaItem3.f130039w = i16;
        this.f130025i = i16;
        setVisibility(0);
        f fVar = this.f130022f;
        if (fVar != null) {
            fVar.a(i16);
        }
    }

    public final void c(boolean z16) {
        if (this.f130024h == 0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("showLayoutSelectState >> ");
        sb6.append(hashCode());
        sb6.append(" mediaId: ");
        sb6.append(this.f130024h);
        sb6.append(", isSelect: ");
        sb6.append(z16);
        sb6.append(" currentLivePhotoState: ");
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = this.f130023g;
        o.d(galleryItem$LivePhotoMediaItem);
        sb6.append(galleryItem$LivePhotoMediaItem.f130039w);
        m2.j("MicroMsg.GalleryLivePhotoTagLayout", sb6.toString(), null);
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem2 = this.f130023g;
        o.d(galleryItem$LivePhotoMediaItem2);
        if (galleryItem$LivePhotoMediaItem2.D != 1) {
            b(3);
        }
    }

    public final void setLivePhotoTagClickCallback(g callback) {
        o.g(callback, "callback");
        this.f130026m = callback;
    }
}
