package bo4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class b extends qn4.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f17254d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.a(0, "endflag", "", 2, false, null), j.a(0, "cancelflag", "", 2, false, null), j.a(0, "forwardflag", "", 2, false, null), j.a(0, "voiceformat", "", 2, false, null), j.a(0, "voicelength", "", 2, false, null), j.a(0, "length", "", 2, false, null), j.a(0, "bufid", "", 2, false, null), j.a(0, "aeskey", "", 1, false, null), j.a(0, "voiceurl", "", 1, false, null), j.a(0, "voicemd5", "", 1, false, null), j.a(0, "clientmsgid", "", 1, false, null), j.a(0, "fromusername", "", 1, false, null)});
        this.f17254d = iAppendAttrs;
        super.set__serialName("voicemsg");
        super.set__xmlPrefixTag("msg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, 0, 0, 0, 0, 0, null, null, null, null, null});
    }

    public int k() {
        return super.getInteger(this.f17254d + 4);
    }
}
