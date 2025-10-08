package ow0;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f322716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mw0.h f322717e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, mw0.h hVar) {
        super(1);
        this.f322716d = str;
        this.f322717e = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mw0.g gVar = (mw0.g) obj;
        if (gVar != null) {
            gVar.b(this.f322716d, this.f322717e);
        }
        return f0.f319900a;
    }
}
