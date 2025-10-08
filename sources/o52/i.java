package o52;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.sdk.platformtools.m2;
import fs2.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import pp2.ia;

/* loaded from: classes9.dex */
public class i extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k f316640q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, fs2.t tVar) {
        super(tVar);
        this.f316640q = kVar;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchFinderFollowTask";
    }

    @Override // fs2.c
    public int k() {
        return 47;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        if (((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            m2.j("MicroMsg.FTS.FTS5SearchFinderFollowerLogic", "execSearch, isTeenModeAndViewNothing.", null);
            return;
        }
        fs2.t tVar = this.f233105n;
        uVar.f233129d = fs2.q.b(tVar.f233111c, true);
        uVar.f233130e = new ArrayList();
        HashSet hashSet = new HashSet();
        Cursor cursorE = this.f316640q.f316644f.E(uVar.f233129d, es2.d.f223659f, tVar.f233116h, null, true, true);
        while (cursorE.moveToNext()) {
            try {
                x xVar = new x();
                xVar.c(cursorE);
                if (!hashSet.contains(Long.valueOf(xVar.f233144d)) && !tVar.f233118j.contains(xVar.f233145e)) {
                    xVar.a();
                    uVar.f233130e.add(xVar);
                    hashSet.add(Long.valueOf(xVar.f233144d));
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    cursorE.close();
                    throw th7;
                }
            }
        }
        cursorE.close();
        Comparator comparator = tVar.f233120l;
        if (comparator != null) {
            Collections.sort(uVar.f233130e, comparator);
        }
    }
}
