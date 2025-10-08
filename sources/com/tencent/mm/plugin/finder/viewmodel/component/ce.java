package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class ce implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ie f125976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f125977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f125978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f125979g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f125980h;

    public ce(ie ieVar, BaseFinderFeed baseFinderFeed, y42.l0 l0Var, String str, String str2) {
        this.f125976d = ieVar;
        this.f125977e = baseFinderFeed;
        this.f125978f = l0Var;
        this.f125979g = str;
        this.f125980h = str2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        if (!((Boolean) obj2).booleanValue()) {
            this.f125976d.S3(this.f125977e, this.f125978f, this.f125979g, this.f125980h, (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? null : null, (112 & 64) != 0 ? null : null);
        }
        return oh5.f0.f319900a;
    }
}
