package ju0;

import android.view.View;

/* loaded from: classes7.dex */
public class n extends gp3.j implements yw0.p {

    /* renamed from: d, reason: collision with root package name */
    public View.OnClickListener f284237d;

    /* renamed from: e, reason: collision with root package name */
    public final int f284238e;

    public n() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "sourceText", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourceIconResId", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "sourceAppId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourceBackgroundResId", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "sourceClickable", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "sourceColorResId", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showSource", "", 7, false, null)});
        this.f284238e = iAppendAttrs;
        super.set__serialName("sourceViewModel");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, Boolean.TRUE, null, null});
    }

    public Object clone() {
        return super.clone();
    }

    public Boolean k() {
        return super.getBooleanWrapper(this.f284238e + 6);
    }

    public String m() {
        return super.getString(this.f284238e + 2);
    }

    public Integer o() {
        return super.getIntegerWrapper(this.f284238e + 3);
    }

    public boolean p() {
        return super.getBoolean(this.f284238e + 4);
    }

    public Integer r() {
        return super.getIntegerWrapper(this.f284238e + 5);
    }

    public Integer s() {
        return super.getIntegerWrapper(this.f284238e + 1);
    }

    public String t() {
        return super.getString(this.f284238e + 0);
    }

    public void u(Boolean bool) {
        super.set(this.f284238e + 6, bool);
    }

    public void w(String str) {
        super.set(this.f284238e + 2, str);
    }

    public void x(boolean z16) {
        super.set(this.f284238e + 4, Boolean.valueOf(z16));
    }

    public void y(Integer num) {
        super.set(this.f284238e + 1, num);
    }

    public void z(String str) {
        super.set(this.f284238e + 0, str);
    }
}
