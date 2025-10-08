package pw2;

import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes9.dex */
public final class u implements vt2.c1 {

    /* renamed from: a */
    public final /* synthetic */ f0 f331341a;

    public u(f0 f0Var) {
        this.f331341a = f0Var;
    }

    public final void a(vt2.d1 d1Var) {
        if (d1Var == null) {
            m2.j("GameLife.ConversationPresenter", "checkHistoryConversation gameLifeHistoryNode null", null);
            return;
        }
        if (!d1Var.f386061a) {
            m2.j("GameLife.ConversationPresenter", "checkHistoryConversation gameLifeNode.hasGameLife false", null);
            return;
        }
        f0 f0Var = this.f331341a;
        iw2.t tVar = f0Var.f331276e;
        tVar.getClass();
        iw2.i iVar = new iw2.i();
        Cursor cursorJ = tVar.f274817d.j("SELECT *, rowid FROM GameLifeConversation WHERE sessionId='@gamelifehistory'", null);
        try {
            if (cursorJ.moveToFirst()) {
                iVar.convertFrom(cursorJ);
                ai5.b.a(cursorJ, null);
            } else {
                ai5.b.a(cursorJ, null);
            }
            int i16 = d1Var.f386062b;
            m2.j("GameLife.ConversationPresenter", "checkHistoryConversation sysrowid: " + iVar.systemRowid + " old: " + iVar.field_unReadCount + " new: " + i16, null);
            int i17 = iVar.field_unReadCount;
            if (i17 == Integer.MAX_VALUE) {
                return;
            }
            long j16 = iVar.systemRowid;
            if (j16 > 0 && i16 <= i17) {
                iVar.field_unReadCount = i16;
                iw2.t tVar2 = f0Var.f331276e;
                tVar2.update(j16, iVar, false);
                tVar2.doNotify("single", 4, iVar);
                return;
            }
            iVar.field_updateTime = kc.c();
            iVar.field_unReadCount = i16;
            iVar.field_sessionId = "@gamelifehistory";
            iVar.field_digest = is4.a.r(a3.f181960a, R.string.fqd);
            iw2.t tVar3 = f0Var.f331276e;
            tVar3.replace(iVar, false);
            tVar3.doNotify("single", iVar.systemRowid <= 0 ? 2 : 1, iVar);
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(cursorJ, th6);
                throw th7;
            }
        }
    }
}
