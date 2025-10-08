package com.tencent.mm.pluginsdk.model.app;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes7.dex */
public class e extends ht4.l0 implements ds.g0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f178637e = {ht4.l0.getCreateSQLs(d.f178625y0, "appattach")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f178638f = {"DROP INDEX IF EXISTS statusIndex", "CREATE INDEX IF NOT EXISTS msgInfoIdIndex ON appattach ( msgInfoId )", "CREATE INDEX IF NOT EXISTS appattach_statusIndex ON appattach ( status )"};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f178639g = {"DROP INDEX IF EXISTS statusIndex", "CREATE INDEX IF NOT EXISTS msgInfoIdIndex ON appattach ( msgInfoId )", "CREATE INDEX IF NOT EXISTS msgInfoIdTalkerIndex ON appattach ( msgInfoId,msgInfoTalker ) ", "CREATE INDEX IF NOT EXISTS appattach_statusIndex ON appattach ( status )"};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f178640d;

    public e(ht4.i0 i0Var) {
        super(i0Var, d.f178625y0, "appattach", f178638f);
        this.f178640d = i0Var;
        e1(i0Var);
    }

    public /* bridge */ /* synthetic */ boolean G0(long j16, d dVar) {
        return super.get(j16, dVar);
    }

    public d O0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        d dVar = new d();
        dVar.field_mediaSvrId = str;
        if (!get(dVar, "mediaSvrId") && !get(dVar, "mediaId")) {
            return null;
        }
        String str2 = dVar.field_fileFullPath;
        if (str2 != null) {
            if (str2.startsWith(rg0.j1.u().e() + "attachment/")) {
                q7.f(dVar.field_fileFullPath, -1L, 4, false);
            }
        }
        return dVar;
    }

    public d R0(long j16, String str) {
        d dVar = new d();
        dVar.field_msgInfoId = j16;
        dVar.field_msgInfoTalker = str;
        if (sn0.p.T0.a("appattach")) {
            if (!get(dVar, "msgInfoId", "msgInfoTalker")) {
                return null;
            }
            String str2 = dVar.field_fileFullPath;
            if (str2 != null) {
                if (str2.startsWith(rg0.j1.u().e() + "attachment/")) {
                    q7.f(dVar.field_fileFullPath, -1L, 4, false);
                }
            }
            return dVar;
        }
        d dVar2 = new d();
        dVar2.field_msgInfoId = j16;
        if (!get(dVar2, "msgInfoId")) {
            return null;
        }
        String str3 = dVar2.field_fileFullPath;
        if (str3 != null) {
            if (str3.startsWith(rg0.j1.u().e() + "attachment/")) {
                q7.f(dVar2.field_fileFullPath, -1L, 4, false);
            }
        }
        return dVar2;
    }

    public Cursor S0(int i16, CancellationSignal cancellationSignal) {
        ht4.i0 i0Var = this.f178640d;
        if (!(i0Var instanceof xu4.a0)) {
            return null;
        }
        return ((xu4.a0) i0Var).r().query(false, "appattach", d.f178625y0.f264827c, "msgInfoTalker IS NULL", new String[0], null, null, null, i16 + "", cancellationSignal);
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public boolean insert(d dVar) {
        if (dVar != null) {
            sn0.p.a6(dVar.field_msgInfoId, dVar.field_msgInfoTalker);
        }
        return super.insert(dVar);
    }

    public final void e1(ht4.i0 i0Var) {
        Cursor cursorJ = i0Var.j("PRAGMA table_info(appattach)", null);
        int columnIndex = cursorJ.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        boolean z16 = false;
        while (cursorJ.moveToNext()) {
            if (columnIndex >= 0 && "msgInfoTalker".equals(cursorJ.getString(columnIndex))) {
                z16 = true;
            }
        }
        cursorJ.close();
        long jB = rg0.j1.u().f345459f.b(Thread.currentThread().getId());
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachInfoStorage", "it had no [MSGINFOTALKER] column, alter table now: %s", Boolean.valueOf(i0Var.i("appattach", "alter table appattach add msgInfoTalker TEXT")));
        }
        if (jB > 0) {
            rg0.j1.u().f345459f.h(jB);
        }
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public boolean update(d dVar, String... strArr) {
        if (dVar != null) {
            sn0.p.a6(dVar.field_msgInfoId, dVar.field_msgInfoTalker);
        }
        boolean zUpdate = super.update(dVar, strArr);
        String str = dVar.field_mediaId;
        return zUpdate;
    }

    public void m1(long j16, long j17) {
        this.f178640d.i("appattach", " update appattach set status = " + j17 + " , lastModifyTime = " + x8.i1() + " where rowid = " + j16);
        doNotify();
    }

    public /* bridge */ /* synthetic */ boolean x0(d dVar, String[] strArr) {
        return super.delete(dVar, strArr);
    }

    public e(ht4.i0 i0Var, String[] strArr) {
        super(i0Var, d.f178625y0, "appattach", strArr);
        this.f178640d = i0Var;
        e1(i0Var);
    }
}
