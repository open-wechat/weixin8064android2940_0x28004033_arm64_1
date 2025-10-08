package rs2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c2 extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f348993q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f348994r;

    /* renamed from: s, reason: collision with root package name */
    public final a2 f348995s;

    /* renamed from: t, reason: collision with root package name */
    public final b2 f348996t;

    public c2(int i16) {
        super(16, i16);
        this.f348994r = false;
        this.f348995s = new a2(this);
        this.f348996t = new b2(this);
    }

    @Override // js2.g
    public js2.f i() {
        return this.f348995s;
    }
}
