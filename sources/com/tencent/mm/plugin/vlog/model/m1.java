package com.tencent.mm.plugin.vlog.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import wq4.xm6;

/* loaded from: classes13.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f165602a;

    /* renamed from: b, reason: collision with root package name */
    public final List f165603b;

    /* renamed from: c, reason: collision with root package name */
    public final String f165604c;

    /* renamed from: d, reason: collision with root package name */
    public final xm6 f165605d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f165606e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f165607f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f165608g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f165609h;

    public m1(long j16, List materials, String netMusicPath, xm6 xEffectConfig, ArrayList editItems, ArrayList editData, float[] drawingRect, float[] fArr, int i16, kotlin.jvm.internal.i iVar) {
        editItems = (i16 & 16) != 0 ? new ArrayList() : editItems;
        editData = (i16 & 32) != 0 ? new ArrayList() : editData;
        drawingRect = (i16 & 64) != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : drawingRect;
        fArr = (i16 & 128) != 0 ? null : fArr;
        kotlin.jvm.internal.o.g(materials, "materials");
        kotlin.jvm.internal.o.g(netMusicPath, "netMusicPath");
        kotlin.jvm.internal.o.g(xEffectConfig, "xEffectConfig");
        kotlin.jvm.internal.o.g(editItems, "editItems");
        kotlin.jvm.internal.o.g(editData, "editData");
        kotlin.jvm.internal.o.g(drawingRect, "drawingRect");
        this.f165602a = j16;
        this.f165603b = materials;
        this.f165604c = netMusicPath;
        this.f165605d = xEffectConfig;
        this.f165606e = editItems;
        this.f165607f = editData;
        this.f165608g = drawingRect;
        this.f165609h = fArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return this.f165602a == m1Var.f165602a && kotlin.jvm.internal.o.b(this.f165603b, m1Var.f165603b) && kotlin.jvm.internal.o.b(this.f165604c, m1Var.f165604c) && kotlin.jvm.internal.o.b(this.f165605d, m1Var.f165605d) && kotlin.jvm.internal.o.b(this.f165606e, m1Var.f165606e) && kotlin.jvm.internal.o.b(this.f165607f, m1Var.f165607f) && kotlin.jvm.internal.o.b(this.f165608g, m1Var.f165608g) && kotlin.jvm.internal.o.b(this.f165609h, m1Var.f165609h);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Long.hashCode(this.f165602a) * 31) + this.f165603b.hashCode()) * 31) + this.f165604c.hashCode()) * 31) + this.f165605d.hashCode()) * 31) + this.f165606e.hashCode()) * 31) + this.f165607f.hashCode()) * 31) + Arrays.hashCode(this.f165608g)) * 31;
        float[] fArr = this.f165609h;
        return iHashCode + (fArr == null ? 0 : Arrays.hashCode(fArr));
    }

    public String toString() {
        return "VLogScriptModel(respId=" + this.f165602a + ", materials=" + this.f165603b + ", netMusicPath='" + this.f165604c + "', xEffectConfig=" + this.f165605d + ", editItems=" + this.f165606e + ", editData=" + this.f165607f + ", drawingRect=" + Arrays.toString(this.f165608g) + ')';
    }
}
