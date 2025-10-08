package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes14.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new m();

    /* renamed from: d */
    public final String f4761d;

    /* renamed from: e */
    public final CharSequence f4762e;

    /* renamed from: f */
    public final CharSequence f4763f;

    /* renamed from: g */
    public final CharSequence f4764g;

    /* renamed from: h */
    public final Bitmap f4765h;

    /* renamed from: i */
    public final Uri f4766i;

    /* renamed from: m */
    public final Bundle f4767m;

    /* renamed from: n */
    public final Uri f4768n;

    /* renamed from: o */
    public MediaDescription f4769o;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f4761d = str;
        this.f4762e = charSequence;
        this.f4763f = charSequence2;
        this.f4764g = charSequence3;
        this.f4765h = bitmap;
        this.f4766i = uri;
        this.f4767m = bundle;
        this.f4768n = uri2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f4762e) + ", " + ((Object) this.f4763f) + ", " + ((Object) this.f4764g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        MediaDescription mediaDescriptionA = this.f4769o;
        if (mediaDescriptionA == null) {
            MediaDescription.Builder builderB = n.b();
            n.n(builderB, this.f4761d);
            n.p(builderB, this.f4762e);
            n.o(builderB, this.f4763f);
            n.j(builderB, this.f4764g);
            n.l(builderB, this.f4765h);
            n.m(builderB, this.f4766i);
            n.k(builderB, this.f4767m);
            o.b(builderB, this.f4768n);
            mediaDescriptionA = n.a(builderB);
            this.f4769o = mediaDescriptionA;
        }
        mediaDescriptionA.writeToParcel(parcel, i16);
    }
}
