package ao4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class a extends c {

    /* renamed from: e, reason: collision with root package name */
    public final int f8310e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.a(0, "type", "", 2, false, null)});
        this.f8310e = iAppendAttrs;
        super.set__serialName("videomsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0});
    }

    public int getType() {
        return super.getInteger(this.f8310e + 0);
    }

    public void k(int i16) {
        super.set(this.f8310e + 0, Integer.valueOf(i16));
    }
}
