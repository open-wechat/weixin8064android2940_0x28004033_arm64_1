package cc3;

import gp3.j;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f22825d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "tipsid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ctrl_type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "message_num", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "object_id", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ext_reportinfo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "show_parent_path", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "show_path", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "show_type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "ctrlinfo_business_type", "", 2, false, null)});
        this.f22825d = iAppendAttrs;
        super.set__serialName("coverRedDotInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0, 0L, "", "", "", "", 0, 0});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        o.g(fieldSerializeName, "fieldSerializeName");
        return false;
    }

    public void k(int i16) {
        super.set(this.f22825d + 8, Integer.valueOf(i16));
    }

    public void m(int i16) {
        super.set(this.f22825d + 1, Integer.valueOf(i16));
    }

    public void o(String str) {
        super.set(this.f22825d + 4, str);
    }

    public void p(long j16) {
        super.set(this.f22825d + 2, Long.valueOf(j16));
    }

    public void r(String str) {
        super.set(this.f22825d + 3, str);
    }

    public void s(String str) {
        super.set(this.f22825d + 5, str);
    }

    public void t(String str) {
        super.set(this.f22825d + 6, str);
    }

    public void u(int i16) {
        super.set(this.f22825d + 7, Integer.valueOf(i16));
    }

    public void w(String str) {
        super.set(this.f22825d + 0, str);
    }
}
