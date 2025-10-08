package md2;

import android.content.Context;
import tw4.u7;

/* loaded from: classes.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f304054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304055e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(Context context, String str) {
        super(0);
        this.f304054d = context;
        this.f304055e = str;
    }

    @Override // di5.a
    public Object invoke() {
        u7.makeText(this.f304054d, "Debug " + this.f304055e, 0).show();
        return oh5.f0.f319900a;
    }
}
