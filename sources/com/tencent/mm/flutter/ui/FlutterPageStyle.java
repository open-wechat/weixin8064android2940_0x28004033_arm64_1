package com.tencent.mm.flutter.ui;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import md0.b;
import md0.d;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/flutter/ui/FlutterPageStyle;", "Landroid/os/Parcelable;", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FlutterPageStyle implements Parcelable {
    public static final Parcelable.Creator<FlutterPageStyle> CREATOR = new d();

    /* renamed from: d, reason: collision with root package name */
    public int f64120d;

    /* renamed from: e, reason: collision with root package name */
    public int f64121e;

    /* renamed from: f, reason: collision with root package name */
    public FlutterActivityLaunchConfigs.BackgroundMode f64122f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f64123g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f64124h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f64125i;

    /* renamed from: m, reason: collision with root package name */
    public Integer f64126m;

    /* renamed from: n, reason: collision with root package name */
    public final int f64127n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f64128o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f64129p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f64130q;

    /* renamed from: r, reason: collision with root package name */
    public Integer f64131r;

    public FlutterPageStyle(int i16, int i17, FlutterActivityLaunchConfigs.BackgroundMode backgroundMode, boolean z16, boolean z17, boolean z18, Integer num, int i18, boolean z19, boolean z26, boolean z27, Integer num2) {
        o.g(backgroundMode, "backgroundMode");
        this.f64120d = i16;
        this.f64121e = i17;
        this.f64122f = backgroundMode;
        this.f64123g = z16;
        this.f64124h = z17;
        this.f64125i = z18;
        this.f64126m = num;
        this.f64127n = i18;
        this.f64128o = z19;
        this.f64129p = z26;
        this.f64130q = z27;
        this.f64131r = num2;
        b[] bVarArr = b.f303894d;
    }

    public final void a(FlutterActivityLaunchConfigs.BackgroundMode backgroundMode) {
        o.g(backgroundMode, "<set-?>");
        this.f64122f = backgroundMode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f64120d);
        out.writeInt(this.f64121e);
        out.writeString(this.f64122f.name());
        out.writeInt(this.f64123g ? 1 : 0);
        out.writeInt(this.f64124h ? 1 : 0);
        out.writeInt(this.f64125i ? 1 : 0);
        Integer num = this.f64126m;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        out.writeInt(this.f64127n);
        out.writeInt(this.f64128o ? 1 : 0);
        out.writeInt(this.f64129p ? 1 : 0);
        out.writeInt(this.f64130q ? 1 : 0);
        Integer num2 = this.f64131r;
        if (num2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num2.intValue());
        }
    }

    public /* synthetic */ FlutterPageStyle(int i16, int i17, FlutterActivityLaunchConfigs.BackgroundMode backgroundMode, boolean z16, boolean z17, boolean z18, Integer num, int i18, boolean z19, boolean z26, boolean z27, Integer num2, int i19, i iVar) {
        this((i19 & 1) != 0 ? 0 : i16, (i19 & 2) != 0 ? 0 : i17, (i19 & 4) != 0 ? FlutterActivityLaunchConfigs.BackgroundMode.transparent : backgroundMode, (i19 & 8) != 0 ? true : z16, (i19 & 16) != 0 ? true : z17, (i19 & 32) != 0 ? true : z18, (i19 & 64) != 0 ? null : num, (i19 & 128) == 0 ? i18 : 0, (i19 & 256) != 0 ? true : z19, (i19 & 512) != 0 ? true : z26, (i19 & 1024) == 0 ? z27 : true, (i19 & 2048) == 0 ? num2 : null);
    }
}
