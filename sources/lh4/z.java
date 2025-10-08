package lh4;

import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class z {

    /* renamed from: a */
    public kh4.w f298240a;

    /* renamed from: b */
    public HashMap f298241b;

    public boolean a(int i16, String str, di5.l onCompleted) {
        kotlin.jvm.internal.o.g(onCompleted, "onCompleted");
        return false;
    }

    public boolean b(String str, String str2, String event, String str3) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    public final kh4.w c() {
        kh4.w wVar = this.f298240a;
        if (wVar != null) {
            return wVar;
        }
        kotlin.jvm.internal.o.o("jsEngine");
        throw null;
    }

    public boolean d(int i16, a manifest, String script, di5.l onCallback) {
        kotlin.jvm.internal.o.g(manifest, "manifest");
        kotlin.jvm.internal.o.g(script, "script");
        kotlin.jvm.internal.o.g(onCallback, "onCallback");
        return false;
    }
}
