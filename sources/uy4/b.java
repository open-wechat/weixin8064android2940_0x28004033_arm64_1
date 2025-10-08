package uy4;

import android.view.View;
import com.tencent.mm.protobuf.j;
import wn4.g;

/* loaded from: classes7.dex */
public class b extends cn.a {

    /* renamed from: e */
    public Object f376938e;

    /* renamed from: f */
    public CharSequence f376939f;

    /* renamed from: g */
    public Object f376940g;

    /* renamed from: h */
    public Integer f376941h;

    /* renamed from: i */
    public Integer f376942i;

    /* renamed from: m */
    public boolean f376943m;

    /* renamed from: n */
    public CharSequence f376944n;

    /* renamed from: o */
    public View.OnLongClickListener f376945o;

    /* renamed from: p */
    public View.OnClickListener f376946p;

    /* renamed from: q */
    public int f376947q;

    /* renamed from: r */
    public a f376948r;

    /* renamed from: s */
    public final int f376949s;

    public b() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "referMsg", "", 8, false, g.class, null)});
        this.f376949s = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        this.f376947q = -1;
        this.f376948r = a.f376935h;
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public g k() {
        return (g) super.getCustom(this.f376949s + 0);
    }

    public void m(g gVar) {
        super.set(this.f376949s + 0, gVar);
    }
}
