package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public class w0 {

    /* renamed from: a, reason: collision with root package name */
    public String f95458a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f95459b;

    /* renamed from: c, reason: collision with root package name */
    public final int f95460c;

    /* renamed from: d, reason: collision with root package name */
    public final long f95461d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f95462e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f95463f;

    /* renamed from: g, reason: collision with root package name */
    public final v0 f95464g;

    public w0(j0 j0Var) throws NoSuchAlgorithmException {
        String strA;
        this.f95460c = 0;
        v0 v0Var = new v0(this);
        this.f95464g = v0Var;
        this.f95459b = j0Var;
        if (j0Var == null) {
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "[getImagePath] msg is null !", null);
            strA = "";
        } else {
            strA = j0Var.a();
        }
        this.f95458a = strA;
        this.f95461d = j0Var.f95395a.field_updateTime;
        if (j0Var.d() || j0Var.c()) {
            this.f95462e = true;
            v0Var.f95455a = x8.u(j0Var.f95396b.f416120y);
        }
        if (j0Var.b()) {
            this.f95463f = true;
        }
    }

    public boolean equals(Object obj) {
        j0 j0Var = this.f95459b;
        return (j0Var == null || !(obj instanceof j0) || obj == null) ? super.equals(obj) : j0Var.f95396b.T.equals(((j0) obj).f95396b.T);
    }

    public w0(long j16) {
        this.f95460c = 0;
        this.f95464g = new v0(this);
        this.f95461d = j16;
        this.f95460c = Integer.MAX_VALUE;
    }
}
