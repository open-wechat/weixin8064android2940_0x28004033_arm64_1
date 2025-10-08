package md2;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f304120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304121e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(di5.l lVar, String str) {
        super(1);
        this.f304120d = lVar;
        this.f304121e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ah0.v.V(new l2((Bitmap) obj, this.f304120d, this.f304121e));
        return oh5.f0.f319900a;
    }
}
