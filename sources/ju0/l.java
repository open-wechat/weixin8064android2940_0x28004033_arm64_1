package ju0;

import android.view.View;

/* loaded from: classes7.dex */
public class l extends gp3.j implements yw0.p {

    /* renamed from: d */
    public float f284229d;

    /* renamed from: e */
    public di5.l f284230e;

    /* renamed from: f */
    public View.OnClickListener f284231f;

    /* renamed from: g */
    public View.OnLongClickListener f284232g;

    /* renamed from: h */
    public View.OnTouchListener f284233h;

    /* renamed from: i */
    public final int f284234i;

    public l() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "imgPath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbImgH", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "thumbImgW", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "isUploadCompleted", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "isSender", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "percentStr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "showUploadingView", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "showDownloadView", "", 7, false, null), com.tencent.mm.protobuf.j.d(0, "imgMsg", "", 8, false, g73.e.class, null)});
        this.f284234i = iAppendAttrs;
        super.set__serialName("imgViewModel");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0, 0, bool, bool2, "", bool2, bool2, null});
    }

    public void A(boolean z16) {
        super.set(this.f284234i + 6, Boolean.valueOf(z16));
    }

    public void B(int i16) {
        super.set(this.f284234i + 1, Integer.valueOf(i16));
    }

    public void C(int i16) {
        super.set(this.f284234i + 2, Integer.valueOf(i16));
    }

    public void D(boolean z16) {
        super.set(this.f284234i + 3, Boolean.valueOf(z16));
    }

    public void E(String str) {
        super.set(this.f284234i + 5, str);
    }

    public Object clone() {
        return super.clone();
    }

    public g73.e k() {
        return (g73.e) super.getCustom(this.f284234i + 8);
    }

    public String m() {
        return super.getString(this.f284234i + 0);
    }

    public boolean o() {
        return super.getBoolean(this.f284234i + 7);
    }

    public boolean p() {
        return super.getBoolean(this.f284234i + 6);
    }

    public int r() {
        return super.getInteger(this.f284234i + 1);
    }

    public int s() {
        return super.getInteger(this.f284234i + 2);
    }

    public String t() {
        return super.getString(this.f284234i + 5);
    }

    public boolean u() {
        return super.getBoolean(this.f284234i + 4);
    }

    public boolean w() {
        return super.getBoolean(this.f284234i + 3);
    }

    public void x(g73.e eVar) {
        super.set(this.f284234i + 8, eVar);
    }

    public void y(String str) {
        super.set(this.f284234i + 0, str);
    }

    public void z(boolean z16) {
        super.set(this.f284234i + 4, Boolean.valueOf(z16));
    }
}
