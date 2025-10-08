package com.tencent.mm.feature.avatar;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f62043d;

    /* renamed from: e */
    public final /* synthetic */ String f62044e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, String str) {
        super(1);
        this.f62043d = fVar;
        this.f62044e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        String str = this.f62043d.f62046a;
        Objects.toString(bitmap);
        if (kotlin.jvm.internal.o.b(this.f62043d.f62047b, this.f62044e)) {
            this.f62043d.f62048c = bitmap;
            this.f62043d.invalidateSelf();
        } else {
            m2.j(this.f62043d.f62046a, "invalidateLogic#tryUpdateAvatarAsync, drawable already reused", null);
        }
        return oh5.f0.f319900a;
    }
}
