package dq;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class b1 extends a {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f215312d;

    /* renamed from: e, reason: collision with root package name */
    public final int f215313e;

    public b1(int i16) {
        ArrayList arrayList;
        EmojiGroupInfo emojiGroupInfo = new EmojiGroupInfo();
        emojiGroupInfo.field_productID = "smiley";
        emojiGroupInfo.field_packName = a3.f181960a.getString(R.string.bx5);
        super(new t(1, emojiGroupInfo));
        EmojiGroupInfo emojiGroupInfo2 = new EmojiGroupInfo();
        emojiGroupInfo2.field_productID = "smiley_recent";
        emojiGroupInfo2.field_packName = a3.f181960a.getString(R.string.f47053bx4);
        i0 i0Var = new i0(new t(1, emojiGroupInfo2));
        List listJ = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().j();
        int iMin = Math.min(listJ != null ? listJ.size() : 0, i16);
        this.f215312d = iMin > 0;
        if (iMin > 0) {
            this.f215308c.add(i0Var);
            this.f215313e += iMin;
            ph5.x0 it = ji5.p.l(0, iMin).iterator();
            while (((ji5.j) it).f280347f) {
                int iB = it.b();
                this.f215308c.add(new a1(new bq.c0(((uu4.e0) listJ.get(iB)).f376122a), true, iB + 1));
            }
        }
        this.f215308c.add(this.f215307b);
        com.tencent.mm.smiley.d1 d1VarB = com.tencent.mm.smiley.d1.b();
        synchronized (d1VarB.f182752c) {
            arrayList = new ArrayList(d1VarB.f182752c);
        }
        this.f215313e += arrayList.size();
        Iterator it5 = arrayList.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            this.f215308c.add(new a1(new bq.c0(((SmileyPanelConfigInfo) next).field_key), false, i18));
            i17 = i18;
        }
    }

    @Override // dq.k0
    public int a() {
        return this.f215313e;
    }
}
