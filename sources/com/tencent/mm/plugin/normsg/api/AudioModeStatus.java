package com.tencent.mm.plugin.normsg.api;

import android.media.AudioManager;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.a3;
import xc3.a;

/* loaded from: classes11.dex */
public class AudioModeStatus implements Parcelable, Cloneable {
    public static final Parcelable.Creator<AudioModeStatus> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public int f143572d;

    /* renamed from: e, reason: collision with root package name */
    public long f143573e;

    /* renamed from: f, reason: collision with root package name */
    public int f143574f;

    /* renamed from: g, reason: collision with root package name */
    public long f143575g;

    public AudioModeStatus() {
        this.f143572d = -1;
        this.f143573e = 0L;
        this.f143574f = -1;
        this.f143575g = 0L;
    }

    public static AudioModeStatus a() {
        AudioManager audioManager = (AudioManager) a3.f181960a.getSystemService("audio");
        AudioModeStatus audioModeStatus = new AudioModeStatus();
        audioModeStatus.f143572d = audioManager.getMode();
        return audioModeStatus;
    }

    public com.tencent.mm.normsg.a b() {
        return new com.tencent.mm.normsg.a(this.f143572d, this.f143573e, this.f143574f, this.f143575g);
    }

    public Object clone() {
        AudioModeStatus audioModeStatus;
        synchronized (this) {
            audioModeStatus = new AudioModeStatus();
            audioModeStatus.f143572d = this.f143572d;
            audioModeStatus.f143573e = this.f143573e;
            audioModeStatus.f143574f = this.f143574f;
            audioModeStatus.f143575g = this.f143575g;
        }
        return audioModeStatus;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f143572d);
        parcel.writeLong(this.f143573e);
        parcel.writeInt(this.f143574f);
        parcel.writeLong(this.f143575g);
    }

    public AudioModeStatus(Parcel parcel) {
        this.f143572d = -1;
        this.f143573e = 0L;
        this.f143574f = -1;
        this.f143575g = 0L;
        this.f143572d = parcel.readInt();
        this.f143573e = parcel.readLong();
        this.f143574f = parcel.readInt();
        this.f143575g = parcel.readLong();
    }
}
