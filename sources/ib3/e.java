package ib3;

import android.graphics.Bitmap;
import di5.p;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.l;
import oh5.f0;

/* loaded from: classes10.dex */
public final class e extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f269198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f269199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cc4.a f269200f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, a aVar, cc4.a aVar2) {
        super(2);
        this.f269198d = iVar;
        this.f269199e = aVar;
        this.f269200f = aVar2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = this.f269198d;
        l.d(iVar.f269211c, null, null, new d(this.f269199e, ((Number) obj).longValue(), this.f269200f, (Bitmap) obj2, iVar, null), 3, null);
        return f0.f319900a;
    }
}
