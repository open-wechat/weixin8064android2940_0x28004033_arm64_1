package sx4;

import com.tencent.mm.protobuf.j;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class c extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f359524e;

    public c() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "favLocalId", "", 3, false, null), j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null), j.d(0, "xmlContent", "", 8, false, qn4.c.class, null)});
        this.f359524e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0L, 0, null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public int getScene() {
        return super.getInteger(this.f359524e + 1);
    }

    public long k() {
        return super.getLong(this.f359524e + 0);
    }

    public qn4.c m() {
        return (qn4.c) super.getCustom(this.f359524e + 2);
    }

    public void o(long j16) {
        super.set(this.f359524e + 0, Long.valueOf(j16));
    }

    public void p(qn4.c cVar) {
        super.set(this.f359524e + 2, cVar);
    }

    public void r(int i16) {
        super.set(this.f359524e + 1, Integer.valueOf(i16));
    }
}
