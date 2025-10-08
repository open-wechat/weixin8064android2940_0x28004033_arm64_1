package ju0;

import android.view.View;

/* loaded from: classes7.dex */
public class f extends gp3.j implements yw0.p {

    /* renamed from: d, reason: collision with root package name */
    public View.OnClickListener f284178d;

    /* renamed from: e, reason: collision with root package name */
    public View.OnLongClickListener f284179e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnTouchListener f284180f;

    /* renamed from: g, reason: collision with root package name */
    public final int f284181g;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "emojiGravity", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "emojiMd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "emojiCacheKey", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "isPlayed", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "String", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appname", "", 1, false, null)});
        this.f284181g = iAppendAttrs;
        super.set__serialName("emojiViewModel");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", 0L, Boolean.FALSE, "", "", ""});
    }

    public Object clone() {
        return super.clone();
    }

    public String getAppId() {
        return super.getString(this.f284181g + 5);
    }

    public String getAppName() {
        return super.getString(this.f284181g + 6);
    }

    public long k() {
        return super.getLong(this.f284181g + 2);
    }

    public String m() {
        return super.getString(this.f284181g + 4);
    }

    public int o() {
        return super.getInteger(this.f284181g + 0);
    }

    public String p() {
        return super.getString(this.f284181g + 1);
    }

    public boolean r() {
        return super.getBoolean(this.f284181g + 3);
    }

    public void s(String str) {
        super.set(this.f284181g + 5, str);
    }

    public void t(String str) {
        super.set(this.f284181g + 6, str);
    }

    public void u(long j16) {
        super.set(this.f284181g + 2, Long.valueOf(j16));
    }

    public void w(String str) {
        super.set(this.f284181g + 4, str);
    }

    public void x(int i16) {
        super.set(this.f284181g + 0, Integer.valueOf(i16));
    }

    public void y(String str) {
        super.set(this.f284181g + 1, str);
    }

    public void z(boolean z16) {
        super.set(this.f284181g + 3, Boolean.valueOf(z16));
    }
}
