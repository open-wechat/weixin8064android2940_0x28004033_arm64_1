package com.tencent.mm.mj_publisher.finder.movie_composing.uic;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.maas_api.MovieComposingOption;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import rq0.s5;
import rq0.t5;
import rq0.u5;
import rq0.v5;
import wq4.vt2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/uic/MovieComposingConfig;", "Landroid/os/Parcelable;", "CREATOR", "rq0/s5", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MovieComposingConfig implements Parcelable {
    public static final s5 CREATOR = new s5(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f65260d;

    /* renamed from: e, reason: collision with root package name */
    public final List f65261e;

    /* renamed from: f, reason: collision with root package name */
    public final MovieComposingOption f65262f;

    /* renamed from: g, reason: collision with root package name */
    public final v5 f65263g;

    /* renamed from: h, reason: collision with root package name */
    public final List f65264h;

    /* renamed from: i, reason: collision with root package name */
    public vt2 f65265i;

    /* renamed from: m, reason: collision with root package name */
    public RecordConfigProvider f65266m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f65267n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f65268o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f65269p;

    /* renamed from: q, reason: collision with root package name */
    public String f65270q;

    /* renamed from: r, reason: collision with root package name */
    public final g f65271r;

    /* renamed from: s, reason: collision with root package name */
    public final g f65272s;

    public MovieComposingConfig(String outputVideoPath, List mediaList, MovieComposingOption option, v5 entryScene, List waitSaveToAlbumAssets) {
        o.g(outputVideoPath, "outputVideoPath");
        o.g(mediaList, "mediaList");
        o.g(option, "option");
        o.g(entryScene, "entryScene");
        o.g(waitSaveToAlbumAssets, "waitSaveToAlbumAssets");
        this.f65260d = outputVideoPath;
        this.f65261e = mediaList;
        this.f65262f = option;
        this.f65263g = entryScene;
        this.f65264h = waitSaveToAlbumAssets;
        this.f65270q = "";
        this.f65271r = h.a(new u5(this));
        this.f65272s = h.a(new t5(this));
    }

    public final boolean a() {
        return this.f65263g == v5.f348419e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f65260d);
        parcel.writeTypedList(this.f65261e);
        parcel.writeParcelable(this.f65262f, i16);
        parcel.writeInt(this.f65263g.ordinal());
        parcel.writeTypedList(this.f65264h);
    }
}
