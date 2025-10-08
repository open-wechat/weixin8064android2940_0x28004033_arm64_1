package rs2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class x1 extends js2.g {

    /* renamed from: q */
    public fs2.w f349182q;

    /* renamed from: r */
    public long f349183r;

    /* renamed from: s */
    public CharSequence f349184s;

    /* renamed from: t */
    public mq4.u f349185t;

    /* renamed from: u */
    public final v1 f349186u;

    /* renamed from: v */
    public final w1 f349187v;

    public x1(int i16) {
        super(16, i16);
        this.f349185t = null;
        this.f349186u = new v1(this, this.f283910h);
        this.f349187v = new w1(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        fs2.w wVar = this.f349182q;
        i8 i8VarCh = sn0.g0.ch(wVar.f233145e, wVar.f233144d);
        if (i8VarCh == null) {
            m2.s("MicroMsg.FTSWXPayNotifyMsgContentDataItem", "msg info is null", null);
            return;
        }
        mq4.u uVarA = mq4.u.a(i8VarCh.j());
        this.f349185t = uVarA;
        int i16 = uVarA.f306271b;
        List list = uVarA.f306281l;
        if (i16 == 0) {
            mq4.t tVar = new mq4.t();
            tVar.f306267a = "";
            tVar.f306268b = uVarA.f306272c;
            ((ArrayList) list).add(tVar);
        }
        if (!x8.K0(uVarA.f306279j)) {
            mq4.t tVar2 = new mq4.t();
            tVar2.f306267a = context.getString(R.string.ie7);
            tVar2.f306268b = uVarA.f306279j;
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() <= 0 || !((mq4.t) arrayList.get(0)).f306269c) {
                arrayList.add(0, tVar2);
            } else {
                arrayList.add(1, tVar2);
            }
        }
        if (!x8.K0(uVarA.f306280k)) {
            mq4.t tVar3 = new mq4.t();
            tVar3.f306267a = context.getString(R.string.ie4);
            tVar3.f306268b = uVarA.f306280k;
            ArrayList arrayList2 = (ArrayList) list;
            if (arrayList2.size() <= 0 || !((mq4.t) arrayList2.get(0)).f306269c) {
                arrayList2.add(0, tVar3);
            } else {
                arrayList2.add(1, tVar3);
            }
        }
        if (!x8.K0(uVarA.f306278i)) {
            mq4.t tVar4 = new mq4.t();
            tVar4.f306267a = context.getString(R.string.ie6);
            tVar4.f306268b = uVarA.f306278i;
            ArrayList arrayList3 = (ArrayList) list;
            if (arrayList3.size() <= 0 || !((mq4.t) arrayList3.get(0)).f306269c) {
                arrayList3.add(0, tVar4);
            } else {
                arrayList3.add(1, tVar4);
            }
        }
        this.f349183r = i8VarCh.getMsgId();
        this.f349184s = qp4.m1.f(context, this.f349182q.f233146f, true);
    }

    @Override // js2.g
    public int h() {
        return this.f349182q.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349186u;
    }
}
