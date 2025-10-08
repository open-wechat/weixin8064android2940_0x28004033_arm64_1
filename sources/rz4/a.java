package rz4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f351229e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "thumbWidth", "", 2, false, null), j.e(0, "thumbHeight", "", 2, false, null), j.e(0, "thumbPath", "", 1, false, null), j.e(0, "videoPath", "", 1, false, null), j.e(0, "videoDuration", "", 2, false, null)});
        this.f351229e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, "", "", 0});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public String getThumbPath() {
        return super.getString(this.f351229e + 2);
    }

    public int getVideoDuration() {
        return super.getInteger(this.f351229e + 4);
    }

    public String k() {
        return super.getString(this.f351229e + 3);
    }

    public void m(int i16) {
        super.set(this.f351229e + 1, Integer.valueOf(i16));
    }

    public void o(String str) {
        super.set(this.f351229e + 2, str);
    }

    public void p(int i16) {
        super.set(this.f351229e + 0, Integer.valueOf(i16));
    }

    public void r(int i16) {
        super.set(this.f351229e + 4, Integer.valueOf(i16));
    }

    public void s(String str) {
        super.set(this.f351229e + 3, str);
    }
}
