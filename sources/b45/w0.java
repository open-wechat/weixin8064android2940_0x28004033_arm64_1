package b45;

import android.os.Looper;
import com.tencent.mm.ui.transmit.MMCreateChatroomUI;
import java.util.List;

/* loaded from: classes7.dex */
public class w0 extends com.tencent.mm.ui.contact.n4 {

    /* renamed from: m, reason: collision with root package name */
    public final MMCreateChatroomUI f12420m;

    /* renamed from: n, reason: collision with root package name */
    public fs2.c f12421n;

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f12422o;

    /* renamed from: p, reason: collision with root package name */
    public String f12423p;

    /* renamed from: q, reason: collision with root package name */
    public fs2.u f12424q;

    /* renamed from: r, reason: collision with root package name */
    public final es2.x f12425r;

    public w0(MMCreateChatroomUI mMCreateChatroomUI, int i16) {
        super(mMCreateChatroomUI, false, i16);
        this.f12422o = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f12425r = new v0(this);
        this.f12420m = mMCreateChatroomUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list;
        fs2.u uVar = this.f12424q;
        if (uVar == null || (list = uVar.f233130e) == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        com.tencent.mm.ui.contact.item.d x0Var;
        fs2.w wVar = (fs2.w) this.f12424q.f233130e.get(i16);
        if (wVar.f233145e.equals("no_result\u200b")) {
            x0Var = new com.tencent.mm.ui.contact.item.x0(i16);
        } else {
            com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
            uVar.B = wVar;
            uVar.f193897z = this.f12424q.f233129d;
            uVar.f193914e = this.f194114f;
            uVar.f193932w = true;
            uVar.f193931v = i16 + 1;
            int i17 = wVar.f233142b;
            int i18 = wVar.f233143c;
            uVar.f193930u = i17;
            uVar.f193929t = i18;
            x0Var = uVar;
        }
        x0Var.f193925p = this.f12423p;
        x0Var.f193928s = this.f194116h;
        x0Var.f193914e = false;
        return x0Var;
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
        if (this.f12421n != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f12421n);
        }
        this.f12423p = null;
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        this.f12423p = str;
        fs2.t tVar = new fs2.t();
        tVar.f233122n = this.f12422o;
        tVar.f233121m = this.f12425r;
        tVar.f233111c = str;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233115g = new int[]{131072};
        tVar.f233118j.add("filehelper");
        tVar.f233118j.add(nt0.w1.s());
        tVar.f233118j.addAll(this.f12420m.G.t());
        this.f12421n = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
    }
}
