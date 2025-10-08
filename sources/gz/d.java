package gz;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.feature.emoji.api.l5;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.c4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import dl.uz;
import dv0.o1;
import dv0.r1;
import ht4.e0;
import java.util.LinkedList;
import java.util.List;
import nt0.g9;
import r53.i3;
import rg0.j1;
import sn0.g0;
import wq4.af0;
import wq4.yd;

@cv4.b(dependencies = {com.tencent.mm.feature.emoji.b0.class})
/* loaded from: classes7.dex */
public class d extends bv4.w implements l5, u0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f257068d = false;

    /* renamed from: e, reason: collision with root package name */
    public final List f257069e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final List f257070f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public n1 f257071g;

    public void aa() {
        List list = this.f257069e;
        if (list.isEmpty()) {
            m2.e("MicroMsg.emoji.EmojiBypService", "no emoji to upload", null);
            return;
        }
        c cVar = (c) ((LinkedList) list).get(0);
        String str = cVar.f257065c;
        Long lValueOf = Long.valueOf(cVar.f257063a);
        nt1.a aVar = new nt1.a();
        aVar.f216441l = r1.f216411h;
        aVar.f314577o = cVar.f257066d;
        aVar.h(str);
        aVar.g(cVar.f257064b);
        aVar.f216436g = lValueOf.longValue();
        o1 o1VarA = aVar.a();
        this.f257071g = o1VarA.f216394a;
        o1VarA.a();
    }

    public void da(String str, EmojiInfo emojiInfo, i8 i8Var, long j16) {
        long jKa;
        int i16;
        i8 i8Var2 = i8Var;
        if (x8.K0(str) || emojiInfo == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i8Var2 == null) {
            i8Var2 = new i8();
            int i17 = emojiInfo.field_type;
            if (i17 > 3 || i17 < 1) {
                co.a.makeText(a3.f181960a, R.string.bxy, 0).show();
                m2.j("MicroMsg.emoji.EmojiBypService", "gamelife fobidden image: wrong format: emoji Type:%d", Integer.valueOf(emojiInfo.field_type));
                return;
            }
            i8Var2.setType(47);
            i8Var2.G1(str);
            i8Var2.p1(1);
            i8Var2.g1(c4.e("", jCurrentTimeMillis, (emojiInfo.k() || emojiInfo.D1()) ? false : true, emojiInfo.getMd5(), false, ""));
            ((com.tencent.mm.feature.emoji.b0) ((s5) n0.c(s5.class))).Ka(i8Var2, emojiInfo.getMd5());
            i8Var2.h1(g9.o(i8Var2.V0()));
            jKa = ((u1) ((i3) j1.s(i3.class))).Ka().Ka(i8Var2);
        } else {
            long msgId = i8Var.getMsgId();
            long j17 = new c4(i8Var.j()).f183298b;
            if (j17 == 0) {
                i8Var2.C1(5);
                ((u1) ((i3) j1.s(i3.class))).Ka().vb(msgId, i8Var2, true);
                return;
            } else {
                jCurrentTimeMillis = j17;
                jKa = msgId;
            }
        }
        m2.j("MicroMsg.emoji.EmojiBypService", "add Emoji: msgId = %s, md5 %s, len %s", Long.valueOf(jKa), emojiInfo.getMd5(), Integer.valueOf(emojiInfo.field_size));
        List list = this.f257069e;
        LinkedList linkedList = (LinkedList) list;
        linkedList.add(new c(this, i8Var2.V0(), jKa, str, emojiInfo, "" + jCurrentTimeMillis));
        if (!this.f257068d || linkedList.size() == 1) {
            this.f257068d = true;
            int i18 = emojiInfo.field_catalog;
            e0 e0Var = EmojiInfo.f183366z2;
            if (i18 == 50 || i18 == 49) {
                aa();
                return;
            }
            if (j16 > 0) {
                Long lValueOf = Long.valueOf(jKa);
                UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
                long jLongValue = lValueOf.longValue();
                uz uzVar = updateForwardMsgIdEvent.f52257g;
                uzVar.f214304a = jLongValue;
                i16 = 0;
                uzVar.f214305b = 0;
                uzVar.f214306c = str;
                updateForwardMsgIdEvent.e();
            } else {
                i16 = 0;
            }
            List list2 = this.f257070f;
            LinkedList linkedList2 = (LinkedList) list2;
            linkedList2.clear();
            linkedList2.add(((c) linkedList.get(i16)).f257066d.field_md5);
            j1.n().f345592b.g(new du1.i((LinkedList) list2));
        }
    }

    public final void fa(int i16) {
        LinkedList linkedList = (LinkedList) this.f257069e;
        if (linkedList.size() < 1) {
            this.f257068d = false;
            return;
        }
        c cVar = (c) linkedList.remove(0);
        String str = cVar.f257065c;
        long j16 = cVar.f257063a;
        i8 i8VarCh = g0.ch(str, j16);
        if (i8VarCh != null) {
            i8VarCh.C1(i16);
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(j16, i8VarCh, true);
        }
        if (linkedList.size() <= 0) {
            this.f257068d = false;
            return;
        }
        List list = this.f257070f;
        LinkedList linkedList2 = (LinkedList) list;
        linkedList2.clear();
        linkedList2.add(((c) linkedList.get(0)).f257066d.field_md5);
        j1.n().f345592b.g(new du1.i((LinkedList) list));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        j1.n().f345592b.a(3862, this);
        j1.n().f345592b.a(697, this);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        j1.n().f345592b.s(3862, this);
        j1.n().f345592b.s(697, this);
        ((LinkedList) this.f257069e).clear();
        ((LinkedList) this.f257070f).clear();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.emoji.EmojiBypService", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int i18 = 5;
        if (n1Var instanceof du1.i) {
            List list = this.f257069e;
            if (!list.isEmpty()) {
                if (i16 != 0 || i17 != 0) {
                    m2.e("MicroMsg.emoji.EmojiBypService", "handleDownloadResult errType:%d, errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
                    fa(5);
                    return;
                }
                com.tencent.mm.modelbase.o oVar = ((du1.i) n1Var).f216089e;
                yd ydVar = oVar == null ? null : (yd) oVar.f66621b.f66604a;
                if (ydVar.f415114g.isEmpty()) {
                    m2.e("MicroMsg.emoji.EmojiBypService", "handleDownloadResult: BatchEmojiDownLoadResponse resp EmojiList empty ", null);
                } else {
                    af0 af0Var = (af0) ydVar.f415114g.getFirst();
                    if (af0Var.f394713d.equals(((LinkedList) this.f257070f).get(0)) && af0Var.f394714e != null) {
                        aa();
                        return;
                    }
                }
                if (list.isEmpty()) {
                    m2.e("MicroMsg.emoji.EmojiBypService", "no emoji to upload", null);
                    return;
                } else {
                    new kq.q(((c) ((LinkedList) list).get(0)).f257066d, false, new a(this));
                    return;
                }
            }
        }
        n1 n1Var2 = this.f257071g;
        if (n1Var2 == null || !n1Var2.getClass().isInstance(n1Var)) {
            return;
        }
        if (i16 == 0 && i17 == 0) {
            i18 = 2;
        } else {
            m2.e("MicroMsg.emoji.EmojiBypService", "handleBypSendResult errType:%d, errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        }
        fa(i18);
    }
}
