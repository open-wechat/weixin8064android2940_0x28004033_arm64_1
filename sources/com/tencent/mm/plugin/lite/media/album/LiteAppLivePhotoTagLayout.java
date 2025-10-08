package com.tencent.mm.plugin.lite.media.album;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import is4.a;
import j03.c0;
import j03.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/lite/media/album/LiteAppLivePhotoTagLayout;", "Landroid/widget/LinearLayout;", "Lj03/d0;", "callback", "Loh5/f0;", "setLivePhotoTagClickCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LiteAppLivePhotoTagLayout extends LinearLayout {

    /* renamed from: d */
    public boolean f135508d;

    /* renamed from: e */
    public ViewGroup f135509e;

    /* renamed from: f */
    public ViewGroup f135510f;

    /* renamed from: g */
    public WeImageView f135511g;

    /* renamed from: h */
    public TextView f135512h;

    /* renamed from: i */
    public GalleryItem$LivePhotoMediaItem f135513i;

    /* renamed from: m */
    public long f135514m;

    /* renamed from: n */
    public int f135515n;

    /* renamed from: o */
    public d0 f135516o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiteAppLivePhotoTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f135515n = -1;
    }

    public final void a(int i16) {
        TextView textView;
        if (this.f135514m == 0) {
            return;
        }
        m2.j("MicroMsg.LiteAppLivePhotoTagLayout", "showLayoutInState >> " + hashCode() + " mediaId: " + this.f135514m + ", state: " + i16 + " showCurrentState: " + this.f135515n, null);
        if (this.f135515n == i16) {
            return;
        }
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = this.f135513i;
        o.d(galleryItem$LivePhotoMediaItem);
        galleryItem$LivePhotoMediaItem.f130039w = i16;
        this.f135515n = i16;
        setVisibility(0);
        this.f135509e = (ViewGroup) findViewById(R.id.sc5);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.sc3);
        this.f135510f = viewGroup;
        ExpandTouchDelegate.Companion companion = ExpandTouchDelegate.INSTANCE;
        o.e(viewGroup, "null cannot be cast to non-null type android.view.View");
        ExpandTouchDelegate.Companion.expand$default(companion, viewGroup, a.b(getContext(), 6), a.b(getContext(), 8), a.b(getContext(), 8), a.b(getContext(), 4), false, 32, null);
        this.f135511g = (WeImageView) findViewById(R.id.sc0);
        this.f135512h = (TextView) findViewById(R.id.sc1);
        WeImageView weImageView = this.f135511g;
        o.d(weImageView);
        if (i16 == 2) {
            weImageView.s(R.raw.livephoto_off_filled, R.color.an);
        } else {
            if (i16 == 0 || i16 == 1) {
                weImageView.s(R.raw.icons_filled_live_photo, R.color.t);
            } else if (i16 == 3) {
                weImageView.s(R.raw.icons_filled_live_photo, R.color.UN_BW_0_Alpha_0_3);
            }
        }
        if (i16 == 0) {
            ViewGroup viewGroup2 = this.f135509e;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            ViewGroup viewGroup3 = this.f135510f;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = this.f135510f;
            if (viewGroup4 != null) {
                viewGroup4.setOnClickListener(null);
            }
            ViewGroup viewGroup5 = this.f135510f;
            if (viewGroup5 != null) {
                viewGroup5.setEnabled(false);
            }
        } else if (i16 == 1) {
            ViewGroup viewGroup6 = this.f135509e;
            if (viewGroup6 != null) {
                viewGroup6.setVisibility(8);
            }
            ViewGroup viewGroup7 = this.f135510f;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(0);
            }
            ViewGroup viewGroup8 = this.f135510f;
            if (viewGroup8 != null) {
                viewGroup8.setBackground(a.i(getContext(), R.drawable.d26));
            }
            ViewGroup viewGroup9 = this.f135510f;
            if (viewGroup9 != null) {
                viewGroup9.setEnabled(true);
            }
            ViewGroup viewGroup10 = this.f135510f;
            if (viewGroup10 != null) {
                viewGroup10.setOnClickListener(new c0(this));
            }
        } else if (i16 == 2) {
            ViewGroup viewGroup11 = this.f135509e;
            if (viewGroup11 != null) {
                viewGroup11.setVisibility(8);
            }
            ViewGroup viewGroup12 = this.f135510f;
            if (viewGroup12 != null) {
                viewGroup12.setVisibility(0);
            }
            ViewGroup viewGroup13 = this.f135510f;
            if (viewGroup13 != null) {
                viewGroup13.setBackground(a.i(getContext(), R.drawable.d25));
            }
            ViewGroup viewGroup14 = this.f135510f;
            if (viewGroup14 != null) {
                viewGroup14.setEnabled(true);
            }
            ViewGroup viewGroup15 = this.f135510f;
            if (viewGroup15 != null) {
                viewGroup15.setOnClickListener(new c0(this));
            }
        } else if (i16 == 3) {
            ViewGroup viewGroup16 = this.f135509e;
            if (viewGroup16 != null) {
                viewGroup16.setVisibility(8);
            }
            ViewGroup viewGroup17 = this.f135510f;
            if (viewGroup17 != null) {
                viewGroup17.setVisibility(0);
            }
            ViewGroup viewGroup18 = this.f135510f;
            if (viewGroup18 != null) {
                viewGroup18.setBackground(a.i(getContext(), R.drawable.d24));
            }
            ViewGroup viewGroup19 = this.f135510f;
            if (viewGroup19 != null) {
                viewGroup19.setEnabled(false);
            }
            ViewGroup viewGroup20 = this.f135510f;
            if (viewGroup20 != null) {
                viewGroup20.setOnClickListener(null);
            }
        }
        if (i16 == 0 || i16 == 2) {
            TextView textView2 = this.f135512h;
            if (textView2 != null) {
                textView2.setTextColor(a.d(getContext(), R.color.an));
                return;
            }
            return;
        }
        if (i16 == 3) {
            TextView textView3 = this.f135512h;
            if (textView3 != null) {
                textView3.setTextColor(a.d(getContext(), R.color.UN_BW_0_Alpha_0_3));
                return;
            }
            return;
        }
        if (i16 != 1 || (textView = this.f135512h) == null) {
            return;
        }
        textView.setTextColor(a.d(getContext(), R.color.UN_BW_0_Alpha_0_9));
    }

    public final void b(boolean z16) {
        int i16;
        if (this.f135514m == 0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("showLayoutSelectState >> ");
        sb6.append(hashCode());
        sb6.append(" mediaId: ");
        sb6.append(this.f135514m);
        sb6.append(", isSelect: ");
        sb6.append(z16);
        sb6.append(" currentLivePhotoState: ");
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = this.f135513i;
        o.d(galleryItem$LivePhotoMediaItem);
        sb6.append(galleryItem$LivePhotoMediaItem.f130039w);
        m2.j("MicroMsg.LiteAppLivePhotoTagLayout", sb6.toString(), null);
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem2 = this.f135513i;
        o.d(galleryItem$LivePhotoMediaItem2);
        int i17 = galleryItem$LivePhotoMediaItem2.f130039w;
        if (z16) {
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem3 = this.f135513i;
            o.d(galleryItem$LivePhotoMediaItem3);
            i16 = 1;
            if (galleryItem$LivePhotoMediaItem3.D != 1) {
                i16 = 3;
            } else if (i17 != 0) {
                return;
            }
        } else {
            i16 = 0;
        }
        a(i16);
    }

    public final void setLivePhotoTagClickCallback(d0 callback) {
        o.g(callback, "callback");
        this.f135516o = callback;
    }
}
