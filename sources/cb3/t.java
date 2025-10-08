package cb3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d05.z;
import db3.d0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;
import y10.j0;

/* loaded from: classes10.dex */
public final class t extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f21784d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f21785e;

    /* renamed from: f, reason: collision with root package name */
    public int f21786f;

    /* renamed from: g, reason: collision with root package name */
    public final int f21787g;

    /* renamed from: h, reason: collision with root package name */
    public final SimpleDateFormat f21788h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f21789i;

    /* renamed from: m, reason: collision with root package name */
    public final View.OnClickListener f21790m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnLongClickListener f21791n;

    /* renamed from: o, reason: collision with root package name */
    public k f21792o;

    /* renamed from: p, reason: collision with root package name */
    public final View.OnClickListener f21793p;

    public t(Context mContext) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f21784d = mContext;
        this.f21785e = new ArrayList();
        this.f21786f = 2000;
        this.f21787g = Integer.MAX_VALUE;
        this.f21788h = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        this.f21789i = new LinkedList();
        this.f21790m = new s(this);
        this.f21791n = new r(this);
        this.f21793p = new q(this);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f21789i.size() + this.f21785e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        LinkedList linkedList = this.f21789i;
        if (i16 < linkedList.size()) {
            return ((j) linkedList.get(i16)).f21770a;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        String str;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = holder instanceof h;
        View.OnClickListener onClickListener = this.f21793p;
        if (z16) {
            holder.itemView.setTag(R.id.f41830hj2, Integer.valueOf(i16));
            holder.itemView.setTag(R.id.hjv, 2);
            holder.itemView.setOnClickListener(onClickListener);
            return;
        }
        if (holder instanceof g) {
            holder.itemView.setTag(R.id.f41830hj2, Integer.valueOf(i16));
            holder.itemView.setTag(R.id.hjv, 1);
            holder.itemView.setOnClickListener(onClickListener);
            GalleryItem$MediaItem galleryItem$MediaItemV = v(i16);
            if (galleryItem$MediaItemV == null) {
                m2.e("Music.MusicMvAlbumAdapter", "get item failed", null);
                return;
            }
            String strN = galleryItem$MediaItemV.n();
            kotlin.jvm.internal.o.f(strN, "getThumbPath(...)");
            String str2 = galleryItem$MediaItemV.f130043d;
            kotlin.jvm.internal.o.f(str2, "getOriginalPath(...)");
            if (x8.K0(strN) && x8.K0(str2)) {
                m2.e("Music.MusicMvAlbumAdapter", "null or nil filepath, poi: %s.", Integer.valueOf(i16));
                return;
            }
            g gVar = (g) holder;
            gVar.f21767d.setAlpha(1.0f);
            boolean zX = x();
            TextView textView = gVar.f21768e;
            ImageView imageView = gVar.f21767d;
            CheckBox delegate = gVar.f21769f;
            if (zX) {
                delegate.setChecked(galleryItem$MediaItemV.f130055s);
                if (galleryItem$MediaItemV instanceof GalleryItem$VideoMediaItem) {
                    textView.setVisibility(0);
                    p.f21774i.a(gVar.f21768e, gVar.f21767d, (GalleryItem$VideoMediaItem) galleryItem$MediaItemV, this.f21786f, this.f21787g);
                } else {
                    textView.setVisibility(8);
                    if (galleryItem$MediaItemV.f130055s) {
                        imageView.setAlpha(0.1f);
                    } else {
                        imageView.setAlpha(1.0f);
                    }
                }
            } else {
                textView.setVisibility(8);
                if (galleryItem$MediaItemV instanceof GalleryItem$VideoMediaItem) {
                    textView.setVisibility(0);
                    GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) galleryItem$MediaItemV;
                    p.f21774i.a(gVar.f21768e, gVar.f21767d, galleryItem$VideoMediaItem, this.f21786f, this.f21787g);
                    if (d0.a(galleryItem$VideoMediaItem.f130059w) < d0.c(this.f21786f) || d0.a(galleryItem$VideoMediaItem.f130059w) > d0.c(this.f21787g)) {
                        imageView.setAlpha(0.1f);
                    } else {
                        imageView.setAlpha(1.0f);
                    }
                }
            }
            String str3 = this.f21788h.format(new Date(galleryItem$MediaItemV.f130048i));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            String str4 = (i16 + 1) + ", " + str3;
            if (2 == galleryItem$MediaItemV.getType()) {
                str = "\u89c6\u9891 " + str4;
            } else {
                str = "\u56fe\u7247" + str4;
            }
            imageView.setContentDescription(str);
            ((at2.i) ((j0) n0.c(j0.class))).da(gVar.f21767d, galleryItem$MediaItemV.getType(), strN, str2, galleryItem$MediaItemV.f130047h, galleryItem$MediaItemV.f130048i);
            gVar.itemView.setOnLongClickListener(this.f21791n);
            if (x()) {
                delegate.setVisibility(0);
            } else {
                delegate.setVisibility(8);
            }
            if (delegate.getVisibility() == 0) {
                kotlin.jvm.internal.o.g(delegate, "delegate");
                Object parent = delegate.getParent();
                kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                view.post(new f(delegate, view));
            } else {
                kotlin.jvm.internal.o.g(delegate, "delegate");
                Object parent2 = delegate.getParent();
                kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.View");
                ((View) parent2).setTouchDelegate(null);
            }
            delegate.setTag(R.id.f41830hj2, Integer.valueOf(i16));
            delegate.setOnClickListener(this.f21790m);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = this.f21784d;
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.c49, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new g(viewInflate);
        }
        if (i16 != 2) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.c49, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new g(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.c4x, parent, false);
        kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
        return new h(viewInflate3);
    }

    public final GalleryItem$MediaItem v(int i16) {
        LinkedList linkedList = this.f21789i;
        if (i16 < linkedList.size()) {
            m2.j("Music.MusicMvAlbumAdapter", "get header, pos[%d]", Integer.valueOf(i16));
            return null;
        }
        int size = i16 - linkedList.size();
        ArrayList arrayList = this.f21785e;
        if (size < arrayList.size()) {
            return (GalleryItem$MediaItem) arrayList.get(size);
        }
        m2.s("Music.MusicMvAlbumAdapter", "get item error, media items size[%d], adjustPos[%d]", Integer.valueOf(arrayList.size()), Integer.valueOf(size));
        return null;
    }

    public final int w() {
        return this.f21785e.size();
    }

    public final boolean x() {
        Context context = this.f21784d;
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((c3) zVar.a((AppCompatActivity) context).a(c3.class)).C3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
