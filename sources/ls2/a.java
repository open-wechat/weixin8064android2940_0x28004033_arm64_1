package ls2;

import com.tencent.mm.plugin.fts.o;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class a extends es2.a {
    @Override // es2.a
    public void B() {
        if (y()) {
            ((o) this.f223637f).p(-110L, 3L);
        }
    }

    @Override // es2.u
    public String getName() {
        return "FTS5ChatroomMemberStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 5;
    }

    @Override // es2.u
    public int getType() {
        return 5;
    }

    @Override // es2.a
    public String n() {
        String str = String.format("CREATE TABLE IF NOT EXISTS %s (docid INTEGER PRIMARY KEY, type INT, subtype INT DEFAULT 0, entity_id INTEGER, aux_index TEXT, timestamp INTEGER, status INT DEFAULT 0);", Arrays.copyOf(new Object[]{q()}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    @Override // es2.a
    public String p() {
        return "MicroMsg.FTS.FTS5ChatroomMemberStorage";
    }

    @Override // es2.a
    public String r() {
        return "ChatroomMember";
    }

    @Override // es2.a
    public boolean y() {
        return !i(-110, 3);
    }
}
