package vg2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protobuf.g;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import sf2.f1;
import wq4.o22;
import wq4.p22;
import wq4.ry3;

/* loaded from: classes2.dex */
public abstract class b extends f1 implements a {

    /* renamed from: n */
    public final o22 f381530n;

    /* renamed from: o */
    public final p22 f381531o;

    /* renamed from: p */
    public final String f381532p;

    /* renamed from: q */
    public final String f381533q;

    /* renamed from: r */
    public final boolean f381534r;

    /* renamed from: s */
    public ry3 f381535s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderItem feedObject, o22 streamCard, p22 container, String str, String str2, boolean z16) {
        super(feedObject);
        o.g(feedObject, "feedObject");
        o.g(streamCard, "streamCard");
        o.g(container, "container");
        this.f381530n = streamCard;
        this.f381531o = container;
        this.f381532p = str;
        this.f381533q = str2;
        this.f381534r = z16;
        ry3 ry3Var = new ry3();
        ry3Var.set(0, Long.valueOf(feedObject.getFeedObject().getId()));
        this.f381535s = ry3Var;
    }

    public abstract int K1();

    @Override // vg2.a
    public g a() {
        return this.f381531o.f407003n;
    }

    @Override // vg2.a
    public void b(int i16) {
        this.f381531o.f407001i = i16;
    }

    @Override // vg2.a
    public int c() {
        return 1;
    }

    @Override // vg2.a
    public void f(g gVar) {
        this.f381531o.f407003n = gVar;
    }

    @Override // vg2.a
    public List g() {
        return c0.k(Long.valueOf(getFeedObject().getFeedObject().getId()));
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return K1();
    }

    @Override // vg2.a
    public int i() {
        return this.f381531o.f406996d;
    }
}
