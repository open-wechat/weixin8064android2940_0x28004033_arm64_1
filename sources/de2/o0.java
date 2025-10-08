package de2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import md2.n4;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f210484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.a f210485e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ViewGroup viewGroup, td2.a aVar) {
        super(0);
        this.f210484d = viewGroup;
        this.f210485e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new bu(this.f210484d, n4.f304135e, this.f210485e);
    }
}
