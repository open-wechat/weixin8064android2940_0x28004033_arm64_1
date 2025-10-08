package dc1;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements ne1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ga1.f f209928a;

    public a(ga1.f fVar) {
        this.f209928a = fVar;
    }

    @Override // ne1.a
    public String a(String str, String str2, int i16) {
        if (!o.b(str, "sendRichTextInfo")) {
            return "";
        }
        o.d(str2);
        this.f209928a.e("onWebRichTextInfo2AppService", str2);
        return "";
    }
}
