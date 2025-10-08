package ln4;

import com.tencent.mm.sdk.platformtools.x8;
import gp3.j;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f298859d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "lastEditingMsg", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "lastEditingQuote", "", 8, false, c.class, null), com.tencent.mm.protobuf.j.a(0, "voiceInput", "", 7, false, null), com.tencent.mm.protobuf.j.d(0, "recentAtRecord", "oneAtRecord", 8, true, b.class, null)});
        this.f298859d = iAppendAttrs;
        super.set__serialName("DraftInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", null, Boolean.FALSE, new LinkedList()});
    }

    public String k() {
        return super.getString(this.f298859d + 0);
    }

    public c m() {
        return (c) super.getCustom(this.f298859d + 1);
    }

    public LinkedList o() {
        return super.getLinkedList(this.f298859d + 3);
    }

    public boolean p() {
        return super.getBoolean(this.f298859d + 2);
    }

    public void r(String str) {
        super.set(this.f298859d + 0, str);
    }

    public void s(c cVar) {
        super.set(this.f298859d + 1, cVar);
    }

    public void t(LinkedList linkedList) {
        super.set(this.f298859d + 3, linkedList);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("DraftInfo(lastEditingMsg='");
        int i16 = this.f298859d;
        sb6.append(x8.G1(super.getString(i16 + 0)));
        sb6.append("', quoteDraft={");
        c cVar = (c) super.getCustom(i16 + 1);
        sb6.append(cVar != null ? cVar.k() : 0L);
        sb6.append("}, voiceInput=");
        sb6.append(super.getBoolean(i16 + 2));
        sb6.append(')');
        return sb6.toString();
    }

    public void u(boolean z16) {
        super.set(this.f298859d + 2, Boolean.valueOf(z16));
    }
}
