package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class d2 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e2 f129284q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(e2 e2Var, fs2.t tVar) {
        super(tVar);
        this.f129284q = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchTypeMessage";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        o("start");
        uVar.f233130e = new LinkedList();
        ls2.f fVar = this.f129284q.f129296h;
        fs2.t tVar = this.f233105n;
        int[] iArr = tVar.f233116h;
        String str = tVar.f233112d;
        fVar.getClass();
        String str2 = x8.K0(str) ? "" : "AND aux_index = " + str;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 : iArr) {
            stringBuffer.append(i16);
            stringBuffer.append(",");
        }
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) fVar.f223637f).o(String.format("SELECT type, subtype, entity_id, aux_index, timestamp, talker FROM %s WHERE subtype IN (%s) %s AND status >= 0 ORDER BY timestamp desc;", fVar.q(), stringBuffer.substring(0, stringBuffer.length() - 1), str2), null);
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                return;
            }
            fs2.w wVar = new fs2.w();
            wVar.f233142b = cursorWrapper.getInt(0);
            wVar.f233143c = cursorWrapper.getInt(1);
            wVar.f233144d = cursorWrapper.getLong(2);
            wVar.f233145e = cursorWrapper.getString(3);
            wVar.f233146f = cursorWrapper.getLong(4);
            wVar.f233147g = cursorWrapper.getString(5);
            uVar.f233130e.add(wVar);
        }
    }
}
