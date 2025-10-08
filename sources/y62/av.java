package y62;

import android.content.Context;

/* loaded from: classes.dex */
public final class av extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f430261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f430262e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f430263f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(String str, int i16, Context context) {
        super(0);
        this.f430261d = str;
        this.f430262e = i16;
        this.f430263f = context;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f430261d;
        if (str != null) {
            int i16 = this.f430262e;
            Context context = this.f430263f;
            if (i16 == 1 || i16 != 2) {
                tw4.u7.makeText(context, str, 1).show();
            } else {
                tw4.u7.m(context, str);
            }
        }
        return oh5.f0.f319900a;
    }
}
