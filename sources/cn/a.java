package cn;

import gp3.j;
import yw0.p;

/* loaded from: classes7.dex */
public class a extends j implements p {

    /* renamed from: d */
    public final int f25376d;

    public a() {
        int iAppendAttrs = appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "msgId", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "msgTalker", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "msgsvrid", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "msgType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "snsId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isExternalShare", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "disableContentClick", "", 7, false, null)});
        this.f25376d = iAppendAttrs;
        set__serialName("previewmsg");
        set__xmlPrefixTag("");
        set__trim(true);
        Boolean bool = Boolean.FALSE;
        replaceDefault(iAppendAttrs, new Object[]{0L, "", 0L, 0, "", bool, bool});
    }

    public Object clone() {
        return super.clone();
    }
}
