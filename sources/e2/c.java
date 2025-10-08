package e2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f217762a;

    /* renamed from: b, reason: collision with root package name */
    public final float f217763b;

    /* renamed from: c, reason: collision with root package name */
    public final float f217764c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217765d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217766e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217767f;

    /* renamed from: g, reason: collision with root package name */
    public final float f217768g;

    /* renamed from: h, reason: collision with root package name */
    public final float f217769h;

    /* renamed from: i, reason: collision with root package name */
    public final List f217770i;

    /* renamed from: j, reason: collision with root package name */
    public final List f217771j;

    public c(String name, float f16, float f17, float f18, float f19, float f26, float f27, float f28, List clipPathData, List children, int i16, kotlin.jvm.internal.i iVar) {
        name = (i16 & 1) != 0 ? "" : name;
        f16 = (i16 & 2) != 0 ? 0.0f : f16;
        f17 = (i16 & 4) != 0 ? 0.0f : f17;
        f18 = (i16 & 8) != 0 ? 0.0f : f18;
        f19 = (i16 & 16) != 0 ? 1.0f : f19;
        f26 = (i16 & 32) != 0 ? 1.0f : f26;
        f27 = (i16 & 64) != 0 ? 0.0f : f27;
        f28 = (i16 & 128) != 0 ? 0.0f : f28;
        if ((i16 & 256) != 0) {
            int i17 = p1.f217927a;
            clipPathData = ph5.p0.f327427d;
        }
        children = (i16 & 512) != 0 ? new ArrayList() : children;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(clipPathData, "clipPathData");
        kotlin.jvm.internal.o.g(children, "children");
        this.f217762a = name;
        this.f217763b = f16;
        this.f217764c = f17;
        this.f217765d = f18;
        this.f217766e = f19;
        this.f217767f = f26;
        this.f217768g = f27;
        this.f217769h = f28;
        this.f217770i = clipPathData;
        this.f217771j = children;
    }
}
