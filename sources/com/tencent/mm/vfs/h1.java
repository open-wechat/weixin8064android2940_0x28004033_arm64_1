package com.tencent.mm.vfs;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class h1 implements a0 {

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f199651i = Pattern.compile("[A-Za-z0-9_]+");

    /* renamed from: d, reason: collision with root package name */
    public final Object f199652d;

    /* renamed from: e, reason: collision with root package name */
    public final f1 f199653e;

    /* renamed from: f, reason: collision with root package name */
    public final String f199654f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f199655g;

    /* renamed from: h, reason: collision with root package name */
    public char f199656h;

    public h1(FileSystem fileSystem, String str, String str2) {
        this.f199652d = fileSystem;
        this.f199653e = new f1(str);
        this.f199654f = str2;
        c();
    }

    @Override // com.tencent.mm.vfs.a0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Iterable b(Map map) {
        String[] strArrB = this.f199653e.b(map);
        return strArrB == null ? Collections.emptyList() : new j65.b(Arrays.asList(strArrB), new g1(this, map));
    }

    public final void c() {
        Pattern pattern = f199651i;
        String str = this.f199654f;
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            throw new IllegalArgumentException("No output variable recognized: " + str);
        }
        int iEnd = matcher.end();
        if (iEnd == str.length()) {
            this.f199655g = null;
            return;
        }
        this.f199656h = str.charAt(iEnd);
        this.f199655g = new ArrayList();
        do {
            this.f199655g.add(matcher.group());
        } while (matcher.find());
    }

    public void d(Parcel parcel) {
        parcel.writeString(this.f199653e.f199607a);
        parcel.writeString(this.f199654f);
        Object obj = this.f199652d;
        if (obj instanceof FileSystem) {
            parcel.writeByte((byte) 0);
            parcel.writeParcelable((FileSystem) obj, 0);
        } else {
            parcel.writeByte((byte) 1);
            ((h1) obj).d(parcel);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f199652d.equals(h1Var.f199652d) && this.f199653e.equals(h1Var.f199653e) && this.f199654f.equals(h1Var.f199654f);
    }

    public int hashCode() {
        Object[] objArr = {this.f199652d, this.f199653e, this.f199654f};
        Pattern pattern = e8.f199603a;
        return Arrays.deepHashCode(objArr);
    }

    public String toString() {
        return "$:" + this.f199652d;
    }

    public h1(Parcel parcel) {
        this.f199653e = new f1(parcel.readString());
        this.f199654f = parcel.readString();
        if (parcel.readByte() == 0) {
            this.f199652d = parcel.readParcelable(h1.class.getClassLoader());
        } else {
            this.f199652d = new h1(parcel);
        }
        c();
    }
}
