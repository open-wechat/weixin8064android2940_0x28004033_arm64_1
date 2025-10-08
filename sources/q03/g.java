package q03;

/* loaded from: classes9.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String bizName, String appId, String page, String query, String str) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(page, "page");
        kotlin.jvm.internal.o.g(query, "query");
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                query = str;
            }
        }
        return "[" + bizName + "]<minimize>-[" + appId + '-' + page + "]-{" + query + '}';
    }
}
