package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import j9.p;
import s8.i;

/* loaded from: classes15.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new i();

    /* renamed from: d, reason: collision with root package name */
    public final long f25787d;

    /* renamed from: e, reason: collision with root package name */
    public final long f25788e;

    public TimeSignalCommand(long j16, long j17) {
        this.f25787d = j16;
        this.f25788e = j17;
    }

    public static long a(p pVar, long j16) {
        long jM = pVar.m();
        if ((128 & jM) != 0) {
            return 8589934591L & ((((jM & 1) << 32) | pVar.n()) + j16);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f25787d);
        parcel.writeLong(this.f25788e);
    }
}
