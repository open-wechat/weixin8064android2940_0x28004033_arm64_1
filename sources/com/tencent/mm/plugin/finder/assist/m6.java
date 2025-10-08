package com.tencent.mm.plugin.finder.assist;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.um2;

/* loaded from: classes9.dex */
public final class m6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f96905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f96906e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ um2 f96907f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96908g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f96909h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f96910i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f96911m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f96912n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f96913o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f96914p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ al2 f96915q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(FinderItem finderItem, um2 um2Var, AppCompatActivity appCompatActivity, boolean z16, di5.l lVar, di5.l lVar2, boolean z17, boolean z18, int i16, al2 al2Var, Continuation continuation) {
        super(2, continuation);
        this.f96906e = finderItem;
        this.f96907f = um2Var;
        this.f96908g = appCompatActivity;
        this.f96909h = z16;
        this.f96910i = lVar;
        this.f96911m = lVar2;
        this.f96912n = z17;
        this.f96913o = z18;
        this.f96914p = i16;
        this.f96915q = al2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m6(this.f96906e, this.f96907f, this.f96908g, this.f96909h, this.f96910i, this.f96911m, this.f96912n, this.f96913o, this.f96914p, this.f96915q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.m6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
