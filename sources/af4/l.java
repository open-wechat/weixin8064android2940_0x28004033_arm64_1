package af4;

/* loaded from: classes.dex */
public enum l {
    present,
    /* JADX INFO: Fake field, exist only in values array */
    push;

    public static l a(String str) {
        for (l lVar : values()) {
            if (lVar.toString().equals(str)) {
                return lVar;
            }
        }
        return present;
    }
}
