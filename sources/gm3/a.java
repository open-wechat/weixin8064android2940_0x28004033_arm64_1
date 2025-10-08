package gm3;

import kotlin.jvm.internal.o;
import tl3.i;
import tl3.u;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final u f254576a;

    /* renamed from: b, reason: collision with root package name */
    public i f254577b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f254578c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f254579d;

    public a(u helper) {
        o.g(helper, "helper");
        this.f254576a = helper;
        this.f254577b = i.VOIP;
    }

    public abstract boolean a(String str, int i16, boolean z16, long j16, Boolean bool);
}
