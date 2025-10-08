package o52;

import org.chromium.net.NetError;

/* loaded from: classes9.dex */
public class e extends es2.a {
    @Override // es2.a
    public void B() {
        if (y()) {
            H(-400L, 6L);
        }
    }

    @Override // es2.u
    public String getName() {
        return "FTS5FinderFollowerStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 1792;
    }

    @Override // es2.u
    public int getType() {
        return 1792;
    }

    @Override // es2.a
    public String r() {
        return "FinderFollow";
    }

    @Override // es2.a
    public boolean y() {
        return !i(NetError.ERR_CACHE_MISS, 6);
    }
}
