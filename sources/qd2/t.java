package qd2;

import dz0.sa;
import sf2.j5;
import wq4.qx1;

/* loaded from: classes3.dex */
public abstract class t implements j5, sa {

    /* renamed from: d */
    public long f335623d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f335624e;

    /* renamed from: g */
    public boolean f335626g;

    /* renamed from: h */
    public int f335627h;

    /* renamed from: i */
    public int f335628i;

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f335629m;

    /* renamed from: n */
    public int f335630n;

    /* renamed from: o */
    public boolean f335631o;

    /* renamed from: p */
    public boolean f335632p;

    /* renamed from: q */
    public int f335633q;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f335635s;

    /* renamed from: t */
    public com.tencent.mm.protobuf.g f335636t;

    /* renamed from: u */
    public boolean f335637u;

    /* renamed from: f */
    public String f335625f = "";

    /* renamed from: r */
    public String f335634r = "";

    public final t e(qx1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f335624e = info.getByteString(6);
        String string = info.getString(5);
        if (string == null) {
            string = "";
        }
        this.f335625f = string;
        this.f335626g = info.getBoolean(1);
        this.f335627h = info.getInteger(7);
        this.f335623d = info.getLong(4);
        this.f335628i = info.getInteger(10);
        this.f335629m = info.getByteString(2);
        this.f335630n = info.getInteger(0);
        this.f335631o = info.getBoolean(11);
        this.f335632p = info.getBoolean(12);
        String string2 = info.getString(13);
        this.f335634r = string2 != null ? string2 : "";
        this.f335633q = info.getInteger(9);
        this.f335635s = info.getByteString(14);
        this.f335636t = info.getByteString(15);
        this.f335637u = info.getInteger(16) == 1;
        return this;
    }

    public final qx1 f(qx1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        info.set(6, this.f335624e);
        info.set(5, this.f335625f);
        info.set(1, Boolean.valueOf(this.f335626g));
        info.set(7, Integer.valueOf(this.f335627h));
        info.set(4, Long.valueOf(this.f335623d));
        info.set(10, Integer.valueOf(this.f335628i));
        info.set(2, new com.tencent.mm.protobuf.g(b().toByteArray()));
        info.set(11, Boolean.valueOf(this.f335631o));
        info.set(12, Boolean.valueOf(this.f335632p));
        info.set(13, this.f335634r);
        info.set(9, Integer.valueOf(this.f335633q));
        info.set(14, this.f335635s);
        info.set(15, this.f335636t);
        info.set(16, Integer.valueOf(this.f335637u ? 1 : 0));
        return info;
    }
}
