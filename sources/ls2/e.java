package ls2;

import com.tencent.mm.plugin.fts.o;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class e extends es2.a {
    @Override // es2.a
    public void B() {
        if (y()) {
            ((o) this.f223637f).p(-112L, 2L);
        }
    }

    @Override // es2.u
    public String getName() {
        return "FTS5KefuContactStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 6;
    }

    @Override // es2.u
    public int getType() {
        return 6;
    }

    @Override // es2.a
    public String n() {
        String str = String.format("CREATE TABLE IF NOT EXISTS %s (docid INTEGER PRIMARY KEY, type INT, subtype INT DEFAULT 0, entity_id INTEGER, aux_index TEXT, timestamp INTEGER, status INT DEFAULT 0);", Arrays.copyOf(new Object[]{q()}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    @Override // es2.a
    public String p() {
        return "MicroMsg.FTS.FTS5KefuContactStorage";
    }

    @Override // es2.a
    public String r() {
        return "KefuContact";
    }

    @Override // es2.a
    public boolean y() {
        return !i(-112, 2);
    }
}
