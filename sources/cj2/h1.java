package cj2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f24088e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dj2.m f24089f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(i1 i1Var, LinkedList linkedList, dj2.m mVar) {
        super(0);
        this.f24087d = i1Var;
        this.f24088e = linkedList;
        this.f24089f = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f24087d.l(((BaseFinderFeed) this.f24088e.getFirst()).getFeedObject(), this.f24089f.Z1, "setCacheWithPreload");
        return oh5.f0.f319900a;
    }
}
