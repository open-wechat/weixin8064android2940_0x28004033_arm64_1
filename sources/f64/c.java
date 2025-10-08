package f64;

/* loaded from: classes6.dex */
public class c extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f226104d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "source_scene", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "source_self_status", "", 1, false, null)});
        this.f226104d = iAppendAttrs;
        super.set__serialName("EnterSceneInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, ""});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        return false;
    }

    public void k(int i16) {
        super.set(this.f226104d + 0, Integer.valueOf(i16));
    }

    public void m(String str) {
        super.set(this.f226104d + 1, str);
    }
}
