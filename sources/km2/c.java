package km2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lm2.f;
import lm2.g;
import lm2.m;
import om2.y;
import pm2.n;
import wq4.v04;

/* loaded from: classes2.dex */
public final class c extends f {

    /* renamed from: b, reason: collision with root package name */
    public final String f291480b = "PostLog.FinderPipeline";

    /* renamed from: c, reason: collision with root package name */
    public final lm2.c f291481c = new lm2.c("FinderPlDefault", 1);

    /* renamed from: d, reason: collision with root package name */
    public final Map f291482d;

    /* renamed from: e, reason: collision with root package name */
    public final d f291483e;

    public c() {
        lm2.c cVar = new lm2.c("FinderPlResult", 1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(1, new lm2.c("FinderPostPrepareStage", 1));
        linkedHashMap.put(2, new lm2.c("FinderMediaProcessStage", 1));
        linkedHashMap.put(3, new lm2.c("FinderUploadStage", 1));
        linkedHashMap.put(4, new lm2.c("FinderPostCgiStage", 1));
        linkedHashMap.put(100, cVar);
        this.f291482d = linkedHashMap;
        this.f291483e = new d();
    }

    public final void b(g gVar) {
        m mVarC;
        FinderItem finderItemS0 = ((w6) n0.c(w6.class)).jd().S0();
        String str = this.f291480b;
        if (finderItemS0 != null) {
            StringBuilder sb6 = new StringBuilder("checking post-waiting finder feed from db, next will post: ");
            sb6.append(finderItemS0.getLocalId());
            sb6.append(' ');
            sb6.append(finderItemS0.m130getCreateTime());
            sb6.append(' ');
            v04 postInfo = finderItemS0.getPostInfo();
            sb6.append(postInfo != null ? Integer.valueOf(postInfo.getInteger(1)) : null);
            m2.j(str, sb6.toString(), null);
            m mVarC2 = c(finderItemS0);
            if (mVarC2 != null) {
                a(mVarC2);
                return;
            }
            return;
        }
        dl2.m mVarWc = ((w6) n0.c(w6.class)).Wc();
        mVarWc.getClass();
        e30 e30Var = new e30();
        String str2 = "SELECT * FROM FinderDraftItem  WHERE " + mVarWc.f214851e + " AND " + mVarWc.f214852f + " AND " + mVarWc.f214854h + " ORDER BY " + mVarWc.f214850d + ".localId ASC LIMIT 1";
        Cursor cursorA = mVarWc.f214855i.a(str2, null, 2);
        m2.j("Finder.FinderDraftStorage", "getWaitingPost " + str2, null);
        if (cursorA.moveToFirst()) {
            e30Var.convertFrom(cursorA);
            cursorA.close();
        } else {
            cursorA.close();
            e30Var = null;
        }
        StringBuilder sb7 = new StringBuilder("checking post-waiting finder draft from db, next will post: ");
        sb7.append(e30Var != null ? Long.valueOf(e30Var.field_localId) : null);
        sb7.append(' ');
        sb7.append(e30Var != null ? Integer.valueOf(e30Var.field_createTime) : null);
        m2.j(str, sb7.toString(), null);
        if (e30Var != null && (mVarC = c(e30Var)) != null) {
            a(mVarC);
        } else {
            if (gVar == null || o.b(gVar.b(), "PostFileClearStage")) {
                return;
            }
            a(new nm2.b());
        }
    }

    public final m c(Object obj) {
        if (obj instanceof FinderItem) {
            FinderItem finderItem = (FinderItem) obj;
            return finderItem.isMvFeed() ? new sm2.g(finderItem) : finderItem.isNewLife() ? new tm2.f(finderItem) : new n(finderItem);
        }
        if (!(obj instanceof e30)) {
            return null;
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119193r).getValue()).p()).intValue() == 0) {
            return null;
        }
        e30 e30Var = (e30) obj;
        return e30Var.field_objectType == 2 ? new y(e30Var) : new om2.m(e30Var);
    }
}
