package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.metadata.Metadata;

/* loaded from: classes11.dex */
public abstract class Id3Frame implements Metadata.Entry {

    /* renamed from: d, reason: collision with root package name */
    public final String f25763d;

    public Id3Frame(String str) {
        str.getClass();
        this.f25763d = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
