package og;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f319434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar) {
        super(1);
        this.f319434d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        try {
            this.f319434d.invoke(obj);
        } catch (Exception e16) {
            hg.i.c("MagicBrush", e16, "dispatch failed", new Object[0]);
        }
        return f0.f319900a;
    }
}
