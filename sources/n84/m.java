package n84;

import android.app.Service;
import com.tencent.unit_rc.WeakPtr;

/* loaded from: classes9.dex */
public final class m extends i84.h {

    /* renamed from: f, reason: collision with root package name */
    public final g74.a f309415f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Service context, WeakPtr weakPtr, g84.c config, g74.a tingBizType) {
        super(context, tingBizType, weakPtr);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        this.f309415f = tingBizType;
    }

    @Override // i84.h
    public int c() {
        return this.f309415f.f236598d;
    }

    @Override // i84.h
    public int[] d() {
        return new int[]{0, 1, 2};
    }
}
