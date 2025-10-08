package bm5;

/* loaded from: classes12.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final o a(String encodeUtf8) {
        kotlin.jvm.internal.o.g(encodeUtf8, "$this$encodeUtf8");
        byte[] bytes = encodeUtf8.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "(this as java.lang.String).getBytes(charset)");
        o oVar = new o(bytes);
        oVar.f17070e = encodeUtf8;
        return oVar;
    }
}
