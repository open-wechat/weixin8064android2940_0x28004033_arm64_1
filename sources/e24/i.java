package e24;

import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gl.r7;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import ht4.o0;
import ht4.u0;

/* loaded from: classes4.dex */
public final class i extends l0 implements o0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f218048e = {l0.getCreateSQLs(h.f218046q, "MMStoryHistoryItem")};

    /* renamed from: f, reason: collision with root package name */
    public static final String f218049f = "select * from MMStoryHistoryItem ";

    /* renamed from: d, reason: collision with root package name */
    public final i0 f218050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(i0 db6) {
        super(db6, h.f218046q, "MMStoryHistoryItem", r7.f252254g);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = h.f218046q;
        this.f218050d = db6;
    }

    public final boolean G0(h storyHistoryInfo) {
        kotlin.jvm.internal.o.g(storyHistoryInfo, "storyHistoryInfo");
        Cursor cursorJ = this.f218050d.j(f218049f + " WHERE MMStoryHistoryItem.date = '" + storyHistoryInfo.y0() + '\'', null);
        int count = cursorJ.getCount();
        cursorJ.close();
        return count > 0 ? update(storyHistoryInfo, FFmpegMetadataRetriever.METADATA_KEY_DATE) : super.replace(storyHistoryInfo);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
    }

    public final h x0(String date) {
        kotlin.jvm.internal.o.g(date, "date");
        Cursor cursorJ = this.f218050d.j(f218049f + " WHERE MMStoryHistoryItem.date = '" + date + '\'', null);
        if (!cursorJ.moveToFirst()) {
            cursorJ.close();
            return null;
        }
        h hVar = new h();
        hVar.convertFrom(cursorJ);
        cursorJ.close();
        return hVar;
    }
}
