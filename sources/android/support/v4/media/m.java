package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.y;

/* loaded from: classes14.dex */
public class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        Bundle bundle;
        Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
        if (objCreateFromParcel == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
        String strG = n.g(mediaDescription);
        CharSequence charSequenceI = n.i(mediaDescription);
        CharSequence charSequenceH = n.h(mediaDescription);
        CharSequence charSequenceC = n.c(mediaDescription);
        Bitmap bitmapE = n.e(mediaDescription);
        Uri uriF = n.f(mediaDescription);
        Bundle bundleD = n.d(mediaDescription);
        if (bundleD != null) {
            y.a(bundleD);
            try {
                bundleD.isEmpty();
            } catch (BadParcelableException unused) {
                bundleD = null;
            }
        }
        Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uriA == null) {
            bundle = bundleD;
        } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
            bundle = null;
        } else {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        if (uriA == null) {
            uriA = o.a(mediaDescription);
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
        mediaDescriptionCompat.f4769o = mediaDescription;
        return mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MediaDescriptionCompat[i16];
    }
}
