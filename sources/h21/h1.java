package h21;

/* loaded from: classes6.dex */
public abstract class h1 {
    public static void a(String str) {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H(str + "_entryPagePath");
        if (r4VarH == null) {
            return;
        }
        r4VarH.remove("keyEntryPagePath");
    }
}
